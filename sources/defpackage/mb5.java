package defpackage;

import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mb5 implements Runnable {
    public final long a;
    public final long b;
    public final boolean c;
    public final /* synthetic */ gc5 d;

    public mb5(gc5 gc5Var, boolean z) {
        Objects.requireNonNull(gc5Var);
        this.d = gc5Var;
        this.a = System.currentTimeMillis();
        this.b = SystemClock.elapsedRealtime();
        this.c = z;
    }

    public abstract void a();

    public void b() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        gc5 gc5Var = this.d;
        if (gc5Var.e) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e) {
            gc5Var.d(e, false, this.c);
            b();
        }
    }
}
