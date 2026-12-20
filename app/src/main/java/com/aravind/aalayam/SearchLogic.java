package com.aravind.aalayam;
import java.util.*;
public class SearchLogic {
    public static List<Temple> filter(List<Temple> all, String query, String state){
        String q = query==null?"":query.trim().toLowerCase(Locale.ROOT);
        List<Temple> out=new ArrayList<>();
        for(Temple t: all){
            if(state!=null && !state.equals("All") && !t.state.equals(state)) continue;
            if(q.isEmpty() || t.name.toLowerCase(Locale.ROOT).contains(q)
                || t.city.toLowerCase(Locale.ROOT).contains(q)
                || t.state.toLowerCase(Locale.ROOT).contains(q)
                || t.deity.toLowerCase(Locale.ROOT).contains(q)) out.add(t);
        }
        return out;
    }
    public static List<String> states(List<Temple> all){
        LinkedHashSet<String> s=new LinkedHashSet<>(); s.add("All");
        for(Temple t:all) s.add(t.state);
        return new ArrayList<>(s);
    }
}
