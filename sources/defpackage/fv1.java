package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fv1 extends jw {
    public final ky2 o;

    public fv1(ky2 ky2Var) {
        ky2Var.d.ordinal();
        this.o = ky2Var;
    }

    public static void H(ky2 ky2Var) {
        ky2Var.d.ordinal();
    }

    public final my G() {
        ky2 ky2Var = this.o;
        ol2 ol2Var = ky2Var.e;
        Integer num = ky2Var.f;
        if (ol2Var.equals(ol2.RAW)) {
            return my.a(new byte[0]);
        }
        if (ol2Var.equals(ol2.TINK)) {
            return pl2.b(num.intValue());
        }
        if (ol2Var.equals(ol2.LEGACY) || ol2Var.equals(ol2.CRUNCHY)) {
            return pl2.a(num.intValue());
        }
        ki4.s("Unknown output prefix type");
        return null;
    }

    @Override // defpackage.jw
    public final Integer p() {
        return this.o.f;
    }

    @Override // defpackage.jw
    public final sp2 s() {
        ky2 ky2Var = this.o;
        return new ev1(ky2Var.a, ky2Var.e);
    }
}
