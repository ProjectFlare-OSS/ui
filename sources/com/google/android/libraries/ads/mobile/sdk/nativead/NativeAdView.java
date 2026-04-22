package com.google.android.libraries.ads.mobile.sdk.nativead;

import ads_mobile_sdk.fp0;
import ads_mobile_sdk.un1;
import ads_mobile_sdk.vl1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import defpackage.f72;
import defpackage.jd2;
import defpackage.uq;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class NativeAdView extends uq {
    public static final /* synthetic */ int c = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
    }

    public final void b(jd2 jd2Var, f72 f72Var) {
        jd2Var.getClass();
        getNativeAdViewContainer().a(f72Var, "3010");
        if (f72Var != null) {
            un1 un1Var = new un1(this);
            synchronized (f72Var) {
                f72Var.c = un1Var;
            }
            ImageView.ScaleType scaleType = f72Var.a;
            if (scaleType != null) {
                un1Var.a(scaleType);
            }
        }
        if (jd2Var instanceof vl1) {
            getNativeAdViewContainer().a(((vl1) jd2Var).b);
        } else {
            fp0.c("Internal Error: Cannot display Native Ad", null);
        }
    }

    public final View getAdvertiserView() {
        return getNativeAdViewContainer().b("3005");
    }

    public final View getBodyView() {
        return getNativeAdViewContainer().b("3004");
    }

    public final f72 getMediaView() {
        View viewB = getNativeAdViewContainer().b("3010");
        if (viewB instanceof f72) {
            return (f72) viewB;
        }
        return null;
    }

    public final View getPriceView() {
        return getNativeAdViewContainer().b("3007");
    }

    public final View getStoreView() {
        return getNativeAdViewContainer().b("3006");
    }

    public final void setAdvertiserView(View view) {
        getNativeAdViewContainer().a(view, "3005");
    }

    public final void setBodyView(View view) {
        getNativeAdViewContainer().a(view, "3004");
    }

    public final void setPriceView(View view) {
        getNativeAdViewContainer().a(view, "3007");
    }

    public final void setStoreView(View view) {
        getNativeAdViewContainer().a(view, "3006");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAdView(Context context) {
        super(context);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAdView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        attributeSet.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAdView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        context.getClass();
        attributeSet.getClass();
    }
}
