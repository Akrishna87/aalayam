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
    // ---------- Backup export / import (v2.2) ----------
    // Favourites + recents as a small JSON file the user can keep and import
    // on a new phone. Temples are identified by the stable key
    // (name|city|state), so the file survives data reordering between
    // versions. Hand-rolled JSON (no org.json) so this stays unit-testable
    // with plain javac, like the rest of this class.
    public static final int BACKUP_FORMAT_VERSION = 1;

    public static class Backup {
        public final List<String> favourites = new ArrayList<>();
        public final List<String> recents = new ArrayList<>();
        public String appVersion = "";
        public String exportedAt = "";
    }

    public static String exportJson(Collection<String> favs, Collection<String> recents,
                                    String appVersion, String exportedAtIso){
        StringBuilder b=new StringBuilder();
        b.append("{\n");
        b.append("  \"app\": \"Aalayam\",\n");
        b.append("  \"formatVersion\": ").append(BACKUP_FORMAT_VERSION).append(",\n");
        b.append("  \"appVersion\": ").append(jsonString(appVersion)).append(",\n");
        b.append("  \"exportedAt\": ").append(jsonString(exportedAtIso)).append(",\n");
        b.append("  \"favourites\": ").append(jsonArray(favs)).append(",\n");
        b.append("  \"recents\": ").append(jsonArray(recents)).append("\n");
        b.append("}\n");
        return b.toString();
    }
    private static String jsonArray(Collection<String> items){
        StringBuilder b=new StringBuilder("[");
        boolean first=true;
        for(String s:items){
            if(!first) b.append(", ");
            first=false;
            b.append(jsonString(s));
        }
        return b.append(']').toString();
    }
    private static String jsonString(String s){
        if(s==null) s="";
        StringBuilder b=new StringBuilder("\"");
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            switch(c){
                case '"': b.append("\\\""); break;
                case '\\': b.append("\\\\"); break;
                case '\n': b.append("\\n"); break;
                case '\r': b.append("\\r"); break;
                case '\t': b.append("\\t"); break;
                default:
                    if(c<0x20) b.append(String.format("\\u%04x",(int)c));
                    else b.append(c);
            }
        }
        return b.append('"').toString();
    }

    /** Parse a backup file. Throws IllegalArgumentException on anything that
     *  is not recognisably an Aalayam backup, so the UI can show a friendly
     *  error instead of silently importing nothing. */
    public static Backup parseBackup(String text){
        if(text==null || text.trim().isEmpty())
            throw new IllegalArgumentException("File is empty");
        String s=text.trim();
        if(!s.startsWith("{") || !s.contains("\"favourites\""))
            throw new IllegalArgumentException("Not an Aalayam backup file");
        Backup out=new Backup();
        out.favourites.addAll(parseStringArray(s,"favourites"));
        out.recents.addAll(parseStringArray(s,"recents"));
        out.appVersion=parseStringField(s,"appVersion");
        out.exportedAt=parseStringField(s,"exportedAt");
        return out;
    }
    private static List<String> parseStringArray(String s,String field){
        List<String> out=new ArrayList<>();
        int i=s.indexOf("\""+field+"\"");
        if(i<0) return out;
        i=s.indexOf('[',i);
        if(i<0) throw new IllegalArgumentException("Backup file is damaged ("+field+")");
        i++;
        while(i<s.length()){
            char c=s.charAt(i);
            if(c==']') return out;
            if(c=='"'){
                StringBuilder v=new StringBuilder();
                i=readJsonString(s,i,v);
                if(!v.toString().trim().isEmpty()) out.add(v.toString().trim());
            } else i++;
        }
        throw new IllegalArgumentException("Backup file is damaged ("+field+")");
    }
    private static String parseStringField(String s,String field){
        int i=s.indexOf("\""+field+"\"");
        if(i<0) return "";
        i=s.indexOf(':',i);
        if(i<0) return "";
        i=s.indexOf('"',i);
        if(i<0) return "";
        StringBuilder v=new StringBuilder();
        readJsonString(s,i,v);
        return v.toString();
    }
    /** Reads a JSON string starting at the opening quote; returns index past
     *  the closing quote. Handles the escapes exportJson can produce. */
    private static int readJsonString(String s,int start,StringBuilder out){
        int i=start+1;
        while(i<s.length()){
            char c=s.charAt(i);
            if(c=='"') return i+1;
            if(c=='\\' && i+1<s.length()){
                char e=s.charAt(i+1);
                switch(e){
                    case 'n': out.append('\n'); i+=2; break;
                    case 'r': out.append('\r'); i+=2; break;
                    case 't': out.append('\t'); i+=2; break;
                    case 'u':
                        if(i+5<s.length()){
                            try{ out.append((char)Integer.parseInt(s.substring(i+2,i+6),16)); }
                            catch(NumberFormatException ex){ out.append('?'); }
                            i+=6;
                        } else i+=2;
                        break;
                    default: out.append(e); i+=2; break;
                }
            } else { out.append(c); i++; }
        }
        throw new IllegalArgumentException("Backup file is damaged (unterminated text)");
    }

    public static class ImportResult {
        public LinkedHashSet<String> favourites;
        public List<String> recents;
        public int favAdded, favAlready, favSkipped;
        public int recentAdded, recentSkipped;
    }
    /** Resolve an imported key to a current temple key: exact match first,
     *  then name|city (in case a state label changed between versions). */
    private static String resolveKey(List<Temple> all,String imported){
        String nameCity=null;
        int lastBar=imported.lastIndexOf('|');
        if(lastBar>0) nameCity=imported.substring(0,lastBar);
        String fallback=null;
        for(Temple t:all){
            String k=key(t);
            if(k.equals(imported)) return k;
            if(nameCity!=null && (t.name+"|"+t.city).equals(nameCity)) fallback=k;
        }
        return fallback;
    }
    /** Merge (replace=false) or replace (replace=true) favourites + recents
     *  from a parsed backup. Unknown temples are skipped and counted. */
    public static ImportResult applyImport(List<Temple> all, Backup backup,
            Collection<String> currentFavs, Collection<String> currentRecents,
            boolean replace){
        ImportResult r=new ImportResult();
        r.favourites=new LinkedHashSet<>();
        if(!replace) r.favourites.addAll(currentFavs);
        for(String k:backup.favourites){
            String resolved=resolveKey(all,k);
            if(resolved==null){ r.favSkipped++; continue; }
            if(r.favourites.contains(resolved)) r.favAlready++;
            else { r.favourites.add(resolved); r.favAdded++; }
        }
        List<String> rec=new ArrayList<>();
        for(String k:backup.recents){
            String resolved=resolveKey(all,k);
            if(resolved==null){ r.recentSkipped++; continue; }
            if(!rec.contains(resolved) && rec.size()<RECENT_CAP){ rec.add(resolved); r.recentAdded++; }
        }
        if(!replace){
            for(String k:currentRecents)
                if(!rec.contains(k) && rec.size()<RECENT_CAP) rec.add(k);
        }
        r.recents=rec;
        return r;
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
