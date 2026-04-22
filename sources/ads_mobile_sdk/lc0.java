package ads_mobile_sdk;

import defpackage.zi4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lc0 implements zi4 {
    public final oh a;

    public lc0(oh ohVar) {
        ohVar.getClass();
        this.a = ohVar;
    }

    @Override // defpackage.zi4
    public final oq0 a() {
        return oq0.DEBUG_SIGNAL;
    }

    @Override // defpackage.zi4
    public final Object c(defpackage.ee0 ee0Var) {
        Object obj = this.a.f.get();
        obj.getClass();
        return new op0(new kc0((String) obj, this.a.g.get()));
    }
}
