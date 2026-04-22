package com.tombayley.volumepanel.app.ui.ads;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatRatingBar;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdView;
import com.google.android.material.button.MaterialButton;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.ads.widget.AdIconView;
import com.tombayley.volumepanel.app.ui.ads.widget.AdNotificationView;
import defpackage.bs;
import defpackage.jd2;
import defpackage.jg0;
import defpackage.ki4;
import defpackage.o6;
import defpackage.pl0;
import defpackage.vd2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class TemplatePreferenceSlim extends bs {
    public final o6 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplatePreferenceSlim(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        context.getClass();
        LayoutInflater.from(context).inflate(R.layout.ad_template_preference_slim, this);
        int i3 = R.id.ad_icon;
        AdIconView adIconView = (AdIconView) jg0.l(this, R.id.ad_icon);
        if (adIconView != null) {
            i3 = R.id.ad_notification;
            AdNotificationView adNotificationView = (AdNotificationView) jg0.l(this, R.id.ad_notification);
            if (adNotificationView != null) {
                i3 = R.id.advertiser;
                AppCompatTextView appCompatTextView = (AppCompatTextView) jg0.l(this, R.id.advertiser);
                if (appCompatTextView != null) {
                    i3 = R.id.body;
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) jg0.l(this, R.id.body);
                    if (appCompatTextView2 != null) {
                        i3 = R.id.content_holder;
                        if (((LinearLayout) jg0.l(this, R.id.content_holder)) != null) {
                            i3 = R.id.cta;
                            MaterialButton materialButton = (MaterialButton) jg0.l(this, R.id.cta);
                            if (materialButton != null) {
                                i3 = R.id.headline;
                                AppCompatTextView appCompatTextView3 = (AppCompatTextView) jg0.l(this, R.id.headline);
                                if (appCompatTextView3 != null) {
                                    i3 = R.id.native_ad_view;
                                    NativeAdView nativeAdView = (NativeAdView) jg0.l(this, R.id.native_ad_view);
                                    if (nativeAdView != null) {
                                        i3 = R.id.price;
                                        AppCompatTextView appCompatTextView4 = (AppCompatTextView) jg0.l(this, R.id.price);
                                        if (appCompatTextView4 != null) {
                                            i3 = R.id.price_rating_row;
                                            LinearLayout linearLayout = (LinearLayout) jg0.l(this, R.id.price_rating_row);
                                            if (linearLayout != null) {
                                                i3 = R.id.star_rating;
                                                AppCompatRatingBar appCompatRatingBar = (AppCompatRatingBar) jg0.l(this, R.id.star_rating);
                                                if (appCompatRatingBar != null) {
                                                    i3 = R.id.store;
                                                    AppCompatTextView appCompatTextView5 = (AppCompatTextView) jg0.l(this, R.id.store);
                                                    if (appCompatTextView5 != null) {
                                                        this.d = new o6(adIconView, adNotificationView, appCompatTextView, appCompatTextView2, materialButton, appCompatTextView3, nativeAdView, appCompatTextView4, linearLayout, appCompatRatingBar, appCompatTextView5);
                                                        return;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        ki4.q("Missing required view with ID: ".concat(getResources().getResourceName(i3)));
        throw null;
    }

    @Override // defpackage.bs
    public final void a(jd2 jd2Var) {
        jd2Var.getClass();
        super.a(jd2Var);
        LinearLayout linearLayout = this.d.i;
        String price = jd2Var.getPrice();
        linearLayout.setVisibility(((price == null || price.length() == 0) && jd2Var.getStarRating() == null) ? 8 : 0);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        vd2 nativeAdViews = getNativeAdViews();
        o6 o6Var = this.d;
        nativeAdViews.a = o6Var.g;
        getNativeAdViews().b = o6Var.a;
        getNativeAdViews().c = o6Var.f;
        getNativeAdViews().d = o6Var.d;
        getNativeAdViews().e = o6Var.k;
        getNativeAdViews().f = o6Var.c;
        getNativeAdViews().h = o6Var.h;
        getNativeAdViews().g = o6Var.j;
        getNativeAdViews().i = o6Var.e;
        getNativeAdViews().j = o6Var.b;
        NativeAdView nativeAdView = getNativeAdViews().a;
        nativeAdView.getClass();
        nativeAdView.setVisibility(8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TemplatePreferenceSlim(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TemplatePreferenceSlim(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TemplatePreferenceSlim(Context context) {
        this(context, null, 0, 0, 14, null);
        context.getClass();
    }

    public /* synthetic */ TemplatePreferenceSlim(Context context, AttributeSet attributeSet, int i, int i2, int i3, pl0 pl0Var) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }
}
