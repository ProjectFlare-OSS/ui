package ads_mobile_sdk;

import defpackage.js4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fb3 implements js4 {
    public final ac3 a;
    public final cm0 b;

    public fb3(ac3 ac3Var, cm0 cm0Var) {
        ac3Var.getClass();
        cm0Var.getClass();
        this.a = ac3Var;
        this.b = cm0Var;
    }

    @Override // defpackage.js4
    public final Object b(defpackage.ee0 ee0Var) {
        cm0 cm0Var = this.b;
        cm0Var.getClass();
        if (((Boolean) cm0Var.a("gads:webview_optimize_profile:enabled", Boolean.FALSE, vl.b)).booleanValue()) {
            this.a.c();
        }
        return y44.a;
    }
}
