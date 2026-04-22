package defpackage;

import java.io.Closeable;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r40 implements Closeable {
    public static final q40 d;
    public final q40 a;
    public final ArrayDeque b = new ArrayDeque(4);
    public Throwable c;

    static {
        q40 b93Var;
        try {
            b93Var = new b93(13, Throwable.class.getMethod("addSuppressed", Throwable.class));
        } catch (Throwable unused) {
            b93Var = null;
        }
        if (b93Var == null) {
            b93Var = tx.n;
        }
        d = b93Var;
    }

    public r40(q40 q40Var) {
        q40Var.getClass();
        this.a = q40Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Throwable th = this.c;
        while (true) {
            ArrayDeque arrayDeque = this.b;
            if (arrayDeque.isEmpty()) {
                break;
            }
            Closeable closeable = (Closeable) arrayDeque.removeFirst();
            try {
                closeable.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                } else {
                    this.a.a(closeable, th, th2);
                }
            }
        }
        if (this.c != null || th == null) {
            return;
        }
        qz3.a(th);
        xw.i(th);
    }
}
