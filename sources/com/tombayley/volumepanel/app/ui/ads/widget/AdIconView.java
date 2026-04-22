package com.tombayley.volumepanel.app.ui.ads.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import com.tombayley.volumepanel.R;
import defpackage.gj2;
import defpackage.jg0;
import defpackage.ki4;
import defpackage.pl0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class AdIconView extends CardView {
    public final gj2 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdIconView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        LayoutInflater.from(context).inflate(R.layout.widget_ad_icon, this);
        AppCompatImageView appCompatImageView = (AppCompatImageView) jg0.l(this, R.id.widget_ad_icon);
        if (appCompatImageView == null) {
            ki4.q("Missing required view with ID: ".concat(getResources().getResourceName(R.id.widget_ad_icon)));
            throw null;
        }
        this.g = new gj2((Object) appCompatImageView);
        setCardElevation(0.0f);
        setRadius(context.getResources().getDimension(R.dimen.ad_icon_radius));
        setCardBackgroundColor(0);
    }

    public final void setIcon(Drawable drawable) {
        ((AppCompatImageView) this.g.a).setImageDrawable(drawable);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdIconView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdIconView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ AdIconView(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
