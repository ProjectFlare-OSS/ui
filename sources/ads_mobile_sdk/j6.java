package ads_mobile_sdk;

import defpackage.zi4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j6 implements zi4 {
    public final g6 a;

    public j6(g6 g6Var) {
        g6Var.getClass();
        this.a = g6Var;
    }

    @Override // defpackage.zi4
    public final oq0 a() {
        return oq0.AD_SPAM;
    }

    @Override // defpackage.zi4
    public final Object c(defpackage.ee0 ee0Var) {
        g6 g6Var = this.a;
        c5 c5VarB = g6Var.b();
        String strA = c5VarB.a.a(g6Var.c());
        strA.getClass();
        return new op0(new i6(strA));
    }
}
