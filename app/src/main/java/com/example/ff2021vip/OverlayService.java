package com.example.ff2021vip;
import android.app.*;import android.os.*;import android.content.*;import android.graphics.Color;import android.graphics.PixelFormat;import android.graphics.Typeface;import android.graphics.drawable.GradientDrawable;import android.view.*;import android.widget.*;
public class OverlayService extends Service {
 WindowManager wm; View root; WindowManager.LayoutParams p; LinearLayout menu; boolean expanded=false;
 int dp(float x){return (int)(x*getResources().getDisplayMetrics().density+.5f);}
 GradientDrawable bg(int color,int stroke){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(dp(15));d.setStroke(dp(2),stroke);return d;}
 TextView text(String s,int size,int color){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);t.setPadding(dp(10),dp(9),dp(10),dp(9));return t;}
 @Override public void onCreate(){super.onCreate();String channel="ffvip_demo";NotificationManager nm=(NotificationManager)getSystemService(NOTIFICATION_SERVICE);if(Build.VERSION.SDK_INT>=26)nm.createNotificationChannel(new NotificationChannel(channel,"Floating panel",NotificationManager.IMPORTANCE_LOW));Notification n=new Notification.Builder(this,channel).setContentTitle("FF 2021 VIP demo").setContentText("Floating panel running").setSmallIcon(android.R.drawable.ic_menu_view).build();startForeground(1,n);
 wm=(WindowManager)getSystemService(WINDOW_SERVICE);LinearLayout wrap=new LinearLayout(this);wrap.setOrientation(1);root=wrap;
 TextView bubble=text("FF VIP  ☰",16,Color.WHITE);bubble.setTypeface(null,Typeface.BOLD);bubble.setBackground(bg(Color.rgb(170,20,35),Color.rgb(255,80,80)));wrap.addView(bubble);
 menu=new LinearLayout(this);menu.setOrientation(1);menu.setPadding(dp(8),dp(8),dp(8),dp(8));menu.setBackground(bg(Color.rgb(20,20,28),Color.RED));menu.setVisibility(View.GONE);wrap.addView(menu);
 TextView title=text("FF 2021 VIP  |  DEMO",17,Color.RED);title.setTypeface(null,Typeface.BOLD);menu.addView(title);
 ScrollView sc=new ScrollView(this);LinearLayout items=new LinearLayout(this);items.setOrientation(1);sc.addView(items);menu.addView(sc,new LinearLayout.LayoutParams(dp(255),dp(360)));
 section(items,"ESP MENU");toggle(items,"ESP Line");toggle(items,"ESP Box");toggle(items,"ESP Name");toggle(items,"ESP Health");toggle(items,"ESP Distance");section(items,"AIM MENU");toggle(items,"Aimbot UI");toggle(items,"Aim Lock UI");toggle(items,"Headshot UI");toggle(items,"No Recoil UI");section(items,"WALL MENU");toggle(items,"Wallhack UI");toggle(items,"Enemy Highlight UI");section(items,"EXTRA MENU");toggle(items,"Speed UI");toggle(items,"Night Mode UI");
 TextView note=text("Visual demo only • No game integration",11,Color.LTGRAY);menu.addView(note);Button close=new Button(this);close.setText("CLOSE PANEL");menu.addView(close);close.setOnClickListener(v->stopSelf());
 bubble.setOnClickListener(v->{expanded=!expanded;menu.setVisibility(expanded?View.VISIBLE:View.GONE);wm.updateViewLayout(root,p);});
 bubble.setOnTouchListener(new View.OnTouchListener(){int x0,y0;float tx,ty;boolean moved;public boolean onTouch(View v,android.view.MotionEvent e){switch(e.getAction()){case MotionEvent.ACTION_DOWN:x0=p.x;y0=p.y;tx=e.getRawX();ty=e.getRawY();moved=false;return true;case MotionEvent.ACTION_MOVE:if(Math.abs(e.getRawX()-tx)>dp(6)||Math.abs(e.getRawY()-ty)>dp(6))moved=true;p.x=x0+(int)(e.getRawX()-tx);p.y=y0+(int)(e.getRawY()-ty);wm.updateViewLayout(root,p);return true;case MotionEvent.ACTION_UP:if(!moved)v.performClick();return true;}return false;}});
 p=new WindowManager.LayoutParams(WindowManager.LayoutParams.WRAP_CONTENT,WindowManager.LayoutParams.WRAP_CONTENT,Build.VERSION.SDK_INT>=26?WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY:WindowManager.LayoutParams.TYPE_PHONE,WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,PixelFormat.TRANSLUCENT);p.gravity=Gravity.TOP|Gravity.START;p.x=dp(25);p.y=dp(130);wm.addView(root,p);
 }
 void section(LinearLayout l,String s){TextView t=text(s,15,Color.rgb(255,75,75));t.setTypeface(null,Typeface.BOLD);l.addView(t);}
 void toggle(LinearLayout l,String s){Switch sw=new Switch(this);sw.setText(s);sw.setTextColor(Color.WHITE);sw.setPadding(dp(10),dp(6),dp(10),dp(6));l.addView(sw);}
 @Override public void onDestroy(){if(root!=null&&wm!=null)wm.removeView(root);super.onDestroy();}
 @Override public IBinder onBind(Intent i){return null;}
}
