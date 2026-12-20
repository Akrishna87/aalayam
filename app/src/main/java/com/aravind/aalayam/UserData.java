package com.aravind.aalayam;
import java.util.*;
/** Pure favourites / recently-viewed / sort / share logic.
 *  Persistence (SharedPreferences) lives in MainActivity; encoding here is
 *  newline-joined temple keys so it is unit-testable without Android. */
public class UserData {
    public static final int RECENT_CAP = 12;
    /** Stable identity even when two temples share a name (e.g. Mansa Devi). */
    public static String key(Temple t){ return t.name+"|"+t.city+"|"+t.state; }

    public static LinkedHashSet<String> decodeSet(String s){
        LinkedHashSet<String> out=new LinkedHashSet<>();
        if(s!=null) for(String p: s.split("\n")) if(!p.trim().isEmpty()) out.add(p.trim());
        return out;
    }
    public static List<String> decodeList(String s){
        return new ArrayList<>(decodeSet(s));
    }
    public static String encode(Collection<String> c){
        StringBuilder b=new StringBuilder();
        for(String s:c){ if(b.length()>0) b.append('\n'); b.append(s); }
        return b.toString();
    }
    /** Toggle favourite; returns true if now favourited. */
    public static boolean toggleFavourite(LinkedHashSet<String> favs, Temple t){
        String k=key(t);
        if(favs.contains(k)){ favs.remove(k); return false; }
        favs.add(k); return true;
    }
    /** Move-to-front recently viewed list, capped. */
    public static List<String> addRecent(List<String> recents, Temple t){
        List<String> out=new ArrayList<>();
        out.add(key(t));
        for(String k: recents) if(!k.equals(key(t)) && out.size()<RECENT_CAP) out.add(k);
        return out;
    }
    public static List<Temple> resolve(List<Temple> all, Collection<String> keys){
        Map<String,Temple> byKey=new HashMap<>();
        for(Temple t:all) byKey.put(key(t),t);
        List<Temple> out=new ArrayList<>();
        for(String k:keys){ Temple t=byKey.get(k); if(t!=null) out.add(t); }
        return out;
    }
    public enum Sort { NAME, STATE }
    public static List<Temple> sorted(List<Temple> in, Sort sort){
        List<Temple> out=new ArrayList<>(in);
        if(sort==Sort.STATE)
            out.sort(Comparator.comparing((Temple t)->t.state).thenComparing(t->t.name));
        else
            out.sort(Comparator.comparing(t->t.name));
        return out;
    }
    public static String shareText(Temple t){
        StringBuilder b=new StringBuilder();
        b.append("🛕 ").append(t.name).append('\n');
        b.append(t.city).append(", ").append(t.state).append('\n');
        b.append("Deity: ").append(t.deity).append('\n');
        b.append("Darshan hours (approx): ").append(t.hours).append('\n');
        b.append("Poojas: ").append(t.poojas).append('\n');
        if(!t.mapsUrl().isEmpty()) b.append("📍 ").append(t.mapsUrl()).append('\n');
        b.append("— via Aalayam app. Timings change on festivals; verify before visiting.");
        return b.toString();
    }
}
