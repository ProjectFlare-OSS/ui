package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vv1 implements yv1, kf0 {
    public final tv1 a;
    public final ye0 b;

    public vv1(tv1 tv1Var, ye0 ye0Var) {
        ye0Var.getClass();
        this.a = tv1Var;
        this.b = ye0Var;
        if (((dw1) tv1Var).d == sv1.a) {
            vl5.k(ye0Var, null);
        }
    }

    @Override // defpackage.yv1
    public final void d(bw1 bw1Var, rv1 rv1Var) {
        tv1 tv1Var = this.a;
        if (((dw1) tv1Var).d.compareTo(sv1.a) <= 0) {
            tv1Var.b(this);
            vl5.k(this.b, null);
        }
    }

    @Override // defpackage.kf0
    public final ye0 j() {
        return this.b;
    }
}
