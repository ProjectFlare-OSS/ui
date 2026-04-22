package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j1 extends ow {
    public static final Unsafe m;
    public static final long n;
    public static final long o;
    public static final long p;
    public static final long q;
    public static final long r;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e) {
                ki4.m("Could not initialize intrinsics", e.getCause());
                return;
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged(new i1());
        }
        try {
            o = unsafe.objectFieldOffset(m1.class.getDeclaredField("c"));
            n = unsafe.objectFieldOffset(m1.class.getDeclaredField("b"));
            p = unsafe.objectFieldOffset(m1.class.getDeclaredField("a"));
            q = unsafe.objectFieldOffset(k1.class.getDeclaredField("a"));
            r = unsafe.objectFieldOffset(k1.class.getDeclaredField("b"));
            m = unsafe;
        } catch (NoSuchFieldException e2) {
            zz0.m(e2);
        } catch (RuntimeException e3) {
            throw e3;
        }
    }

    @Override // defpackage.ow
    public final void C(k1 k1Var, k1 k1Var2) {
        m.putObject(k1Var, r, k1Var2);
    }

    @Override // defpackage.ow
    public final void D(k1 k1Var, Thread thread) {
        m.putObject(k1Var, q, thread);
    }

    @Override // defpackage.ow
    public final boolean f(m1 m1Var, v0 v0Var, v0 v0Var2) {
        return g1.a(m, m1Var, n, v0Var, v0Var2);
    }

    @Override // defpackage.ow
    public final boolean g(m1 m1Var, Object obj, Object obj2) {
        return h1.a(m, m1Var, p, obj, obj2);
    }

    @Override // defpackage.ow
    public final boolean h(m1 m1Var, k1 k1Var, k1 k1Var2) {
        return f1.a(m, m1Var, o, k1Var, k1Var2);
    }

    @Override // defpackage.ow
    public final v0 s(m1 m1Var) {
        v0 v0Var;
        v0 v0Var2 = v0.d;
        do {
            v0Var = m1Var.b;
            if (v0Var2 == v0Var) {
                break;
            }
        } while (!f(m1Var, v0Var, v0Var2));
        return v0Var;
    }

    @Override // defpackage.ow
    public final k1 t(m1 m1Var) {
        k1 k1Var;
        k1 k1Var2 = k1.c;
        do {
            k1Var = m1Var.c;
            if (k1Var2 == k1Var) {
                break;
            }
        } while (!h(m1Var, k1Var, k1Var2));
        return k1Var;
    }
}
