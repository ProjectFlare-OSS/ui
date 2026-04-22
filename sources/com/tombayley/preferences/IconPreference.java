package com.tombayley.preferences;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.preference.Preference;
import com.tombayley.volumepanel.R;
import defpackage.j03;
import defpackage.ov2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class IconPreference extends Preference {
    public AppCompatImageView M;
    public Drawable N;
    public Integer O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconPreference(Context context) {
        super(context, null);
        context.getClass();
        L(context, null, 0, 0);
    }

    public final void L(Context context, AttributeSet attributeSet, int i, int i2) {
        this.E = R.layout.preference_widget_icon;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j03.c, i, i2);
        typedArrayObtainStyledAttributes.getClass();
        this.N = typedArrayObtainStyledAttributes.getDrawable(0);
        this.O = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(1, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final void u(ov2 ov2Var) {
        super.u(ov2Var);
        AppCompatImageView appCompatImageView = (AppCompatImageView) ov2Var.a.findViewById(R.id.widget_icon);
        this.M = appCompatImageView;
        Drawable drawable = this.N;
        this.N = drawable;
        if (appCompatImageView != null) {
            appCompatImageView.setImageDrawable(drawable);
        }
        Integer num = this.O;
        this.O = num;
        if (this.M == null) {
            return;
        }
        ColorStateList colorStateListValueOf = (num == null || num.intValue() == 0) ? null : ColorStateList.valueOf(num.intValue());
        AppCompatImageView appCompatImageView2 = this.M;
        appCompatImageView2.getClass();
        appCompatImageView2.setImageTintList(colorStateListValueOf);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        context.getClass();
        L(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0);
        context.getClass();
        L(context, attributeSet, i, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        L(context, attributeSet, 0, 0);
    }
}
