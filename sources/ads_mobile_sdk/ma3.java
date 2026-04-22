package ads_mobile_sdk;

import defpackage.ad4;
import defpackage.ld4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ma3 implements ad4 {
    public final /* synthetic */ defpackage.pz a;

    public ma3(defpackage.rz rzVar) {
        this.a = rzVar;
    }

    @Override // defpackage.ad4
    public final void onSuccess(ld4 ld4Var) {
        this.a.resumeWith(new op0(ld4Var));
    }
}
