package defpackage;

import android.content.Context;
import androidx.work.ListenableWorker;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class eg4 implements Runnable {
    public static final String g = g02.g("WorkForegroundRunnable");
    public final bi3 a = new bi3();
    public final Context b;
    public final og4 c;
    public final ListenableWorker d;
    public final gg4 e;
    public final x24 f;

    public eg4(Context context, og4 og4Var, ListenableWorker listenableWorker, gg4 gg4Var, x24 x24Var) {
        this.b = context;
        this.c = og4Var;
        this.d = listenableWorker;
        this.e = gg4Var;
        this.f = x24Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.c.q || qx.b()) {
            this.a.j(null);
            return;
        }
        bi3 bi3Var = new bi3();
        x24 x24Var = this.f;
        ((jg4) x24Var.d).execute(new t91(11, this, bi3Var, false));
        bi3Var.a(new q85(13, this, bi3Var, false), (jg4) x24Var.d);
    }
}
