package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;
import defpackage.q81;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sk1 extends defpackage.nt1 implements q81 {
    public static final sk1 a = new sk1();

    public sk1() {
        super(1);
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        InternalNativeAd internalNativeAd = (InternalNativeAd) obj;
        internalNativeAd.getClass();
        return new gk1(internalNativeAd);
    }
}
