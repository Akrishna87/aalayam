package com.aravind.aalayam;
import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.*;
import android.view.*;
import android.widget.*;
import java.util.*;

public class MainActivity extends Activity {
    static final int MAROON=Color.rgb(92,20,28), SAFFRON=Color.rgb(232,119,34),
        CREAM=Color.rgb(255,248,235), CARD=Color.WHITE, INK=Color.rgb(51,32,24),
        MUTED=Color.rgb(120,90,70), GOLD=Color.rgb(201,148,44);
    List<Temple> all; String selectedState="All"; String query=""; String collection=SearchLogic.ALL;
    LinearLayout listBox; TextView countView; Temple detail=null;

    GradientDrawable bg(int color,int radius){ GradientDrawable g=new GradientDrawable();
        g.setColor(color); g.setCornerRadius(radius); return g; }
    TextView tv(String s,int size,int color,boolean bold){
        TextView t=new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color);
        if(bold) t.setTypeface(Typeface.DEFAULT_BOLD); return t; }
    int dp(int v){ return (int)(v*getResources().getDisplayMetrics().density); }

    @Override protected void onCreate(Bundle b){ super.onCreate(b); all=TempleData.all(); showList(); }
    @Override public void onBackPressed(){ if(detail!=null){detail=null;showList();} else super.onBackPressed(); }

    void showList(){
        ScrollView scroll=new ScrollView(this); scroll.setBackgroundColor(CREAM);
        LinearLayout root=new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(18),dp(22),dp(18),dp(28)); scroll.addView(root);

        LinearLayout header=new LinearLayout(this); header.setOrientation(LinearLayout.VERTICAL);
        header.setBackground(bg(MAROON,dp(20))); header.setPadding(dp(20),dp(20),dp(20),dp(20));
        header.addView(tv("🛕  Aalayam",30,Color.WHITE,true));
        header.addView(tv("Hindu temples of India — darshan & pooja timings",15,Color.rgb(255,220,180),false));
        TextView sub=tv(all.size()+" famous temples curated • Offline • No ads",13,Color.rgb(255,235,210),false);
        sub.setPadding(0,dp(6),0,0); header.addView(sub); root.addView(header);

        EditText search=new EditText(this); search.setHint("Search temple, city or deity… e.g. Murugan, Chennai, Shiva");
        search.setText(query); search.setSingleLine(true); search.setTextColor(INK);
        search.setHintTextColor(MUTED); search.setBackground(bg(CARD,dp(14)));
        search.setPadding(dp(16),dp(14),dp(16),dp(14));
        LinearLayout.LayoutParams sp=new LinearLayout.LayoutParams(-1,-2); sp.topMargin=dp(16);
        root.addView(search,sp);
        search.addTextChangedListener(new TextWatcher(){
            public void beforeTextChanged(CharSequence s,int a,int c,int d){}
            public void onTextChanged(CharSequence s,int a,int c,int d){ query=s.toString(); renderList(); }
            public void afterTextChanged(Editable s){} });

        HorizontalScrollView chsv=new HorizontalScrollView(this); chsv.setHorizontalScrollBarEnabled(false);
        LinearLayout cchips=new LinearLayout(this); cchips.setOrientation(LinearLayout.HORIZONTAL);
        cchips.setPadding(0,dp(14),0,dp(2));
        for(final String col: SearchLogic.collections()){
            TextView chip=tv(col,14, col.equals(collection)?Color.WHITE:MAROON, true);
            chip.setBackground(bg(col.equals(collection)?MAROON:Color.rgb(255,232,204),dp(20)));
            chip.setPadding(dp(16),dp(9),dp(16),dp(9));
            LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(-2,-2); cp.rightMargin=dp(8);
            chip.setOnClickListener(v->{ collection=col; showList(); });
            cchips.addView(chip,cp);
        }
        chsv.addView(cchips); root.addView(chsv);

        HorizontalScrollView hsv=new HorizontalScrollView(this); hsv.setHorizontalScrollBarEnabled(false);
        LinearLayout chips=new LinearLayout(this); chips.setOrientation(LinearLayout.HORIZONTAL);
        chips.setPadding(0,dp(14),0,dp(4));
        for(final String st: SearchLogic.states(all)){
            TextView chip=tv(st,14, st.equals(selectedState)?Color.WHITE:MAROON, true);
            chip.setBackground(bg(st.equals(selectedState)?SAFFRON:Color.rgb(255,232,204),dp(20)));
            chip.setPadding(dp(16),dp(9),dp(16),dp(9));
            LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(-2,-2); cp.rightMargin=dp(8);
            chip.setOnClickListener(v->{ selectedState=st; showList(); });
            chips.addView(chip,cp);
        }
        hsv.addView(chips); root.addView(hsv);

        countView=tv("",13,MUTED,false); countView.setPadding(dp(2),dp(10),0,dp(8)); root.addView(countView);
        listBox=new LinearLayout(this); listBox.setOrientation(LinearLayout.VERTICAL); root.addView(listBox);

        TextView foot=tv("Timings are approximate and change on festivals, eclipses and special days — please verify before visiting. Aalayam v1 is a curated list, not literally every temple in India.",12,MUTED,false);
        foot.setPadding(dp(4),dp(18),dp(4),0); root.addView(foot);
        setContentView(scroll); renderList();
    }

    void renderList(){
        if(listBox==null) return; listBox.removeAllViews();
        List<Temple> shown=SearchLogic.filter(all,query,selectedState,collection);
        countView.setText(shown.size()+" temple"+(shown.size()==1?"":"s")+" found");
        if(shown.isEmpty()){ listBox.addView(tv("No temples match. Try another search.",15,MUTED,false)); return; }
        for(final Temple t: shown){
            LinearLayout card=new LinearLayout(this); card.setOrientation(LinearLayout.VERTICAL);
            card.setBackground(bg(CARD,dp(16))); card.setPadding(dp(18),dp(16),dp(18),dp(16));
            card.setElevation(dp(2));
            card.addView(tv(t.name,18,MAROON,true));
            card.addView(tv(t.city+" • "+t.state,14,SAFFRON,true));
            if(!t.tags.isEmpty()){ TextView tg=tv("🏷️ "+t.tags,12,GOLD,true); tg.setPadding(0,dp(4),0,0); card.addView(tg); }
            TextView d=tv(t.deity,14,INK,false); d.setPadding(0,dp(4),0,0); card.addView(d);
            TextView h=tv("🕐 "+t.hours,13,MUTED,false); h.setPadding(0,dp(6),0,0); card.addView(h);
            card.setOnClickListener(v->showDetail(t));
            LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.bottomMargin=dp(12);
            listBox.addView(card,lp);
        }
    }

    void section(LinearLayout root,String title,String body){
        TextView h=tv(title,15,SAFFRON,true); h.setPadding(0,dp(18),0,dp(4)); root.addView(h);
        root.addView(tv(body,16,INK,false));
    }
    void showDetail(Temple t){
        detail=t;
        ScrollView scroll=new ScrollView(this); scroll.setBackgroundColor(CREAM);
        LinearLayout root=new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(18),dp(20),dp(18),dp(30)); scroll.addView(root);
        TextView back=tv("←  All temples",16,MAROON,true); back.setPadding(0,0,0,dp(14));
        back.setOnClickListener(v->{detail=null;showList();}); root.addView(back);

        LinearLayout header=new LinearLayout(this); header.setOrientation(LinearLayout.VERTICAL);
        header.setBackground(bg(MAROON,dp(20))); header.setPadding(dp(20),dp(20),dp(20),dp(20));
        header.addView(tv("🛕",34,Color.WHITE,false));
        header.addView(tv(t.name,26,Color.WHITE,true));
        header.addView(tv(t.city+" • "+t.state,16,Color.rgb(255,220,180),true));
        root.addView(header);

        if(!t.tags.isEmpty()) section(root,"GROUPS / COLLECTIONS",t.tags);
        section(root,"DEITY",t.deity);
        section(root,"OPENING / DARSHAN HOURS (approx)",t.hours);
        section(root,"MAIN POOJAS / AARTIS",t.poojas);
        section(root,"GOOD TO KNOW",t.note);
        if(!t.isCelestial()){
            TextView maps=tv("📍  Open in Google Maps",16,Color.WHITE,true);
            maps.setGravity(Gravity.CENTER); maps.setBackground(bg(SAFFRON,dp(14)));
            maps.setPadding(dp(16),dp(14),dp(16),dp(14));
            LinearLayout.LayoutParams mp=new LinearLayout.LayoutParams(-1,-2); mp.topMargin=dp(22);
            maps.setOnClickListener(v->{
                try{ startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(t.mapsUrl()))); }
                catch(Exception e){ Toast.makeText(this,"No maps app found",Toast.LENGTH_SHORT).show(); }
            });
            root.addView(maps,mp);
        }
        TextView warn=tv("⚠️ Timings change on festivals — verify before visiting.",14,MAROON,true);
        warn.setBackground(bg(Color.rgb(255,232,204),dp(12))); warn.setPadding(dp(14),dp(12),dp(14),dp(12));
        LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.topMargin=dp(22);
        root.addView(warn,lp);
        setContentView(scroll);
    }
}
