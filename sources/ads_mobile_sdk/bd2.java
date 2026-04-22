package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.nv4;
import defpackage.qi4;
import defpackage.qt4;
import defpackage.rj3;
import defpackage.ud2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bd2 extends db2 {
    public final ud2 o;
    public final nv4 p;
    public final int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd2(defpackage.kf0 kf0Var, defpackage.kf0 kf0Var2, ud2 ud2Var, e33 e33Var, cm0 cm0Var, kk2 kk2Var, String str, rh2 rh2Var, String str2, boolean z, d01 d01Var, cw4 cw4Var, int i, rj3 rj3Var) {
        super(kf0Var, kf0Var2, e33Var, cm0Var, kk2Var, str, rh2Var, ud2Var, z, str2, d01Var, rj3Var);
        kf0Var.getClass();
        kf0Var2.getClass();
        ud2Var.getClass();
        e33Var.getClass();
        cm0Var.getClass();
        kk2Var.getClass();
        str.getClass();
        rh2Var.getClass();
        str2.getClass();
        d01Var.getClass();
        cw4Var.getClass();
        rj3Var.getClass();
        this.o = ud2Var;
        this.p = cw4Var;
        this.q = i;
    }

    @Override // ads_mobile_sdk.db2
    public final Object a(pa2 pa2Var) {
        Object obj = this.p.get();
        obj.getClass();
        a90 a90Var = (a90) a((qt4) obj, this.o);
        ud2 ud2Var = this.o;
        ud2Var.getClass();
        a90Var.l = ud2Var;
        a90Var.k = Integer.valueOf(this.q);
        a90Var.m = Boolean.FALSE;
        a90Var.n = new qi4();
        return ((g51) a90Var.a().B0.get()).a(pa2Var);
    }
}
