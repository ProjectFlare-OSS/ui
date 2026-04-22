package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nm0 extends xx0 {
    public static final nm0 d;
    public jf0 c;

    static {
        int i = mx3.c;
        int i2 = mx3.d;
        long j = mx3.e;
        String str = mx3.a;
        nm0 nm0Var = new nm0();
        nm0Var.c = new jf0(i, i2, j, str);
        d = nm0Var;
    }

    @Override // defpackage.bf0
    public final void U(ye0 ye0Var, Runnable runnable) {
        jf0.d(this.c, runnable, 6);
    }

    @Override // defpackage.bf0
    public final void V(ye0 ye0Var, Runnable runnable) {
        jf0.d(this.c, runnable, 2);
    }

    @Override // defpackage.bf0
    public final bf0 X(int i, String str) {
        z34.j(i);
        return i >= mx3.c ? str != null ? new gd2(this, str) : this : super.X(i, str);
    }

    @Override // defpackage.xx0
    public final Executor Y() {
        return this.c;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // defpackage.bf0
    public final String toString() {
        return "Dispatchers.Default";
    }
}
