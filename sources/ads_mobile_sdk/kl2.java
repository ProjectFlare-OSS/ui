package ads_mobile_sdk;

import defpackage.on4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kl2 implements on4 {
    public final e2 a;
    public final h1 b;

    public kl2(e2 e2Var, h1 h1Var) {
        e2Var.getClass();
        h1Var.getClass();
        this.a = e2Var;
        this.b = h1Var;
    }

    @Override // defpackage.on4
    public final Object a(boolean z, defpackage.ee0 ee0Var) {
        y44 y44Var = y44.a;
        if (z) {
            g1 g1Var = this.b.n0;
            g1 g1Var2 = g1.THIRD_PARTY_SDK_CALLBACK;
            e2 e2Var = this.a;
            defpackage.lf0 lf0Var = defpackage.lf0.a;
            if (g1Var == g1Var2) {
                Object objJ = e2Var.j(ee0Var);
                return objJ == lf0Var ? objJ : y44Var;
            }
            Object objQ = e2Var.q(ee0Var);
            if (objQ == lf0Var) {
                return objQ;
            }
        }
        return y44Var;
    }
}
