package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jm implements Runnable {
    public static Handler f;
    public final /* synthetic */ g15 e;
    public volatile int b = 1;
    public final AtomicBoolean c = new AtomicBoolean();
    public final AtomicBoolean d = new AtomicBoolean();
    public final b22 a = new b22(this, new t92(0, this));

    public jm(g15 g15Var) {
        this.e = g15Var;
    }

    public final void a(Object obj) {
        Handler handler;
        synchronized (jm.class) {
            try {
                if (f == null) {
                    f = new Handler(Looper.getMainLooper());
                }
                handler = f;
            } catch (Throwable th) {
                throw th;
            }
        }
        handler.post(new q85(9, this, obj, false));
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.b();
    }
}
