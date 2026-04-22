package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class s34 extends i41 implements RunnableFuture {
    public volatile r34 h;

    public s34(Callable callable) {
        this.h = new r34(this, callable);
    }

    @Override // defpackage.m1
    public final void d() {
        r34 r34Var;
        if (q() && (r34Var = this.h) != null) {
            r34Var.c();
        }
        this.h = null;
    }

    @Override // defpackage.m1
    public final String k() {
        r34 r34Var = this.h;
        if (r34Var == null) {
            return super.k();
        }
        return "task=[" + r34Var + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        r34 r34Var = this.h;
        if (r34Var != null) {
            r34Var.run();
        }
        this.h = null;
    }
}
