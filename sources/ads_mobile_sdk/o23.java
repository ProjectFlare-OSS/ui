package ads_mobile_sdk;

import android.os.SystemClock;
import defpackage.mr4;
import defpackage.xw;
import defpackage.yk4;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class o23 {
    public final zg0 a;
    public final yk4 b;
    public final mr4 c;
    public final AtomicBoolean d = new AtomicBoolean(false);
    public long e = -1;
    public long f = -1;
    public Throwable g = null;

    public o23(zg0 zg0Var, mr4 mr4Var, yk4 yk4Var) {
        this.a = zg0Var;
        this.b = yk4Var;
        this.c = mr4Var;
    }

    public final void a() {
        if (this.d.getAndSet(true)) {
            xw.p("Finished trace.");
            return;
        }
        this.c.getClass();
        this.f = SystemClock.uptimeMillis();
        ((fe1) this.b).a(this.a.a, this.d.get() ? this.f - this.e : -1L, this.g, null);
    }

    public final void b() {
        if (this.d.get()) {
            xw.p("Finished trace.");
        } else {
            this.c.getClass();
            this.e = SystemClock.uptimeMillis();
        }
    }

    public final void a(Throwable th) {
        if (!this.d.get()) {
            this.g = th;
        } else {
            xw.p("Finished trace.");
        }
    }
}
