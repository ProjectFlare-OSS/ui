package ads_mobile_sdk;

import defpackage.zi4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yg1 implements zi4 {
    public final oh a;

    public yg1(oh ohVar) {
        ohVar.getClass();
        this.a = ohVar;
    }

    @Override // defpackage.zi4
    public final oq0 a() {
        return oq0.MEMORY;
    }

    @Override // defpackage.zi4
    public final Object c(defpackage.ee0 ee0Var) {
        Runtime runtime = Runtime.getRuntime();
        return new op0(new xg1(runtime.freeMemory(), runtime.maxMemory(), runtime.totalMemory(), this.a.d.get()));
    }
}
