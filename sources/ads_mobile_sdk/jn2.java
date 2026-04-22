package ads_mobile_sdk;

import defpackage.cn4;
import defpackage.mk5;
import defpackage.oq4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jn2 extends lz0 {
    public final defpackage.kf0 c;
    public final cm0 d;
    public final oq4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jn2(defpackage.kf0 kf0Var, cm0 cm0Var, oq4 oq4Var) {
        super((iq0) null, 1);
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
        if (((Boolean) cn4Var.a("gads:initialize_sdk_core_as_init_task:enabled", Boolean.TRUE, vl.b)).booleanValue()) {
            defpackage.kf0 kf0Var = this.c;
            in2 in2Var = new in2(this, null);
            kf0Var.getClass();
            mk5.T(kf0Var, defpackage.zv0.a, new q33(in2Var, null), 2);
        }
        return new op0(y44.a);
    }
}
