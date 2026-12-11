package hu.gpstracker;
import android.service.quicksettings.*;import android.content.*;import android.app.*;import android.os.*;
public class TrackTile extends TileService{
public void onStartListening(){super.onStartListening();Tile t=getQsTile();if(t!=null){t.setState(Recorder.active?Tile.STATE_ACTIVE:Tile.STATE_INACTIVE);t.updateTile();}}
public void onClick(){super.onClick();if(Recorder.active){startService(new Intent(this,Recorder.class).setAction("stop"));}else if(checkSelfPermission("android.permission.ACCESS_BACKGROUND_LOCATION")==0&&checkSelfPermission("android.permission.ACCESS_FINE_LOCATION")==0&&(Build.VERSION.SDK_INT<30||Environment.isExternalStorageManager())){try{startForegroundService(new Intent(this,Recorder.class).setAction("start"));}catch(Exception e){open();}}else open();}
void open(){Intent i=new Intent(this,Main.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);if(Build.VERSION.SDK_INT>=34)startActivityAndCollapse(PendingIntent.getActivity(this,7,i,PendingIntent.FLAG_IMMUTABLE));else startActivityAndCollapse(i);}
}