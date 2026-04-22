package ads_mobile_sdk;

import defpackage.fz4;
import defpackage.s91;
import defpackage.tr4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dv2 implements s91 {
    public final /* synthetic */ ev2 a;

    public dv2(ev2 ev2Var) {
        this.a = ev2Var;
    }

    @Override // defpackage.s91
    public final void onFailure(Throwable th) {
    }

    @Override // defpackage.s91
    public final void onSuccess(Object obj) {
        fz4 fz4Var = (fz4) obj;
        fe1 fe1Var = (fe1) this.a.c;
        synchronized (fe1Var.n) {
            tr4 tr4Var = fe1Var.q;
            String strB = fz4Var.b();
            tr4Var.b();
            o5 o5Var = (o5) tr4Var.b;
            o5Var.getClass();
            strB.getClass();
            o5Var.bitField0_ |= 256;
            o5Var.adshieldVersion_ = strB;
        }
    }
}
