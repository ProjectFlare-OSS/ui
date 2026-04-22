package ads_mobile_sdk;

import defpackage.sp3;
import defpackage.tu4;
import defpackage.ye0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cp0 extends defpackage.k0 implements defpackage.cf0 {
    public final tu4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cp0(tu4 tu4Var) {
        super(defpackage.tx.q);
        tu4Var.getClass();
        this.a = tu4Var;
    }

    @Override // defpackage.cf0
    public final void handleException(ye0 ye0Var, Throwable th) {
        ye0Var.getClass();
        th.getClass();
        sp3 sp3Var = fp0.a;
        fp0.c("Uncaught exception on context " + ye0Var + ": " + th, null);
        th.printStackTrace();
        try {
            ((w23) this.a).a(th);
        } catch (Throwable th2) {
            sp3 sp3Var2 = fp0.a;
            fp0.c("Failed to report untrapped exception: " + th2, null);
        }
    }
}
