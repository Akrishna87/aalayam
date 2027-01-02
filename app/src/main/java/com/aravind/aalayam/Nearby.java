package com.aravind.aalayam;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Pure "temples near me" logic (v2.4), unit-tested without Android.
 *
 * Coordinates are approximate town/city centres curated by hand (a few
 * well-known temples carry their own lat/lng in TempleData, e.g. the
 * Arupadai Veedu). Distances are therefore approximate ("~12 km"), good
 * enough to sort and filter by radius, not for navigation — the Maps
 * button still opens Google Maps for exact directions.
 *
 * The user's location is only ever passed in here to compute distances
 * on the phone; nothing is stored or sent anywhere.
 */
public class Nearby {

    /** A temple plus its approximate distance from the user. */
    public static class Scored {
        public final Temple temple;
        public final double km;
        public Scored(Temple temple, double km) { this.temple = temple; this.km = km; }
    }

    /** Radius filter chips shown in the UI; 0 means "all, sorted". */
    public static final int[] RADII_KM = {10, 25, 50, 100, 0};

    /** Great-circle distance in kilometres. */
    public static double haversineKm(double lat1, double lng1, double lat2, double lng2) {
        double r = 6371.0;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLng = Math.toRadians(lng2 - lng1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
            + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
            * Math.sin(dLng / 2) * Math.sin(dLng / 2);
        return 2 * r * Math.asin(Math.min(1.0, Math.sqrt(a)));
    }

    /** "~850 m", "~3.2 km", "~42 km" — always approximate, by design. */
    public static String formatDistance(double km) {
        if (km < 1.0) return "~" + Math.max(50, Math.round(km * 1000 / 50.0) * 50) + " m";
        if (km < 10.0) return String.format(Locale.US, "~%.1f km", km);
        return "~" + Math.round(km) + " km";
    }

    /**
     * Approximate coordinates for a temple: its own lat/lng when known,
     * else the curated city/town centre. Null for celestial temples (and
     * for any future city missing from the table — the coverage test
     * guards against that).
     */
    public static double[] coordsOf(Temple t) {
        if (t == null || t.isCelestial()) return null;
        if (t.lat != 0 && t.lng != 0) return new double[]{t.lat, t.lng};
        // Towns that share a name (Udaipur, Sitamarhi) have a "city, state" entry.
        double[] c = CITY_COORDS.get(norm(t.city + ", " + t.state));
        return c != null ? c : coordsOfCity(t.city);
    }

    public static double[] coordsOfCity(String city) {
        if (city == null) return null;
        for (String candidate : candidates(city)) {
            double[] c = CITY_COORDS.get(candidate);
            if (c != null) return c;
        }
        return null;
    }

    /** Lookup keys to try, most specific first. */
    static List<String> candidates(String city) {
        List<String> out = new ArrayList<>();
        String full = norm(city);
        out.add(full);
        // "Thirumogur, Madurai" -> village first, then district town.
        if (city.contains(",")) {
            out.add(norm(city.substring(0, city.indexOf(','))));
            out.add(norm(city.substring(city.indexOf(',') + 1)));
        }
        // "Chennai (Mylapore)" -> neighbourhood entry above, else the city.
        if (city.contains("(")) {
            out.add(norm(city.substring(0, city.indexOf('('))));
            String inside = city.substring(city.indexOf('(') + 1).replace(")", "");
            out.add(norm(inside));
        }
        // "Tirupati / Tirumala" -> either side.
        if (city.contains("/")) {
            for (String part : city.split("/")) out.add(norm(part));
        }
        return out;
    }

    private static String norm(String s) {
        return s.trim().toLowerCase(Locale.US).replaceAll("\\s+", " ");
    }

    /**
     * Earthly temples sorted nearest-first from (lat, lng).
     * radiusKm <= 0 means no radius limit. Ties break by temple name so
     * the order is stable.
     */
    public static List<Scored> sortedByDistance(List<Temple> all, double lat, double lng,
                                                int radiusKm) {
        List<Scored> out = new ArrayList<>();
        for (Temple t : all) {
            double[] c = coordsOf(t);
            if (c == null) continue;
            double km = haversineKm(lat, lng, c[0], c[1]);
            if (radiusKm > 0 && km > radiusKm) continue;
            out.add(new Scored(t, km));
        }
        Collections.sort(out, new Comparator<Scored>() {
            @Override public int compare(Scored a, Scored b) {
                int d = Double.compare(a.km, b.km);
                return d != 0 ? d : a.temple.name.compareTo(b.temple.name);
            }
        });
        return out;
    }

    /**
     * Name of the nearest known temple town/city — the offline fallback
     * for "Temples near &lt;city&gt;" when Android's Geocoder is
     * unavailable or has no answer. Returns "" only if the table is empty.
     */
    public static String nearestCityName(double lat, double lng) {
        String best = "";
        double bestKm = Double.MAX_VALUE;
        for (Map.Entry<String, double[]> e : CITY_COORDS.entrySet()) {
            double km = haversineKm(lat, lng, e.getValue()[0], e.getValue()[1]);
            if (km < bestKm) { bestKm = km; best = e.getKey(); }
        }
        return displayName(best);
    }

    /** "chennai (mylapore)" -> "Chennai", "thirumogur" -> "Thirumogur". */
    static String displayName(String key) {
        if (key == null || key.isEmpty()) return "";
        String base = key;
        int cut = base.length();
        for (String sep : new String[]{" (", ",", " /"}) {
            int i = base.indexOf(sep);
            if (i >= 0) cut = Math.min(cut, i);
        }
        base = base.substring(0, cut).trim();
        StringBuilder sb = new StringBuilder();
        for (String word : base.split(" ")) {
            if (word.isEmpty()) continue;
            if (sb.length() > 0) sb.append(' ');
            sb.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1));
        }
        return sb.toString();
    }

    // ------------------------------------------------------------------
    // Approximate town/city centres (lat, lng), curated by hand.
    // Keys are normalised (lowercase). Village entries are used for the
    // smaller Divya Desams; otherwise the district town stands in.
    // ------------------------------------------------------------------
    private static final Map<String, double[]> CITY_COORDS = new HashMap<>();
    private static void put(String city, double lat, double lng) {
        CITY_COORDS.put(norm(city), new double[]{lat, lng});
    }
    static {
        // Chennai & Tamil Nadu north
        put("Chennai", 13.0827, 80.2707);
        // v2.5 Chennai local + Shakti Peethams
        put("Chennai (Thiruvottiyur)", 13.16, 80.3);
        put("Chennai (George Town)", 13.092, 80.285);
        put("Kundrathur", 13.0, 80.095);
        put("Mangadu", 13.028, 80.11);
        put("Thirumazhisai", 13.052, 80.06);
        put("Thirumullaivoyal", 13.13, 80.11);
        put("Chennai (Porur)", 13.038, 80.156);
        put("Kovur", 13.015, 80.12);
        put("Chennai (Nungambakkam)", 13.06, 80.242);
        put("Chennai (Velachery)", 12.978, 80.22);
        put("Chennai (Saidapet)", 13.02, 80.225);
        put("Chennai (Purasawalkam)", 13.088, 80.256);
        put("Chennai (Villivakkam)", 13.11, 80.21);
        put("Chennai (Anna Nagar)", 13.085, 80.21);
        put("Chennai (Koyambedu)", 13.07, 80.195);
        put("Thiruporur", 12.725, 80.19);
        put("Thirukazhukundram", 12.603, 80.06);
        put("Singaperumal Koil", 12.765, 79.985);
        put("Madurantakam", 12.51, 79.885);
        put("Sriperumbudur", 12.97, 79.945);
        put("Hinglaj", 25.77, 65.52);
        put("Naina Devi", 31.305, 76.545);
        put("Shikarpur", 22.77, 90.38);
        put("Jalandhar", 31.326, 75.576);
        put("Kathmandu", 27.71, 85.355);
        put("Lake Manasarovar", 30.65, 81.45);
        put("Ketugram", 23.65, 88.14);
        put("Kogram", 23.52, 87.83);
        put("Chandranath Hill", 22.62, 91.68);
        put("Sitakunda", 22.62, 91.68);
        put("Boda", 26.2, 88.62);
        put("Jalpaiguri", 26.545, 88.72);
        put("Kshirgram", 23.47, 87.83);
        put("Prayagraj", 25.435, 81.846);
        put("Nartiang", 25.56, 92.21);
        put("Kiritkona", 24.18, 88.26);
        put("Murshidabad", 24.18, 88.27);
        put("Thanesar", 29.975, 76.825);
        put("Kurukshetra", 29.965, 76.88);
        put("Pushkar", 26.49, 74.55);
        put("Jainpur", 24.9, 91.87);
        put("Sylhet", 24.905, 91.87);
        put("Kankalitala", 23.695, 87.69);
        put("Birbhum", 23.91, 87.52);
        put("Amarkantak", 22.675, 81.755);
        put("Chitrakoot", 25.2, 80.87);
        put("Vrindavan", 27.565, 77.7);
        put("Devidhura", 29.37, 79.76);
        put("Champawat", 29.335, 80.09);
        put("Bhabanipur", 24.85, 89.37);
        put("Bogura", 24.85, 89.37);
        put("Tamluk", 22.295, 87.925);
        put("Purba Medinipur", 22.27, 87.92);
        put("Panchavati", 20.005, 73.795);
        put("Nashik", 19.995, 73.79);
        put("Rajahmundry", 17.0, 81.78);
        put("Bairat (Viratnagar)", 27.45, 76.18);
        put("Khanakul", 22.73, 87.87);
        put("Hooghly", 22.9, 88.39);
        put("Janakpur", 26.725, 85.925);
        put("Nalhati", 24.295, 87.825);
        put("Bakreshwar", 23.88, 87.375);
        put("Ishwaripur", 22.32, 89.02);
        put("Satkhira", 22.32, 89.02);
        put("Labhpur", 23.815, 87.825);
        put("Sainthia", 23.945, 87.67);
        put("Nainativu", 9.62, 79.775);
        put("Jaffna", 9.66, 80.01);
        put("Purba Bardhaman", 23.23, 87.865);
        put("Barisal", 22.7, 90.36);
        put("Balochistan", 25.77, 65.52);
        put("Bilaspur", 31.33, 76.76);
        put("Tibet", 30.65, 81.45);
        put("Chennai (Mylapore)", 13.0339, 80.2697);
        put("Chennai (Triplicane)", 13.0569, 80.2764);
        put("Triplicane", 13.0569, 80.2764);
        put("Chennai (Vadapalani)", 13.0500, 80.2121);
        put("Chennai (Thiruvanmiyur)", 12.9820, 80.2594);
        put("Chennai (Thiruverkadu)", 13.0722, 80.1208);
        put("Chennai (Besant Nagar)", 12.9990, 80.2670);
        put("Thiruneermalai", 12.9667, 80.1000);
        put("Thiruvidanthai", 12.7833, 80.2333);
        put("Mahabalipuram", 12.6208, 80.1945);
        put("Chengalpattu", 12.6819, 79.9888);
        put("Thiruvallur", 13.1436, 79.9086);
        put("Thiruninravur", 13.1239, 80.0272);
        put("Sholinghur", 13.1167, 79.4167);
        put("Thiruttani", 13.1765, 79.6100);
        put("Kanchipuram", 12.8342, 79.7036);
        put("Thiruputkuzhi", 12.8333, 79.6167);
        put("Thoopul", 12.8430, 79.6950);
        put("Tiruvannamalai", 12.2253, 79.0747);
        put("Thirukkoyilur", 11.9667, 79.2167);
        put("Thiruvanthipuram", 11.7667, 79.6333);
        put("Cuddalore", 11.7480, 79.7714);
        put("Chidambaram", 11.3993, 79.6936);
        put("Puducherry", 11.9416, 79.8083);
        // Sirkazhi / Mayiladuthurai belt (Chola Nadu Divya Desams)
        put("Sirkazhi", 11.2396, 79.7368);
        put("Thirunangur", 11.2000, 79.7500);
        put("Annan Koil", 11.2000, 79.7600);
        put("Thiruvali / Thirunagari", 11.2167, 79.7833);
        put("Parthanpalli", 11.1833, 79.8000);
        put("Thirukarayil", 11.2167, 79.7167);
        put("Thalaichangadu", 11.1500, 79.7333);
        put("Thiruchirupuliyur", 11.1167, 79.7167);
        put("Thiruvengadu", 11.1833, 79.8167);
        put("Keezhperumpallam", 11.1333, 79.8333);
        put("Thirukadaiyur", 11.0667, 79.8333);
        put("Vaitheeswaran Koil", 11.2000, 79.7167);
        put("Mayiladuthurai", 11.1018, 79.6550);
        put("Therazhundur", 11.0333, 79.5833);
        put("Indalur", 11.0833, 79.6333);
        put("Thiruvelliyangudi", 11.0167, 79.4500);
        put("Aduthurai", 10.9667, 79.4833);
        // Kumbakonam / Thanjavur
        put("Kumbakonam", 10.9617, 79.3881);
        put("Swamimalai", 10.9550, 79.3333);
        put("Thirunageswaram", 10.9690, 79.4310);
        put("Oppiliappan Koil", 10.9667, 79.4333);
        put("Nachiyar Koil", 10.9167, 79.4333);
        put("Nathan Kovil", 10.9333, 79.3667);
        put("Thirucherai", 10.8833, 79.3667);
        put("Suryanar Koil", 10.9833, 79.4667);
        put("Kanjanur", 10.9833, 79.4500);
        put("Thanjavur", 10.7870, 79.1378);
        put("Adanur", 10.9200, 79.4000);
        put("Kabisthalam", 10.9333, 79.3167);
        put("Kandiyur", 10.8833, 79.1000);
        put("Koviladi", 10.8500, 78.9500);
        put("Pullamboothangudi", 10.9000, 79.2333);
        put("Thingalur", 10.8667, 79.0667);
        put("Thirukkarugavur", 10.9000, 79.2833);
        // Thiruvarur / Nagapattinam coast
        put("Thiruvarur", 10.7667, 79.6333);
        put("Alangudi", 10.8000, 79.4167);
        put("Thirukkannamangai", 10.7833, 79.6833);
        put("Thiruvaimur", 10.6333, 79.7167);
        put("Nagapattinam", 10.7672, 79.8440);
        put("Thirukkuvalai", 10.6167, 79.7167);
        put("Thirukkannangudi", 10.7333, 79.7667);
        put("Thirukkannapuram", 10.8333, 79.8000);
        put("Vedaranyam", 10.3833, 79.8500);
        put("Thirunallar", 10.9220, 79.7980);
        // Trichy / central TN
        put("Trichy", 10.7905, 78.7047);
        put("Srirangam", 10.8624, 78.6933);
        put("Thiruvanaikaval", 10.8533, 78.7050);
        put("Uraiyur", 10.8267, 78.6833);
        put("Uthamar Kovil", 10.8833, 78.6833);
        put("Anbil", 10.8667, 78.6333);
        put("Thiruvellarai", 10.9667, 78.6667);
        put("Namakkal", 11.2189, 78.1672);
        put("Coimbatore", 11.0168, 76.9558);
        put("Perur", 10.9667, 76.9167);
        put("Palani", 10.4500, 77.5167);
        // Madurai / south TN
        put("Madurai", 9.9252, 78.1198);
        put("Alagar Kovil", 10.0667, 78.2167);
        put("Madurai (Alagar Hills)", 10.0667, 78.2167);
        put("Thirumogur", 9.9167, 78.1833);
        put("Pillayarpatti", 10.1167, 78.6667);
        put("Thirukoshtiyur", 10.0000, 78.6500);
        put("Thirumeyyam", 10.2333, 78.7500);
        put("Pudukkottai", 10.3833, 78.8167);
        put("Rameswaram", 9.2876, 79.3129);
        put("Thiruppullani", 9.2700, 78.9800);
        put("Ramanathapuram", 9.3639, 78.8395);
        put("Srivilliputhur", 9.5125, 77.6333);
        put("Thiruthangal", 9.4833, 77.8000);
        put("Virudhunagar", 9.5810, 77.9624);
        put("Sankarankovil", 9.1667, 77.5333);
        put("Courtallam", 8.9333, 77.2667);
        put("Tirunelveli", 8.7139, 77.7567);
        put("Nanguneri", 8.4833, 77.6500);
        put("Thirukkurungudi", 8.4333, 77.5833);
        put("Srivaikuntam", 8.6333, 77.9167);
        put("Thoothukudi", 8.7642, 78.1348);
        put("Alwarthirunagari", 8.5667, 77.8833);
        put("Perungulam", 8.5667, 77.9333);
        put("Thenthiruperai", 8.5667, 77.9667);
        put("Thirukkolur", 8.6000, 77.9333);
        put("Thiruppulingudi", 8.5833, 77.9167);
        put("Natham", 8.5333, 77.8667);
        put("Tholaivillimangalam", 8.5500, 77.9000);
        put("Tiruchendur", 8.4833, 78.1167);
        put("Suchindram", 8.1667, 77.4667);
        put("Kanyakumari", 8.0883, 77.5385);
        put("Thiruppathisaram", 8.2167, 77.4500);
        put("Thiruvattar", 8.3333, 77.2667);
        // Kerala
        put("Thiruvananthapuram", 8.5241, 76.9366);
        put("Guruvayur", 10.5946, 76.0407);
        put("Thrissur", 10.5276, 76.2144);
        put("Kodungallur", 10.2333, 76.2167);
        put("Chottanikkara", 9.9333, 76.3667);
        put("Aranmula", 9.3333, 76.6833);
        put("Chengannur", 9.3167, 76.6167);
        put("Haripad", 9.2833, 76.4667);
        put("Thiruvalla", 9.3833, 76.5667);
        put("Thiruvanvandoor", 9.3333, 76.5833);
        put("Thrippuliyur", 9.3000, 76.5833);
        put("Thrikkodithanam", 9.4500, 76.6000);
        put("Thirumoozhikkulam", 10.1833, 76.3333);
        put("Thrikkakara", 10.0333, 76.3333);
        put("Thiruvithuvakodu", 10.7667, 76.2833);
        put("Tirunavaya", 10.8667, 75.9833);
        put("Parassinikadavu", 11.9833, 75.4000);
        put("Sabarimala", 9.4333, 77.0833);
        put("Ernakulam", 9.9816, 76.2999);
        put("Alappuzha", 9.4981, 76.3388);
        put("Kottayam", 9.5916, 76.5222);
        put("Palakkad", 10.7867, 76.6548);
        put("Malappuram", 11.0510, 76.0711);
        // v2.7 Kerala batch
        put("Thiruvallam", 8.4350, 76.9780);
        put("Varkala", 8.7380, 76.7160);
        put("Ochira", 9.1320, 76.5130);
        put("Sasthamkotta", 9.0440, 76.6280);
        put("Ambalapuzha", 9.3820, 76.3680);
        put("Chettikulangara", 9.2600, 76.5500);
        put("Mavelikkara", 9.2600, 76.5500);
        put("Malayalapuzha", 9.2780, 76.8270);
        put("Pandalam", 9.2270, 76.6790);
        put("Erumeli", 9.5070, 76.8480);
        put("Ettumanoor", 9.6710, 76.5640);
        put("Vaikom", 9.7500, 76.3960);
        put("Panachikkad", 9.5280, 76.5500);
        put("Kumily", 9.6030, 77.1610);
        put("Tripunithura", 9.9440, 76.3490);
        put("Aluva", 10.1070, 76.3550);
        put("Thriprayar", 10.4170, 76.1020);
        put("Irinjalakuda", 10.3430, 76.2160);
        put("Payammal", 10.3300, 76.2330);
        put("Mammiyoor", 10.5970, 76.0370);
        put("Kalpathy", 10.7970, 76.6480);
        put("Angadipuram", 10.9880, 76.1920);
        put("Kadampuzha", 10.9210, 75.9670);
        put("Alathiyur", 10.9180, 75.9270);
        put("Kozhikode", 11.2580, 75.7800);
        put("Vadakara", 11.5900, 75.5910);
        put("Thirunelly", 11.9100, 76.0000);
        put("Mananthavady", 11.8010, 76.0040);
        put("Taliparamba", 12.0390, 75.3610);
        put("Kottiyoor", 11.8800, 75.8800);
        put("Madhur", 12.5500, 75.0200);
        put("Ananthapura", 12.5940, 75.0460);
        // Karnataka
        put("Udupi", 13.3409, 74.7421);
        put("Kukke Subramanya", 12.6633, 75.6167);
        put("Dharmasthala", 12.9167, 75.3833);
        put("Kollur", 13.8667, 74.8167);
        put("Mysuru", 12.2958, 76.6394);
        put("Nanjangud", 12.1167, 76.6833);
        put("Melkote", 12.6667, 76.6500);
        put("Sringeri", 13.4167, 75.2500);
        put("Horanadu", 13.2833, 75.3500);
        put("Kateel", 13.0167, 74.8667);
        put("Murudeshwar", 14.0940, 74.4849);
        put("Gokarna", 14.5479, 74.3188);
        put("Hampi", 15.3350, 76.4600);
        // v2.6 Karnataka batch
        put("Bengaluru", 12.9716, 77.5946);
        put("Bengaluru (Basavanagudi)", 12.9410, 77.5750);
        put("Bengaluru (Rajajinagar)", 12.9900, 77.5500);
        put("Bengaluru (Banashankari)", 12.9150, 77.5750);
        put("Bengaluru (Gavipuram)", 12.9500, 77.5650);
        put("Bengaluru (Ulsoor)", 12.9820, 77.6200);
        put("Srirangapatna", 12.4200, 76.6900);
        put("Somnathapura", 12.2750, 76.8800);
        put("Talakadu", 12.1900, 77.0300);
        put("Gundlupet", 11.8100, 76.6900);
        put("Male Mahadeshwara Hills", 12.0500, 77.6300);
        put("Belur", 13.1600, 75.8600);
        put("Halebidu", 13.2100, 75.9900);
        put("Devarayanadurga", 13.3700, 77.2100);
        put("Goravanahalli", 13.4800, 77.1200);
        put("Shivagange", 13.1700, 77.2200);
        put("Ghati", 13.4100, 77.5200);
        put("Nandi Village", 13.3800, 77.7000);
        put("Kolar", 13.1400, 78.1300);
        put("Kurudumale", 13.1200, 78.3500);
        put("Mangaluru", 12.9100, 74.8600);
        put("Mangaluru (Kadri)", 12.8850, 74.8550);
        put("Polali", 12.9400, 74.9700);
        put("Anegudde", 13.5500, 74.7400);
        put("Idagunji", 14.3600, 74.7100);
        put("Sirsi", 14.6200, 74.8400);
        put("Banavasi", 14.5400, 75.0200);
        put("Sigandur", 14.0700, 74.8700);
        put("Kalasa", 13.2300, 75.3600);
        put("Talacauvery", 12.3800, 75.4900);
        put("Bhagamandala", 12.3900, 75.5200);
        put("Anegundi", 15.3500, 76.4900);
        put("Badami", 15.9100, 75.6800);
        put("Kudalasangama", 16.2000, 75.7800);
        put("Saundatti", 15.7700, 75.1200);
        put("Kalaburagi", 17.3300, 76.8300);
        // Andhra Pradesh / Telangana
        put("Tirupati", 13.6288, 79.4192);
        put("Tirumala", 13.6833, 79.3500);
        put("Tirupati / Tirumala", 13.6833, 79.3500);
        put("Tirumala / Tirupati", 13.6833, 79.3500);
        put("Srikalahasti", 13.7500, 79.7000);
        put("Ahobilam", 15.1333, 78.7167);
        put("Srisailam", 16.0733, 78.8683);
        put("Vijayawada", 16.5062, 80.6480);
        put("Amaravati", 16.5730, 80.3575);
        put("Draksharamam", 16.7833, 82.0667);
        put("Samalkot", 17.0500, 82.1667);
        put("Palakollu", 16.5333, 81.7333);
        put("Bhimavaram", 16.5449, 81.5212);
        put("Annavaram", 17.2667, 82.4000);
        put("Visakhapatnam", 17.6868, 83.2185);
        put("Lepakshi", 13.8000, 77.6000);
        put("Hyderabad", 17.3850, 78.4867);
        put("Hyderabad (Chilkur)", 17.3500, 78.3000);
        put("Yadagirigutta", 17.5833, 78.9333);
        put("Bhadrachalam", 17.6667, 80.8833);
        put("Basara", 18.8833, 77.9500);
        put("Alampur", 15.8833, 78.1333);
        put("Tiruchanur", 13.6300, 79.4400);
        put("Kanipakam", 13.4500, 79.0300);
        put("Vontimitta", 14.4200, 79.0200);
        put("Kadiri", 14.1100, 78.1600);
        put("Yaganti", 15.3500, 78.1400);
        put("Mahanandi", 15.4700, 78.6200);
        put("Mantralayam", 15.9400, 77.4300);
        put("Penchalakona", 14.3300, 79.4100);
        put("Nellore", 14.4400, 79.9900);
        put("Tripuranthakam", 16.0000, 79.4500);
        put("Kotappakonda", 16.0300, 80.0500);
        put("Mangalagiri", 16.4300, 80.5600);
        put("Dwaraka Tirumala", 16.9500, 81.2500);
        put("Pattiseema", 17.2200, 81.6300);
        put("Ryali", 16.7800, 81.9200);
        put("Antarvedi", 16.3300, 81.7300);
        put("Arasavalli", 18.3000, 83.9000);
        put("Srikurmam", 18.2700, 84.0000);
        put("Vizianagaram", 18.1100, 83.4000);
        put("Secunderabad", 17.4400, 78.5000);
        put("Keesara", 17.6200, 78.6700);
        put("Sanghi Nagar", 17.2800, 78.6800);
        put("Vemulawada", 18.4700, 78.8800);
        put("Dharmapuri", 18.9500, 79.0900);
        put("Kaleshwaram", 18.9900, 79.9000);
        put("Palampet", 18.2600, 79.9400);
        put("Hanamkonda", 18.0100, 79.5800);
        put("Warangal", 17.9700, 79.5900);
        put("Medaram", 18.2400, 80.0000);
        put("Kondagattu", 18.5700, 78.9300);
        put("Komuravelli", 17.9000, 78.9600);
        // Maharashtra / Goa
        put("Mumbai", 19.0760, 72.8777);
        put("Shirdi", 19.7645, 74.4762);
        put("Nashik", 19.9975, 73.7898);
        put("Trimbak", 19.9333, 73.5333);
        put("Bhimashankar", 19.0720, 73.5350);
        put("Kolhapur", 16.7050, 74.2433);
        put("Pandharpur", 17.6770, 75.3270);
        put("Jejuri", 18.2667, 74.1667);
        put("Pune", 18.5204, 73.8567);
        put("Ranjangaon", 18.7500, 74.2333);
        put("Theur", 18.4833, 74.0333);
        put("Morgaon", 18.2667, 74.3333);
        put("Siddhatek", 18.4667, 74.7333);
        put("Ozar", 19.1833, 73.9500);
        put("Lenyadri", 19.2333, 73.8833);
        put("Junnar", 19.2000, 73.8833);
        put("Pali", 18.5333, 73.2167);
        put("Mahad", 18.0833, 73.4167);
        put("Ellora", 20.0269, 75.1790);
        put("Tuljapur", 18.0167, 76.0667);
        put("Ganpatipule", 17.1483, 73.2667);
        put("Shingnapur", 19.0400, 74.6500);
        put("Kavlem", 15.4167, 74.0167);
        put("Mangeshi", 15.4333, 74.0167);
        put("Ponda", 15.4013, 74.0070);
        put("Gharapuri", 18.9633, 72.9315);
        put("Harihareshwar", 17.9950, 73.0200);
        put("Diveagar", 18.1700, 72.9900);
        put("Kunkeshwar", 16.3300, 73.3900);
        put("Alandi", 18.6750, 73.9000);
        put("Dehu", 18.7250, 73.7650);
        put("Wai", 17.9550, 73.8900);
        put("Mahabaleshwar", 17.9200, 73.6600);
        put("Pratapgad", 17.9360, 73.5780);
        put("Vani", 20.3800, 73.9100);
        put("Sinnar", 19.8500, 73.9980);
        put("Anjaneri", 19.9200, 73.5800);
        put("Khuldabad", 20.0100, 75.1900);
        put("Aundha Nagnath", 19.5400, 77.0400);
        put("Parli", 18.8500, 76.5300);
        put("Mahur", 19.8300, 77.9300);
        put("Akkalkot", 17.5200, 76.2000);
        put("Solapur", 17.6600, 75.9000);
        put("Nagpur", 21.1458, 79.0882);
        put("Koradi", 21.2500, 79.1000);
        put("Ramtek", 21.4000, 79.3300);
        put("Shegaon", 20.7900, 76.7000);
        put("Lonar", 19.9800, 76.5100);
        put("Markanda", 19.9500, 79.9800);
        put("Chandrapur", 19.9600, 79.3000);
        put("Wadi Ratnagiri", 16.8100, 74.1700);
        put("Audumbar", 17.0800, 74.6300);
        put("Narsobawadi", 16.5400, 74.6300);
        put("Redi", 15.7500, 73.6700);
        // Gujarat / Rajasthan / Madhya Pradesh
        put("Prabhas Patan", 20.8880, 70.4013);
        put("Dwarka", 22.2394, 68.9678);
        put("Ambaji", 24.3333, 72.8500);
        put("Dakor", 22.7500, 73.1167);
        put("Pavagadh", 22.4667, 73.5333);
        put("Salangpur", 22.1667, 71.8667);
        put("Jaipur", 26.9124, 75.7873);
        put("Pushkar", 26.4897, 74.5511);
        put("Nathdwara", 24.9333, 73.8167);
        put("Khatu", 27.3667, 75.4000);
        put("Salasar", 27.7167, 74.7167);
        put("Deshnok", 27.8000, 73.3333);
        put("Bikaner", 28.0229, 73.3119);
        put("Mehandipur", 26.9700, 76.7900);
        put("Udaipur (Kailashpuri)", 24.7333, 73.7333);
        put("Kailashpuri", 24.7333, 73.7333);
        put("Ujjain", 23.1765, 75.7885);
        put("Omkareshwar", 22.2417, 76.1511);
        put("Maihar", 24.2667, 80.7667);
        put("Datia", 25.6667, 78.4667);
        put("Orchha", 25.3500, 78.6333);
        // Uttar Pradesh / Delhi / Haryana
        put("Varanasi", 25.3176, 82.9739);
        put("Ayodhya", 26.7922, 82.1998);
        put("Mathura", 27.4924, 77.6737);
        put("Vrindavan", 27.5650, 77.6593);
        put("Barsana", 27.6500, 77.3833);
        put("Gokul", 27.4333, 77.7167);
        put("Naimisharanya", 27.3500, 80.4833);
        put("Mirzapur", 25.1500, 82.5667);
        put("Vindhyachal", 25.1667, 82.5000);
        put("Delhi", 28.6139, 77.2090);
        put("Delhi (Karol Bagh)", 28.6519, 77.1907);
        put("Gurugram", 28.4595, 77.0266);
        put("Panchkula", 30.6942, 76.8606);
        // Uttarakhand / Himalaya / J&K / Himachal / Punjab
        put("Haridwar", 29.9457, 78.1642);
        put("Rishikesh", 30.0869, 78.2676);
        put("Devprayag", 30.1450, 78.5983);
        put("Joshimath", 30.5500, 79.5667);
        put("Badrinath", 30.7448, 79.4912);
        put("Kedarnath", 30.7346, 79.0669);
        put("Gangotri", 30.9947, 78.9398);
        put("Yamunotri", 31.0167, 78.4500);
        put("Tungnath", 30.4883, 79.2167);
        put("Jageshwar", 29.6333, 79.8500);
        put("Katra", 32.9910, 74.9310);
        put("Pahalgam route", 34.2150, 75.5000);
        put("Jammu", 32.7266, 74.8570);
        put("Tulmul", 34.2167, 74.7833);
        put("Ganderbal", 34.2269, 74.7802);
        put("Shimla", 31.1048, 77.1734);
        put("Manali", 32.2396, 77.1887);
        put("Kangra", 32.1000, 76.2667);
        put("Chamunda", 32.1167, 76.3833);
        put("Jwalamukhi", 31.8833, 76.3167);
        put("Chintpurni", 31.8000, 76.1167);
        put("Amritsar", 31.6340, 74.8723);
        // Odisha / West Bengal / Assam / Bihar / Jharkhand / Chhattisgarh / Tripura / Nepal
        put("Puri", 19.8135, 85.8312);
        put("Bhubaneswar", 20.2961, 85.8245);
        put("Konark", 19.8876, 86.0945);
        put("Jajpur", 20.8500, 86.3333);
        put("Sambalpur", 21.4669, 83.9812);
        put("Ganjam", 19.3500, 85.0800);
        put("Kolkata", 22.5726, 88.3639);
        put("Howrah (Belur)", 22.6322, 88.3575);
        put("Howrah", 22.6322, 88.3575); // Belur Math; plain "Belur" is Karnataka Hoysala town above
        put("Mayapur", 23.4233, 88.3883);
        put("Tarakeshwar", 22.8833, 88.0167);
        put("Tarapith", 24.1167, 87.8000);
        put("Guwahati", 26.1445, 91.7362);
        put("Guwahati (Peacock Island)", 26.1933, 91.7500);
        put("Deoghar", 24.4823, 86.6960);
        put("Rajrappa", 23.6333, 85.7000);
        put("Patna", 25.5941, 85.1376);
        put("Gaya", 24.7914, 85.0002);
        put("Dantewada", 18.9000, 81.3500);
        put("Dongargarh", 21.1833, 80.7500);
        put("Udaipur", 23.5333, 91.4833); // Tripura Sundari, Udaipur (Tripura)
        put("Udaipur, Rajasthan", 24.5858, 73.7135); // GeoNames 1253986
        put("Muktinath", 28.8167, 83.8667);
        // v2.10 Uttar Pradesh batch cities
        put("Govardhan", 27.5000, 77.4667);
        put("Nandgaon", 27.7167, 77.3833);
        put("Baldeo", 27.6333, 77.8333);
        put("Kokilavan", 27.7000, 77.5500);
        put("Lucknow", 26.8467, 80.9462);
        put("Bakshi Ka Talab", 27.0167, 80.9167);
        put("Kanpur", 26.4499, 80.3319);
        put("Gorakhpur", 26.7606, 83.3732);
        put("Tulsipur", 27.5333, 82.4167);
        put("Saharanpur", 29.9640, 77.5460);
        put("Agra", 27.1767, 78.0081);
        put("Bateshwar", 26.9333, 78.5500);
        put("Garhmukteshwar", 28.7833, 78.1000);
        put("Meerut", 28.9845, 77.7064);
        put("Jhansi", 25.4484, 78.5685);
        put("Kalinjar", 25.0000, 80.4833);
        put("Deogarh", 24.5333, 78.2333);
        put("Sitamarhi", 25.2833, 82.4833);
        put("Sitamarhi, Bihar", 26.5942, 85.5006); // Wikipedia: Sitamarhi
        put("Bareilly", 28.3670, 79.4300);
        // v2.11 Gujarat batch cities
        put("Ahmedabad", 23.0225, 72.5714);
        put("Gandhinagar", 23.2232, 72.6500);
        put("Modhera", 23.5833, 72.1333);
        put("Bahucharaji", 23.4970, 72.0450);
        put("Unjha", 23.8000, 72.3833);
        put("Siddhpur", 23.9167, 72.3667);
        put("Khedbrahma", 24.0333, 73.0500);
        put("Shamlaji", 23.6833, 73.3833);
        put("Vadtal", 22.6000, 72.8833);
        put("Bochasan", 22.4500, 72.7167);
        put("Galteshwar (near Dakor)", 22.8100, 73.1700);
        put("Karnali", 21.9833, 73.5500);
        put("Vadodara", 22.3072, 73.1812);
        put("Kavi Kamboi", 22.2167, 72.6333);
        put("Bharuch", 21.7051, 72.9959);
        put("Surat", 21.1702, 72.8311);
        put("Bhavnagar", 21.7645, 72.1519);
        put("Rajpara", 21.6833, 72.0000);
        put("Virpur", 21.8667, 70.8000);
        put("Gondal", 21.9667, 70.8000);
        put("Junagadh", 21.5222, 70.4579);
        put("Porbandar", 21.6417, 69.6293);
        put("Gandhvi", 21.8833, 69.6333);
        put("Madhavpur Ghed", 21.2500, 70.2167);
        put("Bet Dwarka", 22.4500, 69.1167);
        put("Mata no Madh", 23.5167, 68.9167);
        put("Koteshwar", 23.6833, 68.5500);
        put("Kalo Dungar", 23.9333, 69.8167);
        // v2.12 Rajasthan + Madhya Pradesh batch cities
        put("Amber", 26.9850, 75.8510);
        put("Garhbor", 25.2900, 73.6800);
        put("Rajsamand", 25.0700, 73.8800);
        put("Mandaphia", 24.7900, 74.8300);
        put("Chittorgarh", 24.8880, 74.6260);
        put("Osian", 26.7200, 72.9200);
        put("Tanot", 27.1600, 70.1500);
        put("Jaisalmer", 26.9150, 70.9080);
        put("Ramdevra", 27.0000, 71.9300);
        put("Gogamedi", 29.1600, 75.0300);
        put("Hanumangarh", 29.5800, 74.3300);
        put("Sikar", 27.6100, 75.1400);
        put("Karauli", 26.5000, 77.0200);
        put("Beneshwar", 23.9900, 73.9900);
        put("Dungarpur", 23.8400, 73.7100);
        put("Kiradu", 25.7500, 71.4300);
        put("Barmer", 25.7500, 71.4000);
        put("Sundha", 24.8300, 72.3700);
        put("Jalore", 25.3500, 72.6200);
        put("Khajuraho", 24.8300, 79.9200);
        put("Bhojpur", 23.1000, 77.6000);
        put("Raisen", 23.3300, 77.7800);
        put("Indore", 22.7200, 75.8600);
        put("Mandsaur", 24.0700, 75.0700);
        put("Maheshwar", 22.1800, 75.5900);
        put("Salkanpur", 22.8300, 77.8500);
        put("Bhedaghat", 23.1300, 79.8000);
        put("Jabalpur", 23.1800, 79.9900);
        put("Nalkheda", 23.8300, 76.3200);
        put("Agar Malwa", 23.7200, 76.0200);
        put("Neemuch", 24.4700, 74.8700);
        put("Gwalior", 26.2200, 78.1800);
        put("Mitawali", 26.4400, 78.2300);
        put("Morena", 26.5000, 78.0000);
        put("Pachmarhi", 22.4700, 78.4300);
        // v2.13 Uttarakhand + Himachal Pradesh batch cities
        put("Kankhal", 29.9300, 78.1500);
        put("Narendra Nagar", 30.1600, 78.3000);
        put("Tehri Garhwal", 30.3800, 78.4800);
        put("Dhanaulti", 30.4500, 78.2500);
        put("Srinagar Garhwal", 30.2200, 78.7800);
        put("Kalimath", 30.5500, 79.1000);
        put("Rudraprayag", 30.2800, 78.9800);
        put("Rudranath", 30.5200, 79.3200);
        put("Chamoli", 30.4000, 79.3200);
        put("Madhyamaheshwar", 30.6300, 79.2000);
        put("Urgam", 30.5500, 79.4500);
        put("Kanak Chauri", 30.4200, 79.1500);
        put("Bageshwar", 29.8400, 79.7700);
        put("Patal Bhuvaneshwar", 29.6800, 80.0800);
        put("Pithoragarh", 29.5800, 80.2200);
        put("Nainital", 29.3900, 79.4500);
        put("Kasar Devi", 29.6400, 79.6800);
        put("Almora", 29.6000, 79.6500);
        put("Chitai", 29.6200, 79.6800);
        put("Katarmal", 29.5800, 79.5500);
        put("Masroor", 32.0700, 76.1300);
        put("Bankhandi", 31.8800, 76.2200);
        put("Hatkoti", 31.1300, 77.7300);
        put("Rohru", 31.2000, 77.7500);
        put("Sarahan", 31.5200, 77.8000);
        put("Kullu", 31.9600, 77.1100);
        put("Vashisht", 32.2600, 77.1900);
        put("Triloknath", 32.6800, 76.6800);
        put("Lahaul", 32.6000, 77.0300);
        put("Shikari Devi", 31.4800, 77.1700);
        put("Mandi", 31.7100, 76.9300);
        put("Prashar", 31.7500, 77.1000);
        put("Bharmaur", 32.4400, 76.5400);
        put("Chamba", 32.5500, 76.1300);
        put("Deotsidh", 31.4500, 76.5300);
        put("Hamirpur", 31.6900, 76.5200);
        put("Baijnath, Bageshwar", 29.9000, 79.6200);
        put("Baijnath, Kangra", 32.0500, 76.6500);
        // v2.14 West Bengal + Odisha batch cities
        put("Gangasagar", 21.6500, 88.0700);
        put("Sagar Island", 21.6500, 88.0700);
        put("Bansberia", 22.9600, 88.3800);
        put("Ambika Kalna", 23.2200, 88.3600);
        put("Bardhaman", 23.2300, 87.8600);
        put("Nabadwip", 23.4000, 88.3700);
        put("Kamarpukur", 22.9000, 87.6500);
        put("Jairambati", 22.9200, 87.6100);
        put("Bishnupur, Bankura", 23.0800, 87.3200);
        put("Darjeeling", 27.0400, 88.2600);
        put("Jalpesh", 26.5500, 88.8600);
        put("Baneshwar", 26.3500, 89.4900);
        put("Cooch Behar", 26.3200, 89.4500);
        put("Sevoke", 26.9000, 88.4700);
        put("Siliguri", 26.7100, 88.4000);
        put("Sakshigopal", 19.9500, 85.8000);
        put("Brahmagiri", 19.7800, 85.6200);
        put("Dhenkanal", 20.6600, 85.6000);
        put("Athagarh", 20.5200, 85.6300);
        put("Cuttack", 20.4600, 85.8800);
        put("Aradi", 20.9500, 86.5200);
        put("Bhadrak", 21.0600, 86.5000);
        put("Nilagiri", 21.4600, 86.7700);
        put("Balasore", 21.4900, 86.9300);
        put("Remuna", 21.5300, 86.8700);
        put("Badamba", 20.3800, 85.3800);
        put("Jhankad", 20.2400, 86.3500);
        put("Jagatsinghpur", 20.2600, 86.1700);
        put("Kakatpur", 19.9900, 86.2000);
        put("Paikmal", 21.1000, 82.8800);
        put("Bargarh", 21.3300, 83.6200);
        put("Ghatagaon", 21.4000, 85.7700);
        put("Keonjhar", 21.6300, 85.5800);
        put("Talcher", 20.9500, 85.2300);
        put("Angul", 20.8400, 85.1000);
        // v2.15 North-East + Bihar/Jharkhand/Chhattisgarh batch cities
        put("North Guwahati", 26.1900, 91.7300);
        put("Hajo", 26.2400, 91.5200);
        put("Sivasagar", 26.9800, 94.6400);
        put("Tezpur", 26.6300, 92.8000);
        put("Parashuram Kund", 27.8800, 96.1600);
        put("Lohit", 27.9000, 96.2000);
        put("Likabali", 27.6500, 94.6700);
        put("Aalo", 28.1700, 94.8000);
        put("West Siang", 28.1700, 94.8000);
        put("Imphal", 24.8200, 93.9500);
        put("Ningthoukhong", 24.5700, 93.7700);
        put("Shillong", 25.5800, 91.8900);
        put("Dimapur", 25.9100, 93.7300);
        put("Kohima", 25.6700, 94.1100);
        put("Legship", 27.2800, 88.2700);
        put("Namchi", 27.1700, 88.3600);
        put("Gangtok", 27.3300, 88.6100);
        put("Udaipur, Tripura", 23.5300, 91.4800);
        put("Old Agartala", 23.8700, 91.3200);
        put("Kamalasagar", 23.7200, 91.2600);
        put("Mundeshwari", 25.0500, 83.6200);
        put("Kaimur", 25.0400, 83.6200);
        put("Thawe", 26.5000, 84.4000);
        put("Gopalganj", 26.4700, 84.4400);
        put("Basukinath", 24.3900, 87.0800);
        put("Dumka", 24.2700, 87.2500);
        put("Ranchi", 23.3400, 85.3100);
        put("Tamar", 23.0600, 85.6700);
        put("Rajim", 20.9700, 81.8800);
        put("Chandrapur, Janjgir-Champa", 21.6500, 82.7500);
        put("Janjgir-Champa", 22.0100, 82.5700);
        put("Ratanpur", 22.2900, 82.1600);
        put("Bhoramdeo", 22.1200, 81.1500);
        put("Kabirdham", 22.0200, 81.2500);
        // v2.16 Goa/Punjab/Haryana/Delhi/Jammu & Kashmir batch cities
        put("Tambdi Surla", 15.4400, 74.2500);
        put("Mardol", 15.4200, 74.0100);
        put("Bandora", 15.4000, 74.0200);
        put("Ramnathi", 15.3900, 74.0200);
        put("Narve", 15.6000, 73.9700);
        put("Bicholim", 15.6000, 73.9500);
        put("Shiroda", 15.3400, 74.0200);
        put("Shirgao", 15.6100, 73.9800);
        put("Sanquelim", 15.5600, 74.0100);
        put("Pathankot", 32.2700, 75.6500);
        put("Patiala", 30.3400, 76.3900);
        put("Jayanti Majri", 30.7900, 76.8100);
        put("Mohali", 30.7000, 76.7200);
        put("Ludhiana", 30.9000, 75.8600);
        put("Jyotisar", 29.9600, 76.7700);
        put("Chandimandir", 30.6900, 76.9100);
        put("Pinjore", 30.7900, 76.9200);
        put("Panipat", 29.3900, 76.9700);
        put("Ambala", 30.3800, 76.7800);
        put("Karnal", 29.6900, 76.9900);
        put("Delhi (Mehrauli)", 28.5200, 77.1800);
        put("Delhi (Chandni Chowk)", 28.6600, 77.2300);
        put("Delhi (Connaught Place)", 28.6300, 77.2200);
        put("Delhi (East of Kailash)", 28.5600, 77.2400);
        put("Delhi (Nigambodh Ghat)", 28.6700, 77.2400);
        put("Delhi (Purana Qila)", 28.6100, 77.2400);
        put("Delhi (Mayur Vihar)", 28.6000, 77.3000);
        put("Srinagar (Shankaracharya Hill)", 34.0800, 74.8400);
        put("Srinagar (Hari Parbat)", 34.1100, 74.8200);
        put("Srinagar", 34.0800, 74.8000);
        put("Martand", 33.7500, 75.2200);
        put("Anantnag", 33.7300, 75.1500);
        put("Awantipora", 33.9200, 75.0100);
        put("Shiv Khori", 33.1900, 74.6300);
        put("Reasi", 33.0800, 74.8300);
        put("Sudh Mahadev", 33.0300, 75.3200);
        put("Chenani", 33.0300, 75.2800);
        // v2.17 Paadal Petra batch 1 cities
        put("Thiruvaiyaru", 10.8800, 79.1000);
        put("Thiruvidaimarudur", 10.9900, 79.4700);
        put("Thirubuvanam", 10.9900, 79.4200);
        put("Thiruppugalur", 10.8800, 79.6900);
        put("Thiruveezhimizhalai", 10.9700, 79.5800);
        put("Thiruvavaduthurai", 11.0200, 79.5600);
        put("Thiruppanandal", 11.0900, 79.4700);
        put("Thirumananjeri", 11.0900, 79.6400);
        put("Thirumeeyachur", 10.9800, 79.6800);
        put("Thiruvalanchuzhi", 10.9500, 79.3200);
        put("Thiruchengattankudi", 10.7200, 79.7200);
        put("Thiruvanchiyam", 10.8400, 79.6300);
        put("Thirupamburam", 10.8800, 79.7100);
        put("Thirukkolakka", 11.2600, 79.7100);
        put("Thiruppunkoor", 11.1800, 79.7100);
        put("Panruti", 11.7700, 79.5600);
        put("Thiruvathigai", 11.7600, 79.5500);
        put("Thirunamanallur", 11.9200, 79.3300);
        put("Thirupathiripuliyur", 11.7600, 79.7600);
        put("Thiruvakkarai", 12.0300, 79.6500);
        put("Chennai (Padi)", 13.0900, 80.2000);
        put("Thirukachoor", 12.7100, 80.0000);
        put("Thiruvalangadu", 13.1300, 79.7800);
        put("Thiruvalam", 12.9400, 79.2800);
        put("Vellore", 12.9200, 79.1300);
        put("Thiruvadanai", 9.7800, 78.9200);
        put("Thiruchengode", 11.3800, 77.8900);
        put("Avinashi", 11.1900, 77.2700);
        put("Kodumudi", 11.0800, 77.8800);
        put("Bhavani", 11.4500, 77.6800);
        put("Karur", 10.9600, 78.0800);
        put("Kodungallur", 10.2300, 76.2000);
        put("Trincomalee", 8.5800, 81.2400);
        put("Mannar", 8.9800, 79.9000);
        // v2.18 Paadal Petra batch 2 cities
        put("Thiruvaatpokki", 10.9500, 78.4500);
        put("Thiruverumbur", 10.7900, 78.7700);
        put("Thiruppainjeeli", 10.9000, 78.6800);
        put("Thirumazhapadi", 10.9200, 79.0800);
        put("Thirukkandiyur", 10.8500, 79.1100);
        put("Thirupullamangai", 10.8900, 79.1800);
        put("Papanasam", 10.9300, 79.2700);
        put("Patteswaram", 10.9300, 79.3500);
        put("Nannilam", 10.8800, 79.6200);
        put("Sikkal", 10.7700, 79.7100);
        put("Thirumarugal", 10.8700, 79.7200);
        put("Valivalam", 10.7500, 79.6400);
        put("Thirupurambiyam", 11.0500, 79.4000);
        put("Thirucheignalur", 11.0200, 79.6000);
        put("Melakadambur", 11.2800, 79.6000);
        put("Korukkai", 11.1200, 79.6500);
        put("Thiruvetkalam", 11.4000, 79.6900);
        put("Sivapuri", 11.4200, 79.7200);
        put("Poompuhar", 11.1500, 79.8500);
        put("Sayavanam", 11.1700, 79.8300);
        put("Thiruninriyur", 11.2100, 79.7700);
        put("Kalayarkoil", 9.8500, 78.6300);
        put("Thiruvedakam", 9.9700, 78.0000);
        put("Piranmalai", 10.2000, 78.4300);
        put("Thirupputhur", 10.1200, 78.6200);
        put("Thiruppoovanam", 9.8400, 78.2600);
        put("Virudhachalam", 11.5100, 79.3300);
        put("Thiruvennainallur", 11.8800, 79.4100);
        put("Thiruvamathur", 11.9300, 79.5100);
        put("Takkolam", 13.0200, 79.7600);
        put("Thirumaagaral", 12.8200, 79.6600);
        put("Thiruvothur", 12.6700, 79.5400);
        put("Cheyyar", 12.6700, 79.5400);
        put("Thirumuruganpoondi", 11.1500, 77.3600);
        put("Venchamaakoodal", 10.9900, 78.1100);
    }
}
