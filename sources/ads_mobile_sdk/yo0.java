package ads_mobile_sdk;

import defpackage.vi4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yo0 extends defpackage.nt1 implements defpackage.o81 {
    public static final yo0 a = new yo0();

    public yo0() {
        super(0);
    }

    @Override // defpackage.o81
    public final Object invoke() {
        return (vi4) zo0.b.a("MobileAds.initialize must be called before using the Google Mobile Ads SDK.");
    }
}
