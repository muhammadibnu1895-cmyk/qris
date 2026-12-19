package id.inu.soundbox;
import android.content.*;import org.json.*;import java.text.*;import java.util.*;
class Store {
 static android.content.SharedPreferences p(Context c){return c.getSharedPreferences("inu",0);}
 static JSONArray rows(Context c){try{return new JSONArray(p(c).getString("rows","[]"));}catch(Exception e){return new JSONArray();}}
 static synchronized void count(Context c,String key){p(c).edit().putLong("count_"+key,p(c).getLong("count_"+key,0)+1).apply();} static synchronized boolean add(Context c,String key,long amount){return addAt(c,key,amount,System.currentTimeMillis());} static synchronized boolean addAt(Context c,String key,long amount,long time){JSONArray a=rows(c);for(int i=0;i<a.length();i++)if(key.equals(a.optJSONObject(i).optString("key")))return false;try{JSONObject o=new JSONObject();o.put("key",key);o.put("amount",amount);o.put("time",time);a.put(o);return p(c).edit().putString("rows",a.toString()).commit();}catch(Exception e){return false;}}
 static synchronized void log(Context c,String msg){String old=p(c).getString("diagnostic","");String next=new SimpleDateFormat("HH:mm:ss",Locale.US).format(new Date())+" • "+msg+"\n"+old;p(c).edit().putString("diagnostic",next.substring(0,Math.min(6000,next.length()))).apply();}
 static String money(long n){return "Rp "+NumberFormat.getIntegerInstance(new Locale("id","ID")).format(n);}
 static String day(long t){return new SimpleDateFormat("yyyy-MM-dd",Locale.US).format(new Date(t));}
}
