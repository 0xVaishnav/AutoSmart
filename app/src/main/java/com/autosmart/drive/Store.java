package com.autosmart.drive;
import android.content.*;import org.json.*;import java.util.*;
final class Store {
 static SharedPreferences p(Context c){return c.getSharedPreferences("autosmart",0);}
 static JSONArray rules(Context c){try{return new JSONArray(p(c).getString("rules","[]"));}catch(Exception e){return new JSONArray();}}
 static void save(Context c,JSONArray a){p(c).edit().putString("rules",a.toString()).apply();}
 static JSONObject action(String k,String v){JSONObject o=new JSONObject();try{o.put("kind",k);o.put("value",v);}catch(Exception e){}return o;}
 static JSONObject template(String type){JSONObject o=new JSONObject();JSONArray a=new JSONArray();String trigger="Bluetooth connected";try{
 if(type.equals("Exit car")){trigger="Bluetooth disconnected";a.put(action("Pause Spotify",""));a.put(action("Notify","Drive complete."));}
 else if(type.equals("Commute")){a.put(action("Speak","Good morning. Have a safe journey."));a.put(action("Navigate",""));a.put(action("Media volume","40"));a.put(action("Play Spotify",""));}
 else if(type.equals("Blank")){trigger="Manual";}
 else {a.put(action("Media volume","45"));a.put(action("Speak","Welcome back. Drive safely!"));a.put(action("Delay","2"));a.put(action("Open Spotify",""));a.put(action("Delay","3"));a.put(action("Play Spotify",""));}
 o.put("id",UUID.randomUUID().toString());o.put("name",type.equals("Blank")?"New routine":type);o.put("trigger",trigger);o.put("match","");o.put("enabled",false);o.put("actions",a);
 }catch(Exception e){}return o;}
 static void log(Context c,String s){String a=new java.text.SimpleDateFormat("dd MMM HH:mm:ss",Locale.US).format(new Date())+"  "+s+"\n"+p(c).getString("log","");p(c).edit().putString("log",a.substring(0,Math.min(a.length(),20000))).apply();}
}