package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;
import defpackage.jc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d50 extends fk {
    public static final /* synthetic */ defpackage.dr1[] g;
    public final InternalNativeAd b;
    public final oy2 c;
    public final oy2 d;
    public final String e;
    public final df1 f;

    static {
        jc2 jc2Var = new jc2(d50.class, "adEventCallback", "getAdEventCallback()Lcom/google/android/libraries/ads/mobile/sdk/nativead/NativeAdEventCallback;", 0);
        defpackage.x33.a.getClass();
        g = new defpackage.dr1[]{jc2Var, new jc2(d50.class, "onCustomClickListener", "getOnCustomClickListener()Lcom/google/android/libraries/ads/mobile/sdk/nativead/OnCustomClickListener;", 0)};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d50(InternalNativeAd internalNativeAd) {
        super(internalNativeAd);
        internalNativeAd.getClass();
        this.b = internalNativeAd;
        this.c = new oy2(new b50(this), null);
        this.d = new oy2(new c50(this), null);
        this.e = internalNativeAd.p.c;
        this.f = new df1(internalNativeAd);
    }
}
