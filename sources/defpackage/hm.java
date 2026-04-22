package defpackage;

import android.os.Message;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.concurrent.ArrayBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hm extends Thread {
    public static final hm c;
    public ArrayBlockingQueue a;
    public ku2 b;

    static {
        hm hmVar = new hm();
        hmVar.a = new ArrayBlockingQueue(10);
        hmVar.b = new ku2(10);
        c = hmVar;
        hmVar.setName("AsyncLayoutInflator");
        hmVar.start();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        while (true) {
            try {
                gm gmVar = (gm) this.a.take();
                try {
                    gmVar.d = gmVar.a.inflate(gmVar.c, (ViewGroup) null, false);
                } catch (RuntimeException e) {
                    Log.w("AsyncLayoutInflater", "Failed to inflate resource in the background! Retrying on the UI thread", e);
                }
                View view = gmVar.d;
                Message.obtain(gmVar.b, 0, gmVar).sendToTarget();
            } catch (InterruptedException e2) {
                Log.w("AsyncLayoutInflater", e2);
            }
        }
    }
}
