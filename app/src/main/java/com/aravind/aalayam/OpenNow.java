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
        if(h.contains("open all day") || h.contains("24 hours") || h.contains("24x7")
            || h.contains("round the clock"))
            return Status.OPEN;
        List<int[]> rs = ranges(hours);
        if(rs.isEmpty()) return Status.UNKNOWN;   // e.g. "Darshan most of the day"
        for(int[] r: rs) if(minuteOfDay>=r[0] && minuteOfDay<r[1]) return Status.OPEN;
        return Status.CLOSED;
    }
    /** Status at an instant, on the clock where the temple is (not the phone's). */
    public static Status statusAt(Temple t, long epochMillis){
        Calendar c = Calendar.getInstance(TimeZone.getTimeZone(zoneId(t.state)));
        c.setTimeInMillis(epochMillis);
        int dow = ((c.get(Calendar.DAY_OF_WEEK) + 5) % 7) + 1; // Mon=1..Sun=7
        return status(t.hours, c.get(Calendar.HOUR_OF_DAY)*60 + c.get(Calendar.MINUTE), dow);
    }
    private static String zoneId(String state){
        switch(state){
            case "Nepal":      return "Asia/Kathmandu";
            case "Bangladesh": return "Asia/Dhaka";
            case "Pakistan":   return "Asia/Karachi";
            default:           return "Asia/Kolkata"; // India; Sri Lanka has the same offset
        }
    }
    public static String label(Status s){
        switch(s){
            case OPEN:   return "🟢 Open now (approx)";
            case CLOSED: return "🔴 Closed now (approx)";
            default:     return "⚪ Hours vary";
        }
    }
}
