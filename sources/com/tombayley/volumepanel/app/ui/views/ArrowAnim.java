package com.tombayley.volumepanel.app.ui.views;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.tombayley.volumepanel.R;
import defpackage.cm;
import defpackage.ki4;
import defpackage.pl0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ArrowAnim extends FrameLayout {
    public final AppCompatImageView a;
    public cm b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArrowAnim(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        AppCompatImageView appCompatImageView = new AppCompatImageView(context);
        this.a = appCompatImageView;
        this.b = cm.e;
        removeAllViews();
        addView(appCompatImageView, new FrameLayout.LayoutParams(-1, -1));
    }

    private final void setArrow(cm cmVar) {
        if (this.b == cmVar) {
            return;
        }
        this.b = cmVar;
        int iOrdinal = cmVar.ordinal();
        int i = R.drawable.ic_arrow_anim_to_up_animation;
        AppCompatImageView appCompatImageView = this.a;
        if (iOrdinal == 0) {
            e(-90.0f);
        } else if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                e(-90.0f);
            } else {
                if (iOrdinal != 3) {
                    if (iOrdinal == 4) {
                        appCompatImageView.setImageDrawable(null);
                        return;
                    } else {
                        ki4.a();
                        return;
                    }
                }
                e(0.0f);
            }
            i = R.drawable.ic_arrow_anim_to_down_animation;
        } else {
            e(0.0f);
        }
        Drawable drawable = getContext().getDrawable(i);
        drawable.getClass();
        AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
        appCompatImageView.setImageDrawable(animatedVectorDrawable);
        try {
            animatedVectorDrawable.start();
        } catch (ClassCastException unused) {
        }
    }

    public final void a() {
        setArrow(cm.d);
    }

    public final void b() {
        setArrow(cm.a);
    }

    public final void c() {
        setArrow(cm.c);
    }

    public final void d() {
        setArrow(cm.b);
    }

    public final void e(float f) {
        AppCompatImageView appCompatImageView = this.a;
        if (appCompatImageView.getRotation() == f) {
            return;
        }
        appCompatImageView.setRotation(f);
    }

    public final void setArrowColor(ColorStateList colorStateList) {
        colorStateList.getClass();
        this.a.setImageTintList(colorStateList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ArrowAnim(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ArrowAnim(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ ArrowAnim(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
