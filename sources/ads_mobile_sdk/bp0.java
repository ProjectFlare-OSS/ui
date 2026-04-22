package ads_mobile_sdk;

import defpackage.gm4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bp0 extends Exception implements gm4 {
    public final Throwable a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bp0(Throwable th) {
        super(th);
        th.getClass();
        this.a = th;
    }

    @Override // defpackage.gm4
    public final Throwable a() {
        return this.a;
    }
}
