package com.aravind.aalayam;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
public class Temple {
    public final String name, city, state, deity, hours, poojas, note;
    public String tags = "";          // e.g. "Arupadai Veedu", "Divya Desam #1 - Chola Nadu - Thiruvarangam"
    public double lat = 0, lng = 0;   // approximate, only where reasonably known; 0 = use name search
    public Temple(String n,String c,String s,String d,String h,String p,String note){
        name=n;city=c;state=s;deity=d;hours=h;poojas=p;this.note=note;
    }
    public void addTag(String tag){ tags = tags.isEmpty() ? tag : tags + "  -  " + tag; }
    public boolean inGroup(String group){ return tags.contains(group); }
    public boolean isArupadai(){ return tags.contains("Arupadai Veedu"); }
    public boolean isDivyaDesam(){ return tags.contains("Divya Desam"); }
    public boolean isCelestial(){ return state.equals("Celestial"); }
    /** Google Maps link: coordinates when known, else temple+city search query.
     *  Opens Maps app/browser via intent; needs no API key and no permission. */
    public String mapsUrl(){
        if(isCelestial()) return "";
        if(lat!=0 && lng!=0) return "https://www.google.com/maps/search/?api=1&query="+lat+","+lng;
        try { return "https://www.google.com/maps/search/?api=1&query="
            + URLEncoder.encode(name+", "+city+", "+state, "UTF-8"); }
        catch(UnsupportedEncodingException e){ return "https://www.google.com/maps"; }
    }
}
