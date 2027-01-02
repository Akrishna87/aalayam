package com.aravind.aalayam;
import java.util.*;
public class SearchLogicTest{
 static void check(boolean c,String m){ if(!c) throw new AssertionError(m); System.out.println("PASS "+m); }
 public static void main(String[] a){
  List<Temple> all=TempleData.all();
  check(all.size()==825,"exactly 825 temples: "+all.size());
  check(SearchLogic.filter(all,"","Goa").size()==10,"Goa batch: 10 temples");
  check(SearchLogic.filter(all,"","Punjab").size()==10,"Punjab batch: 10 temples");
  check(SearchLogic.filter(all,"","Haryana").size()==10,"Haryana batch: 10 temples");
  check(SearchLogic.filter(all,"","Delhi").size()==12,"Delhi batch: 12 temples");
  check(SearchLogic.filter(all,"","Jammu & Kashmir").size()==11,"Jammu & Kashmir batch: 11 temples");
  check(SearchLogic.filter(all,"","Assam").size()==11,"Assam batch: 11 temples");
  check(SearchLogic.filter(all,"","Arunachal Pradesh").size()==3,"Arunachal Pradesh batch: 3 temples");
  check(SearchLogic.filter(all,"","Manipur").size()==3,"Manipur batch: 3 temples");
  check(SearchLogic.filter(all,"","Meghalaya").size()==3,"Meghalaya batch: 3 temples");
  check(SearchLogic.filter(all,"","Nagaland").size()==2,"Nagaland batch: 2 temples");
  check(SearchLogic.filter(all,"","Sikkim").size()==3,"Sikkim batch: 3 temples");
  check(SearchLogic.filter(all,"","Tripura").size()==4,"Tripura batch: 4 temples");
  check(SearchLogic.filter(all,"","Bihar").size()==7,"Bihar batch: 7 temples");
  check(SearchLogic.filter(all,"","Jharkhand").size()==5,"Jharkhand batch: 5 temples");
  check(SearchLogic.filter(all,"","Chhattisgarh").size()==6,"Chhattisgarh batch: 6 temples");
  check(SearchLogic.filter(all,"","West Bengal").size()==36,"West Bengal batch: 36 temples");
  check(SearchLogic.filter(all,"","Odisha").size()==24,"Odisha batch: 24 temples");
  check(SearchLogic.filter(all,"","Uttarakhand").size()==30,"Uttarakhand batch: 30 temples");
  check(SearchLogic.filter(all,"","Himachal Pradesh").size()==25,"Himachal Pradesh batch: 25 temples");
  check(SearchLogic.filter(all,"","Rajasthan").size()==28,"Rajasthan batch: 28 temples");
  check(SearchLogic.filter(all,"","Madhya Pradesh").size()==27,"Madhya Pradesh batch: 27 temples");
  check(SearchLogic.filter(all,"","Gujarat").size()==43,"Gujarat batch: 43 temples");
  check(SearchLogic.filter(all,"","Uttar Pradesh").size()==51,"Uttar Pradesh batch: 51 temples");
  check(SearchLogic.filter(all,"","Maharashtra").size()==59,"Maharashtra batch: 59 temples");
  check(SearchLogic.filter(all,"","Andhra Pradesh").size()==36,"AP batch: 36 temples");
  check(SearchLogic.filter(all,"","Telangana").size()==19,"Telangana batch: 19 temples");
  check(SearchLogic.filter(all,"","Kerala").size()==56,"Kerala batch: 56 temples");
  check(SearchLogic.filter(all,"","Sri Lanka").size()==3,"Sri Lanka: 3 temples");
  check(SearchLogic.filter(all,"","Karnataka").size()==49,"Karnataka batch: 49 temples");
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
  // v1.3 groups
  check(SearchLogic.filter(all,"","All",SearchLogic.NAVAGRAHA).size()==9,"Navagraha exactly 9");
  check(SearchLogic.filter(all,"","All",SearchLogic.PANCHA_BHOOTA).size()==5,"Pancha Bhoota exactly 5");
  check(SearchLogic.filter(all,"","All",SearchLogic.SAPTA_PURI).size()==7,"Sapta Puri exactly 7");
  check(SearchLogic.filter(all,"","All",SearchLogic.CHAR_DHAM).size()==4,"Char Dham exactly 4");
  check(SearchLogic.filter(all,"","All",SearchLogic.JYOTIRLINGA).size()==12,"Jyotirlingas exactly 12");
  check(SearchLogic.filter(all,"","All",SearchLogic.PANCHARAMA).size()==5,"Pancharama exactly 5");
  check(SearchLogic.filter(all,"","All",SearchLogic.ASHTA_VINAYAK).size()==8,"Ashta Vinayak exactly 8");
  check(SearchLogic.filter(all,"","All",SearchLogic.SAPTA_VIDANGA).size()==7,"Sapta Vidanga exactly 7");
  int shakti=SearchLogic.filter(all,"","All",SearchLogic.SHAKTI).size();
  check(shakti==51,"Shakti Peethams exactly 51: "+shakti);
  check(SearchLogic.filter(all,"sani","All",SearchLogic.NAVAGRAHA).size()>=1,"search Sani within Navagraha");
  check(SearchLogic.filter(all,"","Tamil Nadu",SearchLogic.NAVAGRAHA).size()==8,"Navagraha TN 8 + Thirunallar Puducherry");
  check(SearchLogic.filter(all,"","All",SearchLogic.PAADAL).size()==107,"Paadal Petra tagged so far exactly 107");
  check(SearchLogic.collections().size()==13,"13 collection chips");
  // Maps URL builder
  Temple withCoords=aru.get(0);
  check(withCoords.mapsUrl().startsWith("https://www.google.com/maps/search/?api=1&query=")
        && withCoords.mapsUrl().contains(","),"maps url coords: "+withCoords.mapsUrl());
  Temple queryOnly=null; for(Temple t:all) if(!t.isCelestial()&&t.lat==0){queryOnly=t;break;}
  check(queryOnly!=null && queryOnly.mapsUrl().contains("query=") && !queryOnly.mapsUrl().contains(" "),
        "maps url query-encoded: "+queryOnly.mapsUrl());
  for(Temple t:all) if(t.isCelestial()) check(t.mapsUrl().isEmpty(),"celestial has no map "+t.name);
  for(Temple t:all) check(!t.hours.isEmpty()&&!t.poojas.isEmpty(),"timings present "+t.name);
  check(SearchLogic.filter(all,"navagraha","All").size()>=9,"search by group name");
  System.out.println("ALL TESTS PASSED ("+all.size()+" temples, Arupadai "+aru.size()+", Divya Desams "+dd.size()+", Shakti Peethams "+shakti+")");
 }
}
