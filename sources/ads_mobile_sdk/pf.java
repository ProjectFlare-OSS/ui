package ads_mobile_sdk;

import defpackage.zi4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pf implements zi4 {
    public final x a;

    public pf(x xVar) {
        xVar.getClass();
        this.a = xVar;
    }

    @Override // defpackage.zi4
    public final oq0 a() {
        return oq0.APP_OPEN;
    }

    @Override // defpackage.zi4
    public final Object c(defpackage.ee0 ee0Var) {
        boolean z;
        x xVar = this.a;
        synchronized (xVar) {
            z = xVar.m;
        }
        return new op0(new of(z));
    }
}
