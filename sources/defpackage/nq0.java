package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nq0 implements er1 {
    public static final nq0 a = new nq0();
    public static final cx2 b = new cx2("kotlin.Double", xw2.h);

    @Override // defpackage.er1
    public final Object a(v6 v6Var) {
        v6Var.getClass();
        s20 s20Var = (s20) v6Var.d;
        String strJ = s20Var.j();
        try {
            double d = Double.parseDouble(strJ);
            ((np1) v6Var.b).a.getClass();
            if (!Double.isInfinite(d) && !Double.isNaN(d)) {
                return Double.valueOf(d);
            }
            a74.E(s20Var, Double.valueOf(d));
            throw null;
        } catch (IllegalArgumentException unused) {
            s20.m(s20Var, s82.o('\'', "Failed to parse type 'double' for input '", strJ), 0, 6);
            throw null;
        }
    }

    @Override // defpackage.er1
    public final void b(m00 m00Var, Object obj) {
        double dDoubleValue = ((Number) obj).doubleValue();
        gv gvVar = (gv) m00Var.b;
        if (m00Var.a) {
            m00Var.l(String.valueOf(dDoubleValue));
        } else {
            ((y75) gvVar.c).p(String.valueOf(dDoubleValue));
        }
        ((j20) m00Var.f).getClass();
        if (Double.isInfinite(dDoubleValue) || Double.isNaN(dDoubleValue)) {
            throw a74.a(Double.valueOf(dDoubleValue), ((y75) gvVar.c).toString());
        }
    }

    @Override // defpackage.er1
    public final ng3 d() {
        return b;
    }
}
