package com.aravind.aalayam;
import android.app.Activity;
import android.content.*;
import android.content.res.Configuration;
import android.graphics.*;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.*;
import android.view.*;
import android.widget.*;
import java.util.*;

public class MainActivity extends Activity {
    // Palette (light / dark, follows system night mode)
    boolean dark;
    int BG, CARD, INK, MUTED, CHIP_BG, NAV_BG;
    static final int MAROON=Color.rgb(92,20,28), SAFFRON=Color.rgb(232,119,34),
        GOLD=Color.rgb(201,148,44), CREAM_TXT=Color.rgb(255,235,210);
    static final int[] AVATAR={Color.rgb(232,119,34),Color.rgb(160,40,50),Color.rgb(201,148,44),
        Color.rgb(46,125,90),Color.rgb(70,90,160),Color.rgb(130,60,140),Color.rgb(190,80,30)};

    List<Temple> all;
    String selectedState="All", query="", collection=SearchLogic.ALL;
    UserData.Sort sort=UserData.Sort.NAME;
    int tab=0; // 0 Home 1 Groups 2 Favourites 3 Recent
    Temple detail=null;
    LinkedHashSet<String> favs; List<String> recents;
    SharedPreferences prefs;
    ListView listView; TextView countView; TempleAdapter adapter;
    List<Temple> shown=new ArrayList<>();

