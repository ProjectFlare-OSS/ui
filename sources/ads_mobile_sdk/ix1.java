package ads_mobile_sdk;

import defpackage.qm4;
import java.util.ArrayDeque;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ix1 implements qm4 {
    public final ArrayDeque b = new ArrayDeque();
    public hx1 c = null;
    public final ThreadPoolExecutor a = new ThreadPoolExecutor(1, 1, 1, TimeUnit.SECONDS, new LinkedBlockingQueue());

    public final void a() {
        hx1 hx1Var = (hx1) this.b.poll();
        this.c = hx1Var;
        if (hx1Var != null) {
            hx1Var.a(this.a);
        }
    }

    public final void a(hx1 hx1Var) {
        hx1Var.a = this;
        this.b.add(hx1Var);
        if (this.c == null) {
            a();
        }
    }
}
