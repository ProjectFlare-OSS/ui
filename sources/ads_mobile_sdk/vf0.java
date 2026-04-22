package ads_mobile_sdk;

import defpackage.lw4;
import defpackage.oo4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vf0 implements lw4 {
    public final b71 a;

    public vf0(b71 b71Var) {
        b71Var.getClass();
        this.a = b71Var;
    }

    @Override // defpackage.oi4
    public final Object a(defpackage.fq1 fq1Var, String str, defpackage.ee0 ee0Var) throws Throwable {
        Object objA = this.a.a(fq1Var, "sendMessageToNativeJs", ee0Var);
        return objA == defpackage.lf0.a ? objA : y44.a;
    }

    @Override // defpackage.oi4
    public final Object a(String str, String str2, defpackage.ee0 ee0Var) {
        return this.a.a(str, str2, ee0Var);
    }

    @Override // defpackage.lw4
    public final oo4 a() {
        return this.a.a.c();
    }

    @Override // defpackage.lw4
    public final Object a(defpackage.ee0 ee0Var) throws Throwable {
        Object objC = this.a.c(ee0Var);
        return objC == defpackage.lf0.a ? objC : y44.a;
    }
}
