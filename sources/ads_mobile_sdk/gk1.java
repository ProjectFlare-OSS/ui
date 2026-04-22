package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;
import defpackage.e73;
import defpackage.ts4;
import defpackage.xn4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gk1 implements xn4, ts4 {
    public final InternalNativeAd a;

    public gk1(InternalNativeAd internalNativeAd) {
        internalNativeAd.getClass();
        this.a = internalNativeAd;
    }

    @Override // defpackage.ts4
    public final void a(e73 e73Var) {
        e73Var.getClass();
        InternalNativeAd internalNativeAd = this.a;
        internalNativeAd.getClass();
        internalNativeAd.j = e73Var;
    }

    @Override // defpackage.ts4
    public final h1 b() {
        return this.a.b();
    }

    @Override // defpackage.ts4
    public final void destroy() {
        this.a.destroy();
    }

    @Override // defpackage.ts4
    public final Object a(defpackage.ee0 ee0Var) {
        return this.a.a(ee0Var);
    }

    @Override // defpackage.ts4
    public final e33 a() {
        return this.a.a();
    }
}
