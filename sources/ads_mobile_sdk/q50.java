package ads_mobile_sdk;

import defpackage.e73;
import defpackage.js4;
import defpackage.kz4;
import defpackage.mk5;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q50 extends lz0 implements js4, kz4 {
    public final o50 c;
    public final defpackage.kf0 d;
    public final cm0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q50(o50 o50Var, defpackage.kf0 kf0Var, cm0 cm0Var) {
        super((iq0) null, 1);
        o50Var.getClass();
        kf0Var.getClass();
        cm0Var.getClass();
        this.c = o50Var;
        this.d = kf0Var;
        this.e = cm0Var;
    }

    @Override // defpackage.kz4
    public final Object a(co2 co2Var, h1 h1Var, e73 e73Var, defpackage.ee0 ee0Var) {
        cm0 cm0Var = this.e;
        cm0Var.getClass();
        if (((Boolean) cm0Var.a("gads:cct_v2_prewarm_on_ad_loaded:enabled", Boolean.FALSE, vl.b)).booleanValue()) {
            b();
        }
        return y44.a;
    }

    public final void b() {
        defpackage.kf0 kf0Var = this.d;
        p50 p50Var = new p50(this, null);
        kf0Var.getClass();
        mk5.T(kf0Var, defpackage.zv0.a, new q33(p50Var, null), 2);
    }

    @Override // ads_mobile_sdk.lz0
    public final Object e(defpackage.ee0 ee0Var) {
        cm0 cm0Var = this.e;
        cm0Var.getClass();
        if (((Boolean) cm0Var.a("gads:cct_v2_prewarm_at_init:enabled", Boolean.FALSE, vl.b)).booleanValue()) {
            b();
        }
        return new op0(y44.a);
    }

    @Override // defpackage.js4
    public final y44 f() {
        cm0 cm0Var = this.e;
        cm0Var.getClass();
        if (((Boolean) cm0Var.a("gads:cct_v2_prewarm_on_signal_generated:enabled", Boolean.FALSE, vl.b)).booleanValue()) {
            b();
        }
        return y44.a;
    }
}
