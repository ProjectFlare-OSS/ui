package com.tombayley.volumepanel.app.ui.modules.preferences;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.preference.Preference;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.tombayley.volumepanel.R;
import defpackage.gm2;
import defpackage.ov2;
import defpackage.s03;
import defpackage.th0;
import defpackage.um1;
import defpackage.v42;
import defpackage.y32;
import defpackage.y50;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ColorOptionsPreference extends Preference {
    public final HashMap M;
    public MaterialButtonToggleGroup N;
    public String O;
    public String P;
    public boolean Q;
    public th0 R;
    public final v42 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorOptionsPreference(Context context) {
        super(context, null);
        context.getClass();
        this.M = y32.K(new gm2("solid", Integer.valueOf(R.id.color_type_solid)), new gm2("gradient", Integer.valueOf(R.id.color_type_gradient)));
        this.P = "";
        this.S = new y50(this, 0);
        M(this, context, null, 0, 14);
    }

    public static /* synthetic */ void M(ColorOptionsPreference colorOptionsPreference, Context context, AttributeSet attributeSet, int i, int i2) {
        if ((i2 & 2) != 0) {
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        colorOptionsPreference.L(context, attributeSet, i, 0);
    }

    public final void L(Context context, AttributeSet attributeSet, int i, int i2) {
        this.D = R.layout.preference_color_options;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s03.g, i, i2);
        typedArrayObtainStyledAttributes.getClass();
        if (typedArrayObtainStyledAttributes.hasValue(18)) {
            String string = typedArrayObtainStyledAttributes.getString(11);
            this.P = string != null ? string : "";
        } else if (typedArrayObtainStyledAttributes.hasValue(11)) {
            String string2 = typedArrayObtainStyledAttributes.getString(11);
            this.P = string2 != null ? string2 : "";
        }
        typedArrayObtainStyledAttributes.recycle();
        String strM = m(this.P);
        strM.getClass();
        this.O = strM;
    }

    public final void N(String str, boolean z) {
        this.Q = z;
        this.O = str;
        E(str);
        O(str);
        this.Q = false;
    }

    public final void O(String str) {
        str.getClass();
        MaterialButtonToggleGroup materialButtonToggleGroup = this.N;
        if (materialButtonToggleGroup == null) {
            return;
        }
        if (materialButtonToggleGroup == null) {
            um1.w("toggleBtnGroup");
            throw null;
        }
        Object obj = this.M.get(str);
        obj.getClass();
        materialButtonToggleGroup.l(((Number) obj).intValue(), true);
    }

    @Override // androidx.preference.Preference
    public final void u(ov2 ov2Var) {
        super.u(ov2Var);
        View viewFindViewById = ov2Var.a.findViewById(R.id.color_type_toggle_group);
        viewFindViewById.getClass();
        this.N = (MaterialButtonToggleGroup) viewFindViewById;
        String str = this.O;
        if (str == null) {
            um1.w("savedValue");
            throw null;
        }
        O(str);
        MaterialButtonToggleGroup materialButtonToggleGroup = this.N;
        if (materialButtonToggleGroup == null) {
            um1.w("toggleBtnGroup");
            throw null;
        }
        materialButtonToggleGroup.m.add(this.S);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorOptionsPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        context.getClass();
        this.M = y32.K(new gm2("solid", Integer.valueOf(R.id.color_type_solid)), new gm2("gradient", Integer.valueOf(R.id.color_type_gradient)));
        this.P = "";
        this.S = new y50(this, 0);
        L(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorOptionsPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0);
        context.getClass();
        this.M = y32.K(new gm2("solid", Integer.valueOf(R.id.color_type_solid)), new gm2("gradient", Integer.valueOf(R.id.color_type_gradient)));
        this.P = "";
        this.S = new y50(this, 0);
        M(this, context, attributeSet, i, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorOptionsPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.M = y32.K(new gm2("solid", Integer.valueOf(R.id.color_type_solid)), new gm2("gradient", Integer.valueOf(R.id.color_type_gradient)));
        this.P = "";
        this.S = new y50(this, 0);
        M(this, context, attributeSet, 0, 12);
    }
}
