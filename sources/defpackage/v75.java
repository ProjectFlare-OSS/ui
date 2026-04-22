package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v75 extends jg0 {
    public static final Unsafe f;
    public static final long g;
    public static final long h;
    public static final long i;
    public static final long j;
    public static final long k;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new f85());
            }
            try {
                h = unsafe.objectFieldOffset(x75.class.getDeclaredField("c"));
                g = unsafe.objectFieldOffset(x75.class.getDeclaredField("b"));
                i = unsafe.objectFieldOffset(x75.class.getDeclaredField("a"));
                j = unsafe.objectFieldOffset(w75.class.getDeclaredField("a"));
                k = unsafe.objectFieldOffset(w75.class.getDeclaredField("b"));
                f = unsafe;
            } catch (NoSuchFieldException e) {
                zz0.m(e);
            }
        } catch (PrivilegedActionException e2) {
            ki4.m("Could not initialize intrinsics", e2.getCause());
        }
    }

    @Override // defpackage.jg0
    public final r75 F(v95 v95Var) {
        r75 r75Var;
        r75 r75Var2 = r75.d;
        do {
            r75Var = v95Var.b;
            if (r75Var2 == r75Var) {
                break;
            }
        } while (!J(v95Var, r75Var, r75Var2));
        return r75Var;
    }

    @Override // defpackage.jg0
    public final w75 G(v95 v95Var) {
        w75 w75Var;
        w75 w75Var2 = w75.c;
        do {
            w75Var = v95Var.c;
            if (w75Var2 == w75Var) {
                break;
            }
        } while (!L(v95Var, w75Var, w75Var2));
        return w75Var;
    }

    @Override // defpackage.jg0
    public final void H(w75 w75Var, w75 w75Var2) {
        f.putObject(w75Var, k, w75Var2);
    }

    @Override // defpackage.jg0
    public final void I(w75 w75Var, Thread thread) {
        f.putObject(w75Var, j, thread);
    }

    @Override // defpackage.jg0
    public final boolean J(v95 v95Var, r75 r75Var, r75 r75Var2) {
        return d85.a(f, v95Var, g, r75Var, r75Var2);
    }

    @Override // defpackage.jg0
    public final boolean K(x75 x75Var, Object obj, Object obj2) {
        return d85.a(f, x75Var, i, obj, obj2);
    }

    @Override // defpackage.jg0
    public final boolean L(x75 x75Var, w75 w75Var, w75 w75Var2) {
        return d85.a(f, x75Var, h, w75Var, w75Var2);
    }
}
