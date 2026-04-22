package ads_mobile_sdk;

import defpackage.s82;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mz extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ Throwable a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mz(Throwable th) {
        super(0);
        this.a = th;
    }

    @Override // defpackage.o81
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return s82.p("Cronet engine initialization failed. Falling back to Java provider: ", this.a.getMessage());
    }
}
