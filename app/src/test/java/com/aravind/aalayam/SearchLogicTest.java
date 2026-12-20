package com.aravind.aalayam;
import java.util.*;
public class SearchLogicTest{
 static void check(boolean c,String m){ if(!c) throw new AssertionError(m); System.out.println("PASS "+m); }
 public static void main(String[] a){
  List<Temple> all=TempleData.all();
  check(all.size()>=290,"at least 290 temples: "+all.size());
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
  check(shakti==21,"Shakti Peethams in app exactly 21: "+shakti);
  check(SearchLogic.filter(all,"sani","All",SearchLogic.NAVAGRAHA).size()>=1,"search Sani within Navagraha");
  check(SearchLogic.filter(all,"","Tamil Nadu",SearchLogic.NAVAGRAHA).size()==8,"Navagraha TN 8 + Thirunallar Puducherry");
  check(SearchLogic.collections().size()==12,"12 collection chips");
  // Maps URL builder
  Temple withCoords=aru.get(0);
  check(withCoords.mapsUrl().startsWith("https://www.google.com/maps/search/?api=1&query=")
        && withCoords.mapsUrl().contains(","),"maps url coords: "+withCoords.mapsUrl());
  Temple queryOnly=null; for(Temple t:all) if(!t.isCelestial()&&t.lat==0){queryOnly=t;break;}
  check(queryOnly!=null && queryOnly.mapsUrl().contains("query=") && !queryOnly.mapsUrl().contains(" "),
        "maps url query-encoded: "+queryOnly.mapsUrl());
  for(Temple t:all) if(t.isCelestial()) check(t.mapsUrl().isEmpty(),"celestial has no map "+t.name);
  for(Temple t:all) check(!t.hours.isEmpty()&&!t.poojas.isEmpty(),"timings present "+t.name);
  // v1.4 OpenNow
  check(OpenNow.status("Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM",7*60,3)==OpenNow.Status.OPEN,"open morning");
  check(OpenNow.status("Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM",13*60,3)==OpenNow.Status.CLOSED,"closed midday break");
  check(OpenNow.status("Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM",17*60,3)==OpenNow.Status.OPEN,"open evening");
  check(OpenNow.status("Morning ~6:00 AM - 12:00 PM; Evening ~4:00 PM - 8:30 PM",21*60,3)==OpenNow.Status.CLOSED,"closed night");
  check(OpenNow.status("Seasonal opening only - check official dates",10*60,3)==OpenNow.Status.UNKNOWN,"seasonal unknown");
  check(OpenNow.status("Celestial abode - no earthly darshan hours",10*60,3)==OpenNow.Status.UNKNOWN,"celestial unknown");
  check(OpenNow.status("Darshan most of the day; Suprabhatam ~3:00 AM (ticketed)",10*60,3)==OpenNow.Status.UNKNOWN,"most-of-day unknown not guessed");
  check(OpenNow.status("Ghat open all day; Ganga aarti at sunset",3*60,3)==OpenNow.Status.OPEN,"ghat all day open");
  check(OpenNow.status("~10:00 AM - 8:00 PM, closed Mondays (approx)",11*60,1)==OpenNow.Status.CLOSED,"closed Monday");
  check(OpenNow.status("~10:00 AM - 8:00 PM, closed Mondays (approx)",11*60,2)==OpenNow.Status.OPEN,"open Tuesday");
  check(OpenNow.status("~4:00 AM - 11:00 PM (approx)",12*60,5)==OpenNow.Status.OPEN,"single range open");
  long unknown=all.stream().filter(t->OpenNow.status(t.hours,10*60,3)==OpenNow.Status.UNKNOWN).count();
  check(unknown<40,"most temples parseable, unknown="+unknown);
  // v1.4 UserData favourites/recents/sort/share
  LinkedHashSet<String> favs=new LinkedHashSet<>();
  Temple t0=all.get(0), t1=all.get(1);
  check(UserData.toggleFavourite(favs,t0)&&favs.size()==1,"fav add");
  check(!UserData.toggleFavourite(favs,t0)&&favs.isEmpty(),"fav remove");
  UserData.toggleFavourite(favs,t0); UserData.toggleFavourite(favs,t1);
  LinkedHashSet<String> round=UserData.decodeSet(UserData.encode(favs));
  check(round.equals(favs),"fav encode/decode roundtrip");
  check(UserData.resolve(all,round).size()==2,"fav resolve");
  List<String> rec=new ArrayList<>();
  rec=UserData.addRecent(rec,t0); rec=UserData.addRecent(rec,t1); rec=UserData.addRecent(rec,t0);
  check(rec.size()==2&&rec.get(0).equals(UserData.key(t0)),"recent move-to-front dedupe");
  for(int i=0;i<20;i++) rec=UserData.addRecent(rec,all.get(i));
  check(rec.size()==UserData.RECENT_CAP,"recent capped");
  List<Temple> byName=UserData.sorted(all,UserData.Sort.NAME);
  check(byName.get(0).name.compareTo(byName.get(1).name)<=0,"sort name");
  List<Temple> byState=UserData.sorted(all,UserData.Sort.STATE);
  check(byState.get(0).state.compareTo(byState.get(1).state)<=0,"sort state");
  String share=UserData.shareText(t0);
  check(share.contains(t0.name)&&share.contains("google.com/maps"),"share text has name+maps");
  check(SearchLogic.filter(all,"navagraha","All").size()>=9,"search by group name");
  System.out.println("ALL TESTS PASSED ("+all.size()+" temples, Arupadai "+aru.size()+", Divya Desams "+dd.size()+", Shakti Peethams "+shakti+")");
 }
}
