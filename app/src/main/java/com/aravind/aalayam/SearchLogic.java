package com.aravind.aalayam;
import java.util.*;
public class SearchLogic {
    public static final String ALL="All Temples", ARUPADAI="Arupadai Veedu (6)", DIVYA="Divya Desams (108)",
        NAVAGRAHA="Navagraha (9)", PANCHA_BHOOTA="Pancha Bhoota (5)", JYOTIRLINGA="Jyotirlingas (12)",
        SHAKTI="Shakti Peethams (51)", SAPTA_PURI="Sapta Puri (7)", CHAR_DHAM="Char Dham (4)",
        PANCHARAMA="Pancharama (5)", ASHTA_VINAYAK="Ashta Vinayak (8)", SAPTA_VIDANGA="Sapta Vidanga (7)",
        PAADAL="Paadal Petra (68)";
    public static List<String> collections(){ return Arrays.asList(ALL, ARUPADAI, DIVYA, NAVAGRAHA,
        PANCHA_BHOOTA, JYOTIRLINGA, SHAKTI, SAPTA_PURI, CHAR_DHAM, PANCHARAMA, ASHTA_VINAYAK, SAPTA_VIDANGA, PAADAL); }
    /** Tag substring that identifies a collection chip. */
    static String groupKey(String collection){
        if(collection==null || ALL.equals(collection)) return null;
        if(DIVYA.equals(collection)) return "Divya Desam";
        if(JYOTIRLINGA.equals(collection)) return "Jyotirlinga";
        if(SHAKTI.equals(collection)) return "Shakti Peetham";
        if(PANCHARAMA.equals(collection)) return "Pancharama";
        return collection.replaceAll(" \\(\\d+\\)$","");
    }
    public static List<Temple> filter(List<Temple> all, String query, String state){
        return filter(all, query, state, ALL);
    }
    public static List<Temple> filter(List<Temple> all, String query, String state, String collection){
        String q = query==null?"":query.trim().toLowerCase(Locale.ROOT);
        List<Temple> out=new ArrayList<>();
        for(Temple t: all){
            String gk=groupKey(collection);
            if(gk!=null && !t.inGroup(gk)) continue;
            if(state!=null && !state.equals("All") && !t.state.equals(state)) continue;
            if(q.isEmpty() || t.name.toLowerCase(Locale.ROOT).contains(q)
                || t.city.toLowerCase(Locale.ROOT).contains(q)
                || t.state.toLowerCase(Locale.ROOT).contains(q)
                || t.deity.toLowerCase(Locale.ROOT).contains(q)
                || t.tags.toLowerCase(Locale.ROOT).contains(q)) out.add(t);
        }
        return out;
    }
    public static List<String> states(List<Temple> all){
        LinkedHashSet<String> s=new LinkedHashSet<>(); s.add("All");
        for(Temple t:all) s.add(t.state);
        return new ArrayList<>(s);
    }
}
