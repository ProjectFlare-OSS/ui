package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RatingBar;
import android.widget.TextView;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdView;
import com.tombayley.volumepanel.app.ui.ads.widget.AdIconView;
import com.tombayley.volumepanel.app.ui.ads.widget.AdNotificationView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bs extends FrameLayout {
    public yd2 a;
    public jd2 b;
    public vd2 c;

    public bs(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        vd2 vd2Var = new vd2();
        vd2Var.a = null;
        vd2Var.b = null;
        vd2Var.c = null;
        vd2Var.d = null;
        vd2Var.e = null;
        vd2Var.f = null;
        vd2Var.g = null;
        vd2Var.h = null;
        vd2Var.i = null;
        vd2Var.j = null;
        this.c = vd2Var;
    }

    public static void b(TextView textView, String str) {
        if (str == null || str.length() == 0) {
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else if (textView != null) {
            textView.setText(str);
        }
    }

    public void a(jd2 jd2Var) {
        jd2Var.getClass();
        this.b = jd2Var;
        vd2 vd2Var = this.c;
        vd2Var.getClass();
        NativeAdView nativeAdView = vd2Var.a;
        nativeAdView.getClass();
        nativeAdView.setHeadlineView(vd2Var.c);
        nativeAdView.setBodyView(vd2Var.d);
        nativeAdView.setStoreView(vd2Var.e);
        nativeAdView.setAdvertiserView(vd2Var.f);
        nativeAdView.setStarRatingView(vd2Var.g);
        nativeAdView.setPriceView(vd2Var.h);
        nativeAdView.setCallToActionView(vd2Var.i);
        vd2 vd2Var2 = this.c;
        vd2Var2.getClass();
        bj1 icon = jd2Var.getIcon();
        AdIconView adIconView = vd2Var2.b;
        if (icon != null) {
            if (adIconView != null) {
                adIconView.setVisibility(0);
            }
            AdIconView adIconView2 = vd2Var2.b;
            if (adIconView2 != null) {
                bj1 icon2 = jd2Var.getIcon();
                adIconView2.setIcon(icon2 != null ? icon2.a : null);
            }
        } else if (adIconView != null) {
            adIconView.setVisibility(8);
        }
        jd2Var.getMediaContent();
        b(vd2Var2.c, jd2Var.getHeadline());
        b(vd2Var2.d, jd2Var.getBody());
        b(vd2Var2.e, jd2Var.getStore());
        b(vd2Var2.f, jd2Var.getAdvertiser());
        b(vd2Var2.h, jd2Var.getPrice());
        Double starRating = jd2Var.getStarRating();
        RatingBar ratingBar = vd2Var2.g;
        if (starRating != null) {
            if (ratingBar != null) {
                ratingBar.setVisibility(0);
            }
            RatingBar ratingBar2 = vd2Var2.g;
            if (ratingBar2 != null) {
                Double starRating2 = jd2Var.getStarRating();
                starRating2.getClass();
                ratingBar2.setRating((float) starRating2.doubleValue());
            }
        } else if (ratingBar != null) {
            ratingBar.setVisibility(8);
        }
        String callToAction = jd2Var.getCallToAction();
        if (callToAction == null || callToAction.length() == 0) {
            Button button = vd2Var2.i;
            if (button != null) {
                button.setVisibility(8);
            }
        } else {
            Button button2 = vd2Var2.i;
            if (button2 != null) {
                button2.setVisibility(0);
            }
            Button button3 = vd2Var2.i;
            if (button3 != null) {
                button3.setText(jd2Var.getCallToAction());
            }
        }
        NativeAdView nativeAdView2 = this.c.a;
        nativeAdView2.getClass();
        nativeAdView2.setVisibility(0);
        this.c.getClass();
        nativeAdView2.b(jd2Var, null);
    }

    public final jd2 getNativeAd() {
        return this.b;
    }

    public final vd2 getNativeAdViews() {
        return this.c;
    }

    public final yd2 getStyle() {
        yd2 yd2Var = this.a;
        if (yd2Var != null) {
            return yd2Var;
        }
        um1.w("style");
        throw null;
    }

    public final void setNativeAd(jd2 jd2Var) {
        this.b = jd2Var;
    }

    public final void setNativeAdViews(vd2 vd2Var) {
        vd2Var.getClass();
        this.c = vd2Var;
    }

    public final void setStyle(yd2 yd2Var) {
        yd2Var.getClass();
        this.a = yd2Var;
    }

    public final void setStyles(yd2 yd2Var) {
        Button button;
        yd2Var.getClass();
        setStyle(yd2Var);
        int i = yd2Var.a;
        int iQ = k85.q(i, 0.5f);
        int iQ2 = k85.q(i, 0.7f);
        TextView textView = this.c.c;
        if (textView != null) {
            textView.setTextColor(i);
        }
        TextView textView2 = this.c.d;
        if (textView2 != null) {
            textView2.setTextColor(iQ);
        }
        TextView textView3 = this.c.e;
        if (textView3 != null) {
            textView3.setTextColor(iQ);
        }
        TextView textView4 = this.c.f;
        if (textView4 != null) {
            textView4.setTextColor(iQ);
        }
        TextView textView5 = this.c.h;
        if (textView5 != null) {
            textView5.setTextColor(iQ2);
        }
        AdNotificationView adNotificationView = this.c.j;
        if (adNotificationView != null) {
            adNotificationView.setColor(i);
        }
        Button button2 = this.c.i;
        if (button2 != null) {
            button2.setTextColor(yd2Var.b);
        }
        ColorStateList colorStateList = yd2Var.c;
        if (colorStateList != null && (button = this.c.i) != null) {
            button.setBackgroundTintList(colorStateList);
        }
        invalidate();
        requestLayout();
    }
}
