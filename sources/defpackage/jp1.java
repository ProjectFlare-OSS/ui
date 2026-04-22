package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jp1 extends hp1 {
    public final lp1 e;
    public final kp1 f;
    public final q20 g;
    public final Object h;

    public jp1(lp1 lp1Var, kp1 kp1Var, q20 q20Var, Object obj) {
        this.e = lp1Var;
        this.f = kp1Var;
        this.g = q20Var;
        this.h = obj;
    }

    @Override // defpackage.hp1
    public final boolean k() {
        return false;
    }

    @Override // defpackage.hp1
    public final void l(Throwable th) {
        q20 q20Var = this.g;
        q20 q20VarQ = lp1.Q(q20Var);
        lp1 lp1Var = this.e;
        kp1 kp1Var = this.f;
        Object obj = this.h;
        if (q20VarQ == null || !lp1Var.Z(kp1Var, q20VarQ, obj)) {
            kp1Var.a.e(new nx1(2), 2);
            q20 q20VarQ2 = lp1.Q(q20Var);
            if (q20VarQ2 == null || !lp1Var.Z(kp1Var, q20VarQ2, obj)) {
                lp1Var.o(lp1Var.A(kp1Var, obj));
            }
        }
    }
}
