package ads_mobile_sdk;

import defpackage.s91;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m33 implements s91 {
    public final /* synthetic */ o23 a;

    public m33(o23 o23Var) {
        this.a = o23Var;
    }

    @Override // defpackage.s91
    public final void onFailure(Throwable th) {
        this.a.a(th);
        this.a.a();
    }

    @Override // defpackage.s91
    public final void onSuccess(Object obj) {
        this.a.a();
    }
}
