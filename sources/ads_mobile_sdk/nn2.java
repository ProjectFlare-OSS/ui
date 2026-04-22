package ads_mobile_sdk;

import defpackage.cn4;
import defpackage.hs4;
import defpackage.mk5;
import defpackage.oq4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nn2 extends hs4 {
    public final defpackage.kf0 c;
    public final cm0 d;
    public final oq4 e;

    public nn2(defpackage.kf0 kf0Var, cm0 cm0Var, oq4 oq4Var) {
        kf0Var.getClass();
        cm0Var.getClass();
        oq4Var.getClass();
        this.c = kf0Var;
        this.d = cm0Var;
        this.e = oq4Var;
    }

    @Override // ads_mobile_sdk.lz0
    public final Object e(defpackage.ee0 ee0Var) {
        cn4 cn4Var = this.d.s;
        cn4Var.getClass();
        if (((Boolean) cn4Var.a("gads:initialize_sdk_core_post_init:enabled", Boolean.FALSE, vl.b)).booleanValue()) {
            defpackage.kf0 kf0Var = this.c;
            mn2 mn2Var = new mn2(this, null);
            kf0Var.getClass();
            mk5.T(kf0Var, defpackage.zv0.a, new q33(mn2Var, null), 2);
        }
        return new op0(y44.a);
    }
}
