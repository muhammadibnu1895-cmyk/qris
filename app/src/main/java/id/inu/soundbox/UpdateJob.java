package id.inu.soundbox;
import android.app.job.*;
public class UpdateJob extends JobService {
 public boolean onStartJob(JobParameters p){new Thread(()->{try{Updates.notifyUpdate(this,Updates.latest());}catch(Exception ignored){}finally{jobFinished(p,false);}}).start();return true;}
 public boolean onStopJob(JobParameters p){return true;}
}
