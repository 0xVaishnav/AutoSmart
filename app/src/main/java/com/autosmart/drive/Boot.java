package com.autosmart.drive;
import android.content.*;
public class Boot extends BroadcastReceiver {public void onReceive(Context c,Intent i){if(Intent.ACTION_BOOT_COMPLETED.equals(i.getAction())&&Store.p(c).getBoolean("running",false))try{c.startForegroundService(new Intent(c,Engine.class));}catch(Exception e){Store.log(c,"Restart failed: "+e.getMessage());}}}