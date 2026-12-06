package com.autosmart.drive;
import android.service.notification.NotificationListenerService;import android.media.session.*;import android.content.*;
public class MediaAccess extends NotificationListenerService {
 static volatile MediaAccess active;
 public void onListenerConnected(){active=this;}
 public void onListenerDisconnected(){active=null;}
 static boolean control(String kind){MediaAccess a=active;if(a==null)return false;try{for(MediaController c:a.getSystemService(MediaSessionManager.class).getActiveSessions(new ComponentName(a,MediaAccess.class))){if(!"com.spotify.music".equals(c.getPackageName()))continue;MediaController.TransportControls t=c.getTransportControls();switch(kind){case "Play Spotify":t.play();break;case "Pause Spotify":t.pause();break;case "Next track":t.skipToNext();break;case "Previous track":t.skipToPrevious();break;}return true;}}catch(Exception e){}return false;}
}