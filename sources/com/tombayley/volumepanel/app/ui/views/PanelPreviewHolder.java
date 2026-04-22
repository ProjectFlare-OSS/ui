package com.tombayley.volumepanel.app.ui.views;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import com.tombayley.volumepanel.R;
import defpackage.pl0;
import defpackage.um1;
import defpackage.vo2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PanelPreviewHolder extends CardView {
    public AppCompatImageView g;
    public TextView h;
    public ViewGroup i;
    public AppCompatImageView j;
    public ViewGroup k;
    public GradientDrawable l;
    public vo2 m;

    public /* synthetic */ PanelPreviewHolder(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final ViewGroup getClickableOverlay() {
        ViewGroup viewGroup = this.k;
        if (viewGroup != null) {
            return viewGroup;
        }
        um1.w("clickableOverlay");
        throw null;
    }

    public final vo2 getPanel() {
        vo2 vo2Var = this.m;
        if (vo2Var != null) {
            return vo2Var;
        }
        um1.w("panel");
        throw null;
    }

    public final GradientDrawable getStrokeDrawable() {
        GradientDrawable gradientDrawable = this.l;
        if (gradientDrawable != null) {
            return gradientDrawable;
        }
        um1.w("strokeDrawable");
        throw null;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.logo);
        viewFindViewById.getClass();
        this.g = (AppCompatImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.title);
        viewFindViewById2.getClass();
        this.h = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.panel_preview_holder);
        viewFindViewById3.getClass();
        this.i = (ViewGroup) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.premium_badge);
        viewFindViewById4.getClass();
        this.j = (AppCompatImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.clickable);
        viewFindViewById5.getClass();
        setClickableOverlay((ViewGroup) viewFindViewById5);
        Drawable background = getClickableOverlay().getBackground();
        background.getClass();
        setStrokeDrawable((GradientDrawable) background);
    }

    public final void setClickableOverlay(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.k = viewGroup;
    }

    public final void setLogo(Integer num) {
        AppCompatImageView appCompatImageView = this.g;
        if (appCompatImageView == null) {
            um1.w("logo");
            throw null;
        }
        appCompatImageView.setVisibility(0);
        AppCompatImageView appCompatImageView2 = this.g;
        if (num == null) {
            if (appCompatImageView2 != null) {
                appCompatImageView2.setImageResource(0);
                return;
            } else {
                um1.w("logo");
                throw null;
            }
        }
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageResource(num.intValue());
        } else {
            um1.w("logo");
            throw null;
        }
    }

    public final void setLogoColor(Integer num) {
        AppCompatImageView appCompatImageView = this.g;
        if (num != null) {
            if (appCompatImageView != null) {
                appCompatImageView.setImageTintList(ColorStateList.valueOf(num.intValue()));
                return;
            } else {
                um1.w("logo");
                throw null;
            }
        }
        if (appCompatImageView == null) {
            um1.w("logo");
            throw null;
        }
        appCompatImageView.setImageTintList(null);
        AppCompatImageView appCompatImageView2 = this.g;
        if (appCompatImageView2 != null) {
            appCompatImageView2.clearColorFilter();
        } else {
            um1.w("logo");
            throw null;
        }
    }

    public final void setPanel(vo2 vo2Var) {
        vo2Var.getClass();
        this.m = vo2Var;
    }

    public final void setPremiumBadgeVisible(boolean z) {
        AppCompatImageView appCompatImageView = this.j;
        if (appCompatImageView != null) {
            appCompatImageView.setVisibility(z ? 0 : 8);
        } else {
            um1.w("premiumBadge");
            throw null;
        }
    }

    public final void setPreviewView(vo2 vo2Var) {
        vo2Var.getClass();
        ViewGroup viewGroup = this.i;
        if (viewGroup == null) {
            um1.w("previewHolder");
            throw null;
        }
        viewGroup.removeAllViews();
        setPanel(vo2Var);
        ViewGroup viewGroup2 = this.i;
        if (viewGroup2 != null) {
            viewGroup2.addView(vo2Var);
        } else {
            um1.w("previewHolder");
            throw null;
        }
    }

    public final void setStrokeDrawable(GradientDrawable gradientDrawable) {
        gradientDrawable.getClass();
        this.l = gradientDrawable;
    }

    public final void setTitle(String str) {
        str.getClass();
        TextView textView = this.h;
        if (textView != null) {
            textView.setText(str);
        } else {
            um1.w("title");
            throw null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelPreviewHolder(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelPreviewHolder(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelPreviewHolder(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
