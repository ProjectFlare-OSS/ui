package defpackage;

import ads_mobile_sdk.al1;
import ads_mobile_sdk.un1;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f72 extends FrameLayout {
    public ImageView.ScaleType a;
    public z52 b;
    public un1 c;

    public final ImageView.ScaleType getImageScaleType() {
        return this.a;
    }

    public final z52 getMediaContent() {
        return this.b;
    }

    public final void setImageScaleType(ImageView.ScaleType scaleType) {
        un1 un1Var;
        this.a = scaleType;
        if (scaleType != null) {
            synchronized (this) {
                un1Var = this.c;
            }
            if (un1Var != null) {
                un1Var.a(scaleType);
            }
        }
    }

    public final void setMediaContent(z52 z52Var) {
        InternalNativeAd internalNativeAdA;
        this.b = z52Var;
        if (z52Var == null || (internalNativeAdA = z52Var.a()) == null || internalNativeAdA.p.b != al1.CUSTOM_NATIVE || internalNativeAdA.r.a(this)) {
            return;
        }
        removeAllViews();
    }
}
