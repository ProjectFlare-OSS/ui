package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import defpackage.ig;
import defpackage.j10;
import defpackage.lk3;
import defpackage.mk5;
import defpackage.uj3;
import defpackage.vl5;
import defpackage.ye0;
import defpackage.z51;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nd2 implements hw4 {
    public final cw4 a;
    public final cw4 b;

    public nd2(ad0 ad0Var, cw4 cw4Var) {
        this.a = ad0Var;
        this.b = cw4Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        defpackage.kf0 kf0Var = (defpackage.kf0) this.a.get();
        j10 j10Var = (j10) this.b.get();
        kf0Var.getClass();
        j10Var.getClass();
        ig igVarR = defpackage.qg0.r(new defpackage.k10(j10Var), 0);
        uj3 uj3VarC = vl5.c(igVarR.a, (defpackage.gx) igVarR.c);
        ye0 ye0Var = (ye0) igVarR.d;
        defpackage.i31 i31Var = (defpackage.i31) igVarR.b;
        defpackage.n9 n9Var = vl5.c;
        z51 z51Var = lk3.a;
        defpackage.u11 u11Var = lk3.b;
        mk5.S(kf0Var, ye0Var, u11Var != z51Var ? defpackage.nf0.d : defpackage.nf0.a, new defpackage.f41(u11Var, i31Var, uj3VarC, n9Var, (defpackage.ee0) null));
        return new defpackage.i13(uj3VarC);
    }
}
