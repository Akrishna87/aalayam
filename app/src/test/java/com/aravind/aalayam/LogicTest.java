package com.aravind.aalayam;
import java.util.*;
// OpenNow + UserData checks; build.sh runs this in CI.
public class LogicTest{
 static void check(boolean c,String m){ if(!c) throw new AssertionError(m); System.out.println("PASS "+m); }
 public static void main(String[] a){
  List<Temple> all=TempleData.all();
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
  check(OpenNow.status("Open round the clock",3*60,3)==OpenNow.Status.OPEN,"round the clock open");
  // 2026-12-30T03:30Z is 9:00 AM in India, whatever the phone's time zone is.
  Temple india=new Temple("X","Y","Tamil Nadu","D","~8:00 AM - 10:00 AM","P","N");
  long nineIst=1798601400000L;
  check(OpenNow.statusAt(india,nineIst)==OpenNow.Status.OPEN,"status uses temple time zone: open");
  check(OpenNow.statusAt(india,nineIst+2*3600_000L)==OpenNow.Status.CLOSED,"status uses temple time zone: closed");
  // Lists use the key as row id, so a duplicate would crash the app.
  Set<String> keys=new HashSet<>();
  for(Temple t:all) check(keys.add(UserData.key(t)),"unique key "+UserData.key(t));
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
  // v2.2 backup export/import
  LinkedHashSet<String> bfavs=new LinkedHashSet<>(Arrays.asList(UserData.key(t0),UserData.key(t1)));
  List<String> brec=Arrays.asList(UserData.key(t1),UserData.key(t0));
  String json=UserData.exportJson(bfavs,brec,"2.2","2026-12-20T14:57:00+05:30");
  check(json.contains("\"app\": \"Aalayam\"")&&json.contains("\"formatVersion\": 1"),"export header");
  UserData.Backup parsed=UserData.parseBackup(json);
  check(parsed.favourites.equals(new ArrayList<>(bfavs)),"export/import favourites round-trip");
  check(parsed.recents.equals(brec),"export/import recents round-trip");
  check(parsed.appVersion.equals("2.2")&&parsed.exportedAt.startsWith("2026-12-20"),"export metadata round-trip");
  // merge into a phone that already has one of them + an unknown temple in file
  UserData.Backup withUnknown=UserData.parseBackup(UserData.exportJson(
      Arrays.asList(UserData.key(t0),UserData.key(t1),"No Such Temple|Nowhere|Neverland"),
      Arrays.asList("Ghost Temple|Nowhere|Neverland"),"2.2","2026-12-20"));
  UserData.ImportResult merged=UserData.applyImport(all,withUnknown,
      new LinkedHashSet<>(Arrays.asList(UserData.key(t0))),new ArrayList<>(),false);
  check(merged.favAdded==1&&merged.favAlready==1&&merged.favSkipped==1,
      "import merge counts added/already/skipped: "+merged.favAdded+"/"+merged.favAlready+"/"+merged.favSkipped);
  check(merged.favourites.size()==2&&merged.recentSkipped==1,"import merge result + unknown recent skipped");
  // replace wipes existing favourites not in the file
  UserData.ImportResult replaced=UserData.applyImport(all,parsed,
      new LinkedHashSet<>(Arrays.asList(UserData.key(all.get(5)))),new ArrayList<>(),true);
  check(replaced.favourites.equals(bfavs)&&replaced.recents.equals(brec),"import replace");
  // name|city fallback if a state label changed between versions
  String movedKey=t0.name+"|"+t0.city+"|Old State Name";
  UserData.ImportResult fallback=UserData.applyImport(all,
      UserData.parseBackup(UserData.exportJson(Arrays.asList(movedKey),new ArrayList<>(),"2.1","x")),
      new LinkedHashSet<>(),new ArrayList<>(),false);
  check(fallback.favAdded==1&&fallback.favourites.contains(UserData.key(t0)),"import name|city fallback");
  // invalid files are rejected, not silently imported as empty
  for(String bad:new String[]{"", "hello", "{}", "{\"favourites\": [\"unterminated}"}){
      boolean threw=false;
      try{ UserData.parseBackup(bad); }catch(IllegalArgumentException e){ threw=true; }
      check(threw,"invalid backup rejected: "+bad);
  }
  // empty favourites export still parses (new phone, nothing starred yet)
  UserData.Backup empty=UserData.parseBackup(UserData.exportJson(new LinkedHashSet<>(),new ArrayList<>(),"2.2","x"));
  check(empty.favourites.isEmpty()&&empty.recents.isEmpty(),"empty backup round-trip");
  System.out.println("LOGIC TESTS PASSED ("+all.size()+" temples)");
 }
}
