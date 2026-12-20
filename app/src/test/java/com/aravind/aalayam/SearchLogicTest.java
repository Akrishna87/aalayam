package com.aravind.aalayam;
import java.util.*;
public class SearchLogicTest{
 static void check(boolean c,String m){ if(!c) throw new AssertionError(m); System.out.println("PASS "+m); }
 public static void main(String[] a){
  List<Temple> all=TempleData.all();
  check(all.size()>=250,"at least 250 temples: "+all.size());
  check(SearchLogic.filter(all,"murugan","All").size()>=2,"search murugan");
  check(SearchLogic.filter(all,"chennai","All").size()>=1,"search chennai");
  check(SearchLogic.filter(all,"","Tamil Nadu").size()>=10,"filter Tamil Nadu");
  check(SearchLogic.filter(all,"zzzz","All").isEmpty(),"no match empty");
  check(SearchLogic.filter(all,"shiva","Kerala").stream().allMatch(t->t.state.equals("Kerala")),"combined filter state");
  check(SearchLogic.states(all).get(0).equals("All"),"states starts All");
  // Collections
  List<Temple> aru=SearchLogic.filter(all,"","All",SearchLogic.ARUPADAI);
  check(aru.size()==6,"Arupadai Veedu exactly 6: "+aru.size());
  List<Temple> dd=SearchLogic.filter(all,"","All",SearchLogic.DIVYA);
  check(dd.size()==108,"Divya Desams exactly 108: "+dd.size());
  check(dd.stream().filter(Temple::isCelestial).count()==2,"2 celestial Divya Desams");
  check(SearchLogic.filter(all,"srirangam","All",SearchLogic.DIVYA).size()>=1,"search within Divya Desams");
  // Maps URL builder
  Temple withCoords=aru.get(0);
  check(withCoords.mapsUrl().startsWith("https://www.google.com/maps/search/?api=1&query=")
        && withCoords.mapsUrl().contains(","),"maps url coords: "+withCoords.mapsUrl());
  Temple queryOnly=null; for(Temple t:all) if(!t.isCelestial()&&t.lat==0){queryOnly=t;break;}
  check(queryOnly!=null && queryOnly.mapsUrl().contains("query=") && !queryOnly.mapsUrl().contains(" "),
        "maps url query-encoded: "+queryOnly.mapsUrl());
  for(Temple t:all) if(t.isCelestial()) check(t.mapsUrl().isEmpty(),"celestial has no map "+t.name);
  for(Temple t:all) check(!t.hours.isEmpty()&&!t.poojas.isEmpty(),"timings present "+t.name);
  System.out.println("ALL TESTS PASSED ("+all.size()+" temples, Arupadai "+aru.size()+", Divya Desams "+dd.size()+")");
 }
}
