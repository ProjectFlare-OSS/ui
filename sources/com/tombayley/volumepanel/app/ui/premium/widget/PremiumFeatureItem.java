package com.tombayley.volumepanel.app.ui.premium.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.tombayley.volumepanel.R;
import defpackage.jg0;
import defpackage.jo2;
import defpackage.ki4;
import defpackage.l03;
import defpackage.pl0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PremiumFeatureItem extends FrameLayout {
    public final jo2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PremiumFeatureItem(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.premium_feature_item, (ViewGroup) this, false);
        addView(viewInflate);
        int i2 = R.id.feature_desc;
        AppCompatTextView appCompatTextView = (AppCompatTextView) jg0.l(viewInflate, R.id.feature_desc);
        if (appCompatTextView != null) {
            i2 = R.id.feature_icon;
            AppCompatImageView appCompatImageView = (AppCompatImageView) jg0.l(viewInflate, R.id.feature_icon);
            if (appCompatImageView != null) {
                i2 = R.id.feature_title;
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) jg0.l(viewInflate, R.id.feature_title);
                if (appCompatTextView2 != null) {
                    this.a = new jo2(appCompatTextView, appCompatImageView, appCompatTextView2, 8);
                    TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l03.f);
                    typedArrayObtainStyledAttributes.getClass();
                    setIcon(typedArrayObtainStyledAttributes.getDrawable(0));
                    setTitle(typedArrayObtainStyledAttributes.getString(3));
                    setSummary(typedArrayObtainStyledAttributes.getString(1));
                    if (!typedArrayObtainStyledAttributes.getBoolean(2, true)) {
                        appCompatImageView.setImageTintList(null);
                    }
                    typedArrayObtainStyledAttributes.recycle();
                    return;
                }
            }
        }
        ki4.q("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
        throw null;
    }

    public final void setIcon(Drawable drawable) {
        ((AppCompatImageView) this.a.b).setImageDrawable(drawable);
    }

    public final void setSummary(String str) {
        AppCompatTextView appCompatTextView = (AppCompatTextView) this.a.c;
        appCompatTextView.setVisibility((str == null || str.length() == 0) ? 8 : 0);
        appCompatTextView.setText(str);
    }

    public final void setTitle(String str) {
        ((AppCompatTextView) this.a.d).setText(str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PremiumFeatureItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PremiumFeatureItem(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PremiumFeatureItem(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
