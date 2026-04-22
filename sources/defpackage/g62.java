package defpackage;

import android.media.MediaRouter2;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Messenger;
import android.util.SparseArray;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g62 extends o62 {
    public final String f;
    public final MediaRouter2.RoutingController g;
    public final Messenger h;
    public final Messenger i;
    public final Handler k;
    public l62 o;
    public final SparseArray j = new SparseArray();
    public final AtomicInteger l = new AtomicInteger(1);
    public final f62 m = new f62(0, this);
    public int n = -1;

    public g62(MediaRouter2.RoutingController routingController, String str) {
        this.g = routingController;
        this.f = str;
        int i = k62.s;
        Bundle controlHints = routingController.getControlHints();
        Messenger messenger = controlHints == null ? null : (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
        this.h = messenger;
        this.i = messenger != null ? new Messenger(new ju(this)) : null;
        this.k = new Handler(Looper.getMainLooper());
    }

    @Override // defpackage.p62
    public final void d() {
        this.g.release();
    }

    @Override // defpackage.p62
    public final void f(int i) {
        MediaRouter2.RoutingController routingController = this.g;
        if (routingController == null) {
            return;
        }
        routingController.setVolume(i);
        this.n = i;
        Handler handler = this.k;
        f62 f62Var = this.m;
        handler.removeCallbacks(f62Var);
        handler.postDelayed(f62Var, 1000L);
    }

    @Override // defpackage.p62
    public final void i(int i) {
        MediaRouter2.RoutingController routingController = this.g;
        if (routingController == null) {
            return;
        }
        int volume = this.n;
        if (volume < 0) {
            volume = routingController.getVolume();
        }
        int iMax = Math.max(0, Math.min(volume + i, this.g.getVolumeMax()));
        this.n = iMax;
        this.g.setVolume(iMax);
        Handler handler = this.k;
        f62 f62Var = this.m;
        handler.removeCallbacks(f62Var);
        handler.postDelayed(f62Var, 1000L);
    }
}
