package ads_mobile_sdk;

import defpackage.a73;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mv0 implements defpackage.cz {
    public final /* synthetic */ defpackage.pz a;

    public mv0(defpackage.rz rzVar) {
        this.a = rzVar;
    }

    @Override // defpackage.cz
    public final void onFailure(defpackage.wy wyVar, IOException iOException) {
        wyVar.getClass();
        iOException.getClass();
        this.a.k(new jp0(iOException, h61.NETWORK_ERROR, null, 4), new kv0(wyVar));
    }

    @Override // defpackage.cz
    public final void onResponse(defpackage.wy wyVar, a73 a73Var) {
        wyVar.getClass();
        a73Var.getClass();
        this.a.k(new op0(a73Var), new lv0(wyVar));
    }
}
