package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qs2 implements un0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(qs2 qs2Var, rs2 rs2Var) {
        qs2Var.getClass();
        if (rs2Var instanceof la2) {
            ((la2) rs2Var).b();
        }
    }

    public static void f(qs2 qs2Var, rs2 rs2Var, int i, int i2) {
        qs2Var.getClass();
        a(qs2Var, rs2Var);
        rs2Var.R(z34.K((((long) i2) & 4294967295L) | (((long) i) << 32), rs2Var.f), 0.0f, null);
    }

    public static void g(qs2 qs2Var, rs2 rs2Var, long j) {
        qs2Var.getClass();
        a(qs2Var, rs2Var);
        rs2Var.R(z34.K(j, rs2Var.f), 0.0f, null);
    }

    public static void k(qs2 qs2Var, rs2 rs2Var, int i, int i2) {
        long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (qs2Var.c() == ut1.a || qs2Var.e() == 0) {
            a(qs2Var, rs2Var);
            rs2Var.R(z34.K(j, rs2Var.f), 0.0f, null);
        } else {
            int iE = (qs2Var.e() - rs2Var.b) - ((int) (j >> 32));
            a(qs2Var, rs2Var);
            rs2Var.R(z34.K((((long) iE) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), rs2Var.f), 0.0f, null);
        }
    }

    public static void l(qs2 qs2Var, rs2 rs2Var, int i, int i2) {
        int i3 = ss2.b;
        yc ycVar = yc.F;
        long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (qs2Var.c() == ut1.a || qs2Var.e() == 0) {
            a(qs2Var, rs2Var);
            rs2Var.R(z34.K(j, rs2Var.f), 0.0f, ycVar);
        } else {
            int iE = (qs2Var.e() - rs2Var.b) - ((int) (j >> 32));
            a(qs2Var, rs2Var);
            rs2Var.R(z34.K((((long) iE) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), rs2Var.f), 0.0f, ycVar);
        }
    }

    public float b(xf1 xf1Var) {
        return Float.NaN;
    }

    public abstract ut1 c();

    public abstract int e();
}
