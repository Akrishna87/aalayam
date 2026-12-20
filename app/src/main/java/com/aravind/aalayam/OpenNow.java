package com.aravind.aalayam;
import java.util.*;
import java.util.regex.*;
/** Pure "open now?" logic over the approximate hours strings in TempleData.
 *  Honest by design: seasonal / celestial / unparseable hours return UNKNOWN,
 *  never a guessed OPEN/CLOSED. All results are approximate. */
public class OpenNow {
    public enum Status { OPEN, CLOSED, UNKNOWN }
    private static final Pattern RANGE = Pattern.compile(
        "(\\d{1,2})(?::(\\d{2}))?\\s*(AM|PM)\\s*-\\s*(\\d{1,2})(?::(\\d{2}))?\\s*(AM|PM)",
        Pattern.CASE_INSENSITIVE);

    static int toMinutes(int h, String m, String ampm){
        int hh = h % 12;
        if(ampm.equalsIgnoreCase("PM")) hh += 12;
        return hh*60 + (m==null?0:Integer.parseInt(m));
    }
    /** All [start,end) minute-of-day ranges parsed from an hours string. */
    public static List<int[]> ranges(String hours){
        List<int[]> out = new ArrayList<>();
        if(hours==null) return out;
        Matcher mt = RANGE.matcher(hours);
        while(mt.find()){
            int s = toMinutes(Integer.parseInt(mt.group(1)), mt.group(2), mt.group(3));
            int e = toMinutes(Integer.parseInt(mt.group(4)), mt.group(5), mt.group(6));
            if(e > s) out.add(new int[]{s,e});
        }
        return out;
    }
    /** dayOfWeek: 1=Mon .. 7=Sun (for "closed Mondays" style notes). */
    public static Status status(String hours, int minuteOfDay, int dayOfWeek){
        if(hours==null) return Status.UNKNOWN;
        String h = hours.toLowerCase(Locale.ROOT);
        if(h.contains("celestial") || h.contains("seasonal")) return Status.UNKNOWN;
        if(h.contains("closed monday") && dayOfWeek==1) return Status.CLOSED;
        if(h.contains("open all day") || h.contains("24 hours") || h.contains("24x7"))
            return Status.OPEN;
        List<int[]> rs = ranges(hours);
        if(rs.isEmpty()) return Status.UNKNOWN;   // e.g. "Darshan most of the day"
        for(int[] r: rs) if(minuteOfDay>=r[0] && minuteOfDay<r[1]) return Status.OPEN;
        return Status.CLOSED;
    }
    public static String label(Status s){
        switch(s){
            case OPEN:   return "🟢 Open now (approx)";
            case CLOSED: return "🔴 Closed now (approx)";
            default:     return "⚪ Hours vary";
        }
    }
}
