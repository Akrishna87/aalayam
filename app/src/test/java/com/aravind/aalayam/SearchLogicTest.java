package com.aravind.aalayam;
import java.util.*;
public class SearchLogicTest{
 static void check(boolean c,String m){ if(!c) throw new AssertionError(m); System.out.println("PASS "+m); }
 public static void main(String[] a){
  List<Temple> all=TempleData.all();
  check(all.size()>=120,"at least 120 temples: "+all.size());
  check(SearchLogic.filter(all,"murugan","All").size()>=2,"search murugan");
  check(SearchLogic.filter(all,"chennai","All").size()>=1,"search chennai");
  check(SearchLogic.filter(all,"","Tamil Nadu").size()>=10,"filter Tamil Nadu");
  check(SearchLogic.filter(all,"zzzz","All").isEmpty(),"no match empty");
  check(SearchLogic.filter(all,"shiva","Kerala").stream().allMatch(t->t.state.equals("Kerala")),"combined filter state");
  check(SearchLogic.states(all).get(0).equals("All"),"states starts All");
  for(Temple t:all) check(!t.hours.isEmpty()&&!t.poojas.isEmpty(),"timings present "+t.name);
  System.out.println("ALL TESTS PASSED ("+all.size()+" temples)");
 }
}
