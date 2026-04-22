package ads_mobile_sdk;

import defpackage.lt4;
import defpackage.mk5;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y32 implements lt4 {
    public final h1 a;
    public final d42 b;
    public final cm0 c;

    public y32(h1 h1Var, d42 d42Var, cm0 cm0Var) {
        h1Var.getClass();
        d42Var.getClass();
        cm0Var.getClass();
        this.a = h1Var;
        this.b = d42Var;
        this.c = cm0Var;
    }

    @Override // defpackage.lt4
    public final Object i(defpackage.ee0 ee0Var) {
        f42 f42Var;
        cm0 cm0Var = this.c;
        cm0Var.getClass();
        boolean zBooleanValue = ((Boolean) cm0Var.a("gads:play_prewarm:enabled", Boolean.TRUE, vl.b)).booleanValue();
        y44 y44Var = y44.a;
        if (zBooleanValue && (f42Var = this.a.s0) != null && f42Var.a && f42Var.b.length() > 0) {
            d42 d42Var = this.b;
            String str = f42Var.b;
            defpackage.kf0 kf0Var = d42Var.a;
            c42 c42Var = new c42(d42Var, str, null);
            kf0Var.getClass();
            mk5.T(kf0Var, defpackage.zv0.a, new q33(c42Var, null), 2);
        }
        return y44Var;
    }
}