    int dp(int v){ return (int)(v*getResources().getDisplayMetrics().density); }
    GradientDrawable bg(int color,int radius){ GradientDrawable g=new GradientDrawable();
        g.setColor(color); g.setCornerRadius(radius); return g; }
    GradientDrawable gradient(int c1,int c2,int radius){
        GradientDrawable g=new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{c1,c2});
        g.setCornerRadius(radius); return g; }
    TextView tv(String s,int size,int color,boolean bold){
        TextView t=new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color);
        if(bold) t.setTypeface(Typeface.DEFAULT_BOLD); return t; }
    LinearLayout.LayoutParams lp(int w,int h,int top,int bottom){
        LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(w,h);
        p.topMargin=dp(top); p.bottomMargin=dp(bottom); return p; }

    @Override protected void onCreate(Bundle b){
        super.onCreate(b);
        dark=(getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK)
             ==Configuration.UI_MODE_NIGHT_YES;
        BG     = dark?Color.rgb(24,16,18):Color.rgb(255,248,235);
        CARD   = dark?Color.rgb(42,30,33):Color.WHITE;
        INK    = dark?Color.rgb(245,232,220):Color.rgb(51,32,24);
        MUTED  = dark?Color.rgb(190,165,150):Color.rgb(120,90,70);
        CHIP_BG= dark?Color.rgb(64,42,38):Color.rgb(255,232,204);
        NAV_BG = dark?Color.rgb(34,22,25):Color.WHITE;
        getWindow().setStatusBarColor(MAROON);
        all=TempleData.all();
        prefs=getSharedPreferences("aalayam",MODE_PRIVATE);
        favs=UserData.decodeSet(prefs.getString("favourites",""));
        recents=UserData.decodeList(prefs.getString("recents",""));
        showTab();
    }
    void savePrefs(){
        prefs.edit().putString("favourites",UserData.encode(favs))
                    .putString("recents",UserData.encode(recents)).apply();
    }
    @Override public void onBackPressed(){
        if(detail!=null){ detail=null; showTab(); }
        else if(tab!=0){ tab=0; showTab(); }
        else super.onBackPressed();
    }
    OpenNow.Status statusNow(Temple t){
        Calendar c=Calendar.getInstance();
        int mins=c.get(Calendar.HOUR_OF_DAY)*60+c.get(Calendar.MINUTE);
        int dow=((c.get(Calendar.DAY_OF_WEEK)+5)%7)+1; // Mon=1..Sun=7
        return OpenNow.status(t.hours,mins,dow);
    }
    boolean isFav(Temple t){ return favs.contains(UserData.key(t)); }

    // ---------- shell with bottom navigation ----------
    LinearLayout shell(){
        LinearLayout root=new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(BG);
        return root;
    }
    void addBottomNav(LinearLayout root){
        LinearLayout nav=new LinearLayout(this); nav.setOrientation(LinearLayout.HORIZONTAL);
        nav.setBackgroundColor(NAV_BG); nav.setPadding(dp(8),dp(6),dp(8),dp(10));
        nav.setElevation(dp(8));
        String[][] items={{"🏠","Home"},{"🏷️","Groups"},{"⭐","Favourites"},{"🕘","Recent"}};
        for(int i=0;i<items.length;i++){
            final int idx=i;
            LinearLayout item=new LinearLayout(this); item.setOrientation(LinearLayout.VERTICAL);
            item.setGravity(Gravity.CENTER); item.setPadding(dp(4),dp(6),dp(4),dp(6));
            if(tab==i) item.setBackground(bg(CHIP_BG,dp(16)));
            TextView icon=tv(items[i][0],19,INK,false); icon.setGravity(Gravity.CENTER);
            TextView label=tv(items[i][1],12,tab==i?SAFFRON:MUTED,tab==i);
            label.setGravity(Gravity.CENTER);
            item.addView(icon); item.addView(label);
            item.setOnClickListener(v->{ tab=idx; detail=null; showTab(); });
            nav.addView(item,new LinearLayout.LayoutParams(0,-2,1f));
        }
        root.addView(nav);
    }
    void showTab(){
        if(tab==1) showGroups(); else showListTab();
    }

    // ---------- list tabs (Home / Favourites / Recent) ----------
    void showListTab(){
        LinearLayout root=shell();
        LinearLayout body=new LinearLayout(this); body.setOrientation(LinearLayout.VERTICAL);
        body.setPadding(dp(16),dp(16),dp(16),0);
        root.addView(body,new LinearLayout.LayoutParams(-1,0,1f));

        if(tab==0){
            LinearLayout header=new LinearLayout(this); header.setOrientation(LinearLayout.VERTICAL);
            header.setBackground(gradient(MAROON,Color.rgb(160,60,25),dp(24)));
            header.setPadding(dp(20),dp(18),dp(20),dp(18)); header.setElevation(dp(4));
            header.addView(tv("🛕  Aalayam",29,Color.WHITE,true));
            header.addView(tv("Hindu temples of India — darshan & pooja timings",14,CREAM_TXT,false));
            TextView sub=tv(all.size()+" temples • 108 Divya Desams • Arupadai Veedu • Navagraha • Offline",
                12,Color.rgb(255,220,180),false);
            sub.setPadding(0,dp(6),0,0); header.addView(sub);
            body.addView(header);

            // search + clear
            LinearLayout searchRow=new LinearLayout(this); searchRow.setOrientation(LinearLayout.HORIZONTAL);
            searchRow.setBackground(bg(CARD,dp(16))); searchRow.setElevation(dp(2));
            searchRow.setPadding(dp(6),dp(2),dp(6),dp(2));
            final EditText search=new EditText(this);
            search.setHint("Search temple, city, deity, group…");
            search.setText(query); search.setSelection(query.length());
            search.setSingleLine(true); search.setTextColor(INK); search.setHintTextColor(MUTED);
            search.setBackgroundColor(Color.TRANSPARENT); search.setPadding(dp(12),dp(12),dp(4),dp(12));
            searchRow.addView(search,new LinearLayout.LayoutParams(0,-2,1f));
            final TextView clear=tv("✕",17,MUTED,true); clear.setPadding(dp(10),dp(10),dp(10),dp(10));
            clear.setVisibility(query.isEmpty()?View.GONE:View.VISIBLE);
            clear.setOnClickListener(v->{ query=""; showListTab(); });
            searchRow.addView(clear);
            body.addView(searchRow,lp(-1,-2,14,0));
            search.addTextChangedListener(new TextWatcher(){
                public void beforeTextChanged(CharSequence s,int a,int c,int d){}
                public void onTextChanged(CharSequence s,int a,int c,int d){
                    query=s.toString();
                    clear.setVisibility(query.isEmpty()?View.GONE:View.VISIBLE);
                    refreshList(); }
                public void afterTextChanged(Editable s){} });

            if(!SearchLogic.ALL.equals(collection)){
                TextView active=tv("🏷️  "+collection+"   ✕ clear",14,Color.WHITE,true);
                active.setBackground(bg(MAROON,dp(20))); active.setPadding(dp(16),dp(9),dp(16),dp(9));
                active.setOnClickListener(v->{ collection=SearchLogic.ALL; showListTab(); });
                LinearLayout wrap=new LinearLayout(this); wrap.addView(active);
                body.addView(wrap,lp(-1,-2,12,0));
            }
            // state chips
            HorizontalScrollView hsv=new HorizontalScrollView(this);
            hsv.setHorizontalScrollBarEnabled(false);
            LinearLayout chips=new LinearLayout(this); chips.setOrientation(LinearLayout.HORIZONTAL);
            chips.setPadding(0,dp(12),0,dp(2));
            for(final String st: SearchLogic.states(all)){
                boolean sel=st.equals(selectedState);
                TextView chip=tv(st,13,sel?Color.WHITE:(dark?CREAM_TXT:MAROON),true);
                chip.setBackground(bg(sel?SAFFRON:CHIP_BG,dp(20)));
                chip.setPadding(dp(15),dp(8),dp(15),dp(8));
                LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(-2,-2); cp.rightMargin=dp(8);
                chip.setOnClickListener(v->{ selectedState=st; showListTab(); });
                chips.addView(chip,cp);
            }
            hsv.addView(chips); body.addView(hsv);
        } else {
            body.addView(tv(tab==2?"⭐  Favourites":"🕘  Recently viewed",26,INK,true));
            body.addView(tv(tab==2?"Temples you starred, saved on this phone"
                                   :"Last temples you opened",14,MUTED,false));
        }

        // count + sort row
        LinearLayout row=new LinearLayout(this); row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        countView=tv("",13,MUTED,false);
        row.addView(countView,new LinearLayout.LayoutParams(0,-2,1f));
        if(tab==0){
            TextView sortBtn=tv("⇅ Sort: "+(sort==UserData.Sort.NAME?"Name A–Z":"State"),13,SAFFRON,true);
            sortBtn.setBackground(bg(CHIP_BG,dp(16))); sortBtn.setPadding(dp(12),dp(7),dp(12),dp(7));
            sortBtn.setOnClickListener(v->{
                sort=sort==UserData.Sort.NAME?UserData.Sort.STATE:UserData.Sort.NAME;
                showListTab(); });
            row.addView(sortBtn);
        }
        body.addView(row,lp(-1,-2,10,8));

        listView=new ListView(this); listView.setDivider(null); listView.setDividerHeight(0);
        listView.setClipToPadding(false); listView.setPadding(0,0,0,dp(16));
        adapter=new TempleAdapter(); listView.setAdapter(adapter);
        listView.setOnItemClickListener((p,v,pos,id)->showDetail(shown.get(pos)));
        body.addView(listView,new LinearLayout.LayoutParams(-1,0,1f));

        addBottomNav(root);
        setContentView(root);
        refreshList();
    }
    void refreshList(){
        if(adapter==null) return;
        if(tab==0) shown=UserData.sorted(SearchLogic.filter(all,query,selectedState,collection),sort);
        else if(tab==2) shown=UserData.sorted(UserData.resolve(all,favs),UserData.Sort.NAME);
        else shown=UserData.resolve(all,recents);
        countView.setText(shown.isEmpty() ? emptyText()
            : shown.size()+" temple"+(shown.size()==1?"":"s"));
        adapter.notifyDataSetChanged();
    }
    String emptyText(){
        if(tab==2) return "No favourites yet — tap ☆ on any temple.";
        if(tab==3) return "Nothing viewed yet — open a temple and it will appear here.";
        return "No temples match. Try another search.";
    }

    class TempleAdapter extends BaseAdapter{
        public int getCount(){ return shown.size(); }
        public Object getItem(int p){ return shown.get(p); }
        public long getItemId(int p){ return p; }
        public View getView(int pos,View convert,ViewGroup parent){
            final Temple t=shown.get(pos);
            LinearLayout card=new LinearLayout(MainActivity.this);
            card.setOrientation(LinearLayout.HORIZONTAL);
            card.setBackground(bg(CARD,dp(18))); card.setElevation(dp(2));
            card.setPadding(dp(14),dp(14),dp(10),dp(14));
            // avatar circle with initial
            TextView avatar=tv(t.name.substring(0,1),20,Color.WHITE,true);
            avatar.setGravity(Gravity.CENTER);
            GradientDrawable circle=new GradientDrawable(); circle.setShape(GradientDrawable.OVAL);
            circle.setColor(AVATAR[Math.abs(t.name.hashCode())%AVATAR.length]);
            avatar.setBackground(circle);
            card.addView(avatar,new LinearLayout.LayoutParams(dp(48),dp(48)));
            LinearLayout texts=new LinearLayout(MainActivity.this);
            texts.setOrientation(LinearLayout.VERTICAL); texts.setPadding(dp(12),0,dp(4),0);
            texts.addView(tv(t.name,17,INK,true));
            texts.addView(tv(t.city+" • "+t.state,13,SAFFRON,true));
            TextView d=tv(t.deity,13,MUTED,false); d.setPadding(0,dp(3),0,0); texts.addView(d);
            // status + first group pill row
            LinearLayout pills=new LinearLayout(MainActivity.this);
            pills.setOrientation(LinearLayout.HORIZONTAL); pills.setPadding(0,dp(7),0,0);
            OpenNow.Status st=statusNow(t);
            TextView pill=tv(OpenNow.label(st),11,Color.WHITE,true);
            pill.setBackground(bg(st==OpenNow.Status.OPEN?Color.rgb(46,139,87)
                :st==OpenNow.Status.CLOSED?Color.rgb(178,60,50):Color.rgb(140,130,120),dp(12)));
            pill.setPadding(dp(9),dp(4),dp(9),dp(4));
            pills.addView(pill);
            if(!t.tags.isEmpty()){
                String first=t.tags.split("  -  ")[0];
                TextView gp=tv(first,11,dark?CREAM_TXT:MAROON,true);
                gp.setBackground(bg(CHIP_BG,dp(12))); gp.setPadding(dp(9),dp(4),dp(9),dp(4));
                LinearLayout.LayoutParams gpLp=new LinearLayout.LayoutParams(-2,-2);
                gpLp.leftMargin=dp(6); pills.addView(gp,gpLp);
            }
            texts.addView(pills);
            TextView h=tv("🕐 "+t.hours,12,MUTED,false); h.setPadding(0,dp(6),0,0); texts.addView(h);
            card.addView(texts,new LinearLayout.LayoutParams(0,-2,1f));
            final TextView star=tv(isFav(t)?"★":"☆",24,isFav(t)?GOLD:MUTED,false);
            star.setPadding(dp(8),dp(2),dp(8),dp(8));
            star.setOnClickListener(v->{
                boolean now=UserData.toggleFavourite(favs,t); savePrefs();
                star.setText(now?"★":"☆"); star.setTextColor(now?GOLD:MUTED);
                if(tab==2) refreshList();
                Toast.makeText(MainActivity.this,now?"Added to favourites ⭐":"Removed from favourites",
                    Toast.LENGTH_SHORT).show();
            });
            card.addView(star);
            LinearLayout wrap=new LinearLayout(MainActivity.this);
            wrap.setOrientation(LinearLayout.VERTICAL); wrap.setPadding(0,0,0,dp(12));
            wrap.addView(card);
            return wrap;
        }
    }

    // ---------- groups tab ----------
    void showGroups(){
        LinearLayout root=shell();
        ScrollView scroll=new ScrollView(this);
        LinearLayout body=new LinearLayout(this); body.setOrientation(LinearLayout.VERTICAL);
        body.setPadding(dp(16),dp(16),dp(16),dp(20)); scroll.addView(body);
        root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1f));
        body.addView(tv("🏷️  Temple groups",26,INK,true));
        body.addView(tv("Sacred collections — tap one to explore",14,MUTED,false));
        Map<String,String> icons=new HashMap<>();
        icons.put(SearchLogic.ALL,"🛕"); icons.put(SearchLogic.ARUPADAI,"🦚");
        icons.put(SearchLogic.DIVYA,"🪷"); icons.put(SearchLogic.NAVAGRAHA,"🪐");
        icons.put(SearchLogic.PANCHA_BHOOTA,"🌍"); icons.put(SearchLogic.JYOTIRLINGA,"🔱");
        icons.put(SearchLogic.SHAKTI,"🌺"); icons.put(SearchLogic.SAPTA_PURI,"🏙️");
        icons.put(SearchLogic.CHAR_DHAM,"🏔️"); icons.put(SearchLogic.PANCHARAMA,"🕉️");
        icons.put(SearchLogic.ASHTA_VINAYAK,"🐘"); icons.put(SearchLogic.SAPTA_VIDANGA,"💃");
        for(final String col: SearchLogic.collections()){
            int n=SearchLogic.filter(all,"","All",col).size();
            LinearLayout card=new LinearLayout(this); card.setOrientation(LinearLayout.HORIZONTAL);
            card.setGravity(Gravity.CENTER_VERTICAL);
            card.setBackground(bg(CARD,dp(18))); card.setElevation(dp(2));
            card.setPadding(dp(16),dp(16),dp(16),dp(16));
            card.addView(tv(icons.containsKey(col)?icons.get(col):"🛕",26,INK,false));
            LinearLayout texts=new LinearLayout(this); texts.setOrientation(LinearLayout.VERTICAL);
            texts.setPadding(dp(14),0,0,0);
            texts.addView(tv(col,17,INK,true));
            texts.addView(tv(n+" temples",13,MUTED,false));
            card.addView(texts,new LinearLayout.LayoutParams(0,-2,1f));
            card.addView(tv("›",26,MUTED,true));
            card.setOnClickListener(v->{ collection=col; selectedState="All"; tab=0; showTab(); });
            body.addView(card,lp(-1,-2,12,0));
        }
        addBottomNav(root);
        setContentView(root);
    }

    // ---------- detail ----------
    LinearLayout detailCard(LinearLayout root,String title,String bodyText){
        LinearLayout card=new LinearLayout(this); card.setOrientation(LinearLayout.VERTICAL);
        card.setBackground(bg(CARD,dp(18))); card.setElevation(dp(2));
        card.setPadding(dp(18),dp(14),dp(18),dp(14));
        card.addView(tv(title,12,SAFFRON,true));
        TextView b=tv(bodyText,16,INK,false); b.setPadding(0,dp(5),0,0); card.addView(b);
        root.addView(card,lp(-1,-2,12,0));
        return card;
    }
    void showDetail(final Temple t){
        detail=t;
        recents=UserData.addRecent(recents,t); savePrefs();
        LinearLayout root=shell();
        ScrollView scroll=new ScrollView(this);
        LinearLayout body=new LinearLayout(this); body.setOrientation(LinearLayout.VERTICAL);
        body.setPadding(dp(16),dp(16),dp(16),dp(24)); scroll.addView(body);
        root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1f));

        TextView back=tv("←  Back",16,SAFFRON,true); back.setPadding(0,0,0,dp(12));
        back.setOnClickListener(v->{ detail=null; showTab(); }); body.addView(back);

        LinearLayout header=new LinearLayout(this); header.setOrientation(LinearLayout.VERTICAL);
        header.setBackground(gradient(MAROON,Color.rgb(160,60,25),dp(24)));
        header.setPadding(dp(20),dp(20),dp(20),dp(20)); header.setElevation(dp(4));
        header.addView(tv("🛕",32,Color.WHITE,false));
        TextView name=tv(t.name,25,Color.WHITE,true); name.setPadding(0,dp(4),0,0); header.addView(name);
        header.addView(tv(t.city+" • "+t.state,15,CREAM_TXT,true));
        OpenNow.Status st=statusNow(t);
        TextView pill=tv(OpenNow.label(st),12,Color.WHITE,true);
        pill.setBackground(bg(st==OpenNow.Status.OPEN?Color.rgb(46,139,87)
            :st==OpenNow.Status.CLOSED?Color.rgb(178,60,50):Color.rgb(140,130,120),dp(12)));
        pill.setPadding(dp(10),dp(5),dp(10),dp(5));
        LinearLayout pillWrap=new LinearLayout(this); pillWrap.setPadding(0,dp(10),0,0);
        pillWrap.addView(pill); header.addView(pillWrap);
        body.addView(header);

        if(!t.tags.isEmpty()){
            LinearLayout card=new LinearLayout(this); card.setOrientation(LinearLayout.VERTICAL);
            card.setBackground(bg(CARD,dp(18))); card.setElevation(dp(2));
            card.setPadding(dp(18),dp(14),dp(18),dp(14));
            card.addView(tv("GROUPS / COLLECTIONS",12,SAFFRON,true));
            for(String tag: t.tags.split("  -  ")){
                TextView gp=tv("🏷️  "+tag,14,dark?CREAM_TXT:MAROON,true);
                gp.setBackground(bg(CHIP_BG,dp(14))); gp.setPadding(dp(12),dp(7),dp(12),dp(7));
                LinearLayout wrap=new LinearLayout(this); wrap.addView(gp);
                card.addView(wrap,lp(-1,-2,8,0));
            }
            body.addView(card,lp(-1,-2,12,0));
        }
        detailCard(body,"DEITY",t.deity);
        detailCard(body,"🕐  OPENING / DARSHAN HOURS (approx)",t.hours);
        detailCard(body,"🪔  MAIN POOJAS / AARTIS",t.poojas);
        detailCard(body,"ℹ️  GOOD TO KNOW",t.note);

        // action row: Maps / Share / Favourite
        LinearLayout actions=new LinearLayout(this); actions.setOrientation(LinearLayout.HORIZONTAL);
        if(!t.isCelestial()){
            TextView maps=actionBtn("📍 Maps",SAFFRON,Color.WHITE);
            maps.setOnClickListener(v->{
                try{ startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse(t.mapsUrl()))); }
                catch(Exception e){ Toast.makeText(this,"No maps app found",Toast.LENGTH_SHORT).show(); }
            });
            actions.addView(maps,new LinearLayout.LayoutParams(0,-2,1f));
        }
        TextView share=actionBtn("↗ Share",CARD,INK);
        share.setOnClickListener(v->{
            Intent i=new Intent(Intent.ACTION_SEND); i.setType("text/plain");
            i.putExtra(Intent.EXTRA_SUBJECT,t.name);
            i.putExtra(Intent.EXTRA_TEXT,UserData.shareText(t));
            startActivity(Intent.createChooser(i,"Share temple"));
        });
        LinearLayout.LayoutParams shareLp=new LinearLayout.LayoutParams(0,-2,1f);
        shareLp.leftMargin=dp(10); actions.addView(share,shareLp);
        final TextView favBtn=actionBtn(isFav(t)?"★ Saved":"☆ Save",CARD,isFav(t)?GOLD:INK);
        favBtn.setOnClickListener(v->{
            boolean now=UserData.toggleFavourite(favs,t); savePrefs();
            favBtn.setText(now?"★ Saved":"☆ Save"); favBtn.setTextColor(now?GOLD:INK);
        });
        LinearLayout.LayoutParams favLp=new LinearLayout.LayoutParams(0,-2,1f);
        favLp.leftMargin=dp(10); actions.addView(favBtn,favLp);
        body.addView(actions,lp(-1,-2,18,0));

        TextView warn=tv("⚠️ Timings are approximate and change on festivals — verify before visiting.",
            13,dark?CREAM_TXT:MAROON,true);
        warn.setBackground(bg(CHIP_BG,dp(14))); warn.setPadding(dp(14),dp(12),dp(14),dp(12));
        body.addView(warn,lp(-1,-2,18,0));
        addBottomNav(root);
        setContentView(root);
    }
    TextView actionBtn(String label,int bgColor,int txtColor){
        TextView b=tv(label,15,txtColor,true); b.setGravity(Gravity.CENTER);
        b.setBackground(bg(bgColor,dp(16))); b.setElevation(dp(2));
        b.setPadding(dp(8),dp(14),dp(8),dp(14));
        return b;
    }
}
