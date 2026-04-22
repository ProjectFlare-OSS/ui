package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class am0 extends xx0 implements Executor {
    public static final am0 c = new am0();
    public static final bf0 d;

    static {
        f54 f54Var = f54.c;
        int i = nw3.a;
        if (64 >= i) {
            i = 64;
        }
        d = f54Var.X(t83.N(i, "kotlinx.coroutines.io.parallelism", 12), null);
    }

    @Override // defpackage.bf0
    public final void U(ye0 ye0Var, Runnable runnable) {
        d.U(ye0Var, runnable);
    }

    @Override // defpackage.bf0
    public final void V(ye0 ye0Var, Runnable runnable) {
        d.V(ye0Var, runnable);
    }

    @Override // defpackage.bf0
    public final bf0 X(int i, String str) {
        return f54.c.X(i, str);
    }

    @Override // defpackage.xx0
    public final Executor Y() {
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        U(zv0.a, runnable);
    }

    @Override // defpackage.bf0
    public final String toString() {
        return "Dispatchers.IO";
    }
}
