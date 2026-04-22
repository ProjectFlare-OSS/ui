package ads_mobile_sdk;

import android.graphics.drawable.Drawable;
import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;
import defpackage.z52;
import defpackage.z84;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class df1 implements z52 {
    public final InternalNativeAd a;
    public Drawable b;
    public final float c;
    public final float d;
    public final float e;
    public final z84 f;
    public final boolean g;

    public df1(InternalNativeAd internalNativeAd) {
        internalNativeAd.getClass();
        this.a = internalNativeAd;
        this.b = a().t.e();
        this.c = a().t.a();
        this.d = a().t.c();
        this.e = a().t.b();
        this.f = a().t.f();
        this.g = a().t.d();
    }

    @Override // defpackage.z52
    public final InternalNativeAd a() {
        return this.a;
    }
}
