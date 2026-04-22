package com.google.android.material.theme;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.button.MaterialButton;
import com.tombayley.volumepanel.R;
import defpackage.bj;
import defpackage.c52;
import defpackage.f42;
import defpackage.g52;
import defpackage.gk;
import defpackage.jw;
import defpackage.k85;
import defpackage.m52;
import defpackage.mk5;
import defpackage.qg0;
import defpackage.wh;
import defpackage.zz2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class MaterialComponentsViewInflater extends gk {
    @Override // defpackage.gk
    public final wh a(Context context, AttributeSet attributeSet) {
        return new f42(context, attributeSet);
    }

    @Override // defpackage.gk
    public final AppCompatButton b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // defpackage.gk
    public final AppCompatCheckBox c(Context context, AttributeSet attributeSet) {
        return new c52(context, attributeSet, 0);
    }

    @Override // defpackage.gk
    public final bj d(Context context, AttributeSet attributeSet) {
        g52 g52Var = new g52(qg0.S(context, attributeSet, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton), attributeSet);
        Context context2 = g52Var.getContext();
        TypedArray typedArrayW = jw.w(context2, attributeSet, zz2.v, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        if (typedArrayW.hasValue(0)) {
            g52Var.setButtonTintList(mk5.H(context2, typedArrayW, 0));
        }
        g52Var.f = typedArrayW.getBoolean(1, false);
        typedArrayW.recycle();
        return g52Var;
    }

    @Override // defpackage.gk
    public final AppCompatTextView e(Context context, AttributeSet attributeSet) {
        m52 m52Var = new m52(qg0.S(context, attributeSet, android.R.attr.textViewStyle, 0), attributeSet, android.R.attr.textViewStyle);
        Context context2 = m52Var.getContext();
        if (k85.A(context2, R.attr.textAppearanceLineHeightEnabled, true)) {
            Resources.Theme theme = context2.getTheme();
            int[] iArr = zz2.z;
            TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
            int iG = m52.g(context2, typedArrayObtainStyledAttributes, 1, 2);
            typedArrayObtainStyledAttributes.recycle();
            if (iG == -1) {
                TypedArray typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
                int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
                typedArrayObtainStyledAttributes2.recycle();
                if (resourceId != -1) {
                    TypedArray typedArrayObtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, zz2.y);
                    int iG2 = m52.g(m52Var.getContext(), typedArrayObtainStyledAttributes3, 2, 4);
                    typedArrayObtainStyledAttributes3.recycle();
                    if (iG2 >= 0) {
                        m52Var.setLineHeight(iG2);
                    }
                }
            }
        }
        return m52Var;
    }
}
