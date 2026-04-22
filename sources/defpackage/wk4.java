package defpackage;

import ads_mobile_sdk.ec;
import ads_mobile_sdk.eo;
import ads_mobile_sdk.j;
import ads_mobile_sdk.po0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wk4 extends po0 {
    public final void e(eo eoVar) {
        b();
        ec ecVar = (ec) this.b;
        ecVar.getClass();
        eoVar.getClass();
        sr4 sr4Var = ecVar.encryptedBlobs_;
        if (!((j) sr4Var).a) {
            ecVar.encryptedBlobs_ = ei4.c(sr4Var);
        }
        ecVar.encryptedBlobs_.add(eoVar);
    }
}
