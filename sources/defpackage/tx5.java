package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tx5 implements q95 {
    public final WeakReference a;
    public final fx5 b = new fx5(this);

    public tx5(jt5 jt5Var) {
        this.a = new WeakReference(jt5Var);
    }

    @Override // defpackage.q95
    public final void b(Runnable runnable, Executor executor) {
        this.b.b(runnable, executor);
    }

    public final void c(Throwable th) {
        ud5 ud5Var = new ud5(th);
        ll0 ll0Var = wr5.f;
        fx5 fx5Var = this.b;
        if (ll0Var.V(fx5Var, null, ud5Var)) {
            wr5.d(fx5Var);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        jt5 jt5Var = (jt5) this.a.get();
        boolean zCancel = this.b.cancel(z);
        if (!zCancel || jt5Var == null) {
            return zCancel;
        }
        jt5Var.a = null;
        jt5Var.b = null;
        jt5Var.c.i(null);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.b.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.b.a instanceof xa5;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.b.isDone();
    }

    public final String toString() {
        return this.b.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.b.get(j, timeUnit);
    }
}
