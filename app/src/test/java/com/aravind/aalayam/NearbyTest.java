package com.aravind.aalayam;
import java.util.*;
public class NearbyTest{
 static void check(boolean c,String m){ if(!c) throw new AssertionError(m); System.out.println("PASS "+m); }
 static boolean near(double a,double b,double tol){ return Math.abs(a-b)<=tol; }
 public static void main(String[] a){
  List<Temple> all=TempleData.all();

  // Haversine sanity: Chennai -> Madurai is ~420 km straight-line.
  double chennaiMadurai=Nearby.haversineKm(13.0827,80.2707,9.9252,78.1198);
  check(near(chennaiMadurai,420,25),"haversine Chennai-Madurai ~420km: "+chennaiMadurai);
  check(near(Nearby.haversineKm(13.0,80.0,13.0,80.0),0,0.001),"haversine same point = 0");
  // 1 degree of latitude ~= 111 km.
  check(near(Nearby.haversineKm(13.0,80.0,14.0,80.0),111.2,1.5),"haversine 1deg lat ~111km");

  // Distance formatting is always approximate.
  check(Nearby.formatDistance(0.42).equals("~400 m"),"format metres: "+Nearby.formatDistance(0.42));
  check(Nearby.formatDistance(3.24).equals("~3.2 km"),"format one decimal: "+Nearby.formatDistance(3.24));
  check(Nearby.formatDistance(42.6).equals("~43 km"),"format rounded km: "+Nearby.formatDistance(42.6));

  // Coverage: every earthly temple resolves to coordinates; celestial never does.
  int earthly=0, missing=0;
  for(Temple t:all){
   if(t.isCelestial()){ check(Nearby.coordsOf(t)==null,"celestial has no coords "+t.name); }
   else{
    earthly++;
    double[] c=Nearby.coordsOf(t);
    if(c==null){ missing++; System.out.println("MISSING coords: "+t.name+" | "+t.city+" | "+t.state); }
    else check(c[0]>5&&c[0]<38&&c[1]>60&&c[1]<98,"coords in South Asia region "+t.name); // v2.5: Shakti Peethams in Pakistan/Bangladesh/Nepal/Tibet/Sri Lanka
   }
  }
  check(missing==0,"100% city coverage ("+earthly+" earthly temples)");
  check(earthly==all.size()-2,"2 celestial excluded from nearby");

  // Towns that share a name must not swap places on the map.
  for(Temple t:all){
   if(t.name.equals("Jagdish Temple")) check(near(Nearby.coordsOf(t)[1],73.7,0.3),"Udaipur in Rajasthan, not Tripura");
   if(t.name.equals("Tripura Sundari Temple")&&t.state.equals("Tripura")) check(near(Nearby.coordsOf(t)[1],91.5,0.3),"Udaipur in Tripura");
   if(t.name.equals("Janaki Sthan Temple")) check(near(Nearby.coordsOf(t)[1],85.5,0.3),"Sitamarhi in Bihar, not UP");
   if(t.name.equals("Sita Samahit Sthal")) check(near(Nearby.coordsOf(t)[1],82.5,0.3),"Sitamarhi in UP");
  }

  // Sorting from Mylapore, Chennai: nearest first, Chennai temples on top.
  List<Nearby.Scored> fromChennai=Nearby.sortedByDistance(all,13.0339,80.2697,0);
  check(fromChennai.size()==earthly,"all earthly temples sorted: "+fromChennai.size());
  for(int i=1;i<fromChennai.size();i++)
   check(fromChennai.get(i).km>=fromChennai.get(i-1).km-1e-9,"sorted ascending at "+i);
  check(fromChennai.get(0).temple.city.contains("Chennai"),
        "nearest to Mylapore is a Chennai temple: "+fromChennai.get(0).temple.name);
  check(fromChennai.get(0).km<5,"nearest Chennai temple <5km: "+fromChennai.get(0).km);

  // Radius filter: 25 km around Chennai keeps only nearby temples.
  List<Nearby.Scored> r25=Nearby.sortedByDistance(all,13.0827,80.2707,25);
  check(!r25.isEmpty()&&r25.size()<fromChennai.size(),"25km radius filters: "+r25.size());
  for(Nearby.Scored s:r25) check(s.km<=25,"within 25km "+s.temple.name+" "+s.km);
  check(r25.stream().anyMatch(s->s.temple.city.contains("Chennai")),"25km includes Chennai temples");
  check(r25.stream().noneMatch(s->s.temple.city.equals("Madurai")),"25km excludes Madurai");

  // Radius filter from Madurai finds Madurai temples first.
  List<Nearby.Scored> r10=Nearby.sortedByDistance(all,9.9252,78.1198,10);
  check(!r10.isEmpty()&&r10.get(0).temple.city.contains("Madurai"),
        "10km from Madurai starts with Madurai: "+(r10.isEmpty()?"empty":r10.get(0).temple.name));

  // Empty radius in the middle of nowhere is empty, not a crash.
  check(Nearby.sortedByDistance(all,0,0,10).isEmpty(),"far-away radius empty");

  // Nearest-city fallback naming (offline Geocoder substitute).
  check(Nearby.nearestCityName(13.05,80.25).equals("Chennai"),
        "nearest city Chennai: "+Nearby.nearestCityName(13.05,80.25));
  check(Nearby.nearestCityName(9.93,78.12).equals("Madurai"),
        "nearest city Madurai: "+Nearby.nearestCityName(9.93,78.12));
  check(Nearby.nearestCityName(19.08,72.88).equals("Mumbai"),
        "nearest city Mumbai: "+Nearby.nearestCityName(19.08,72.88));

  // City-string resolution variants.
  check(Nearby.coordsOfCity("Chennai (Mylapore)")!=null,"coords parenthetical city");
  check(Nearby.coordsOfCity("Thirumogur, Madurai")!=null,"coords village, district");
  check(Nearby.coordsOfCity("Tirupati / Tirumala")!=null,"coords slash city");
  check(Nearby.coordsOfCity("Nowhere Nagar")==null,"unknown city null, not guessed");

  System.out.println("ALL NEARBY TESTS PASSED ("+earthly+" earthly temples with coords)");
 }
}
