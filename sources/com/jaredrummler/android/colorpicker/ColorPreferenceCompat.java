package com.jaredrummler.android.colorpicker;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.preference.Preference;
import com.tombayley.volumepanel.R;
import defpackage.a03;
import defpackage.n60;
import defpackage.n71;
import defpackage.o60;
import defpackage.ov2;
import defpackage.p60;
import defpackage.rp;
import defpackage.xw;
import defpackage.z61;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class ColorPreferenceCompat extends Preference implements p60 {
    public int M;
    public final boolean N;
    public final int O;
    public final int P;
    public final boolean Q;
    public final boolean R;
    public final boolean S;
    public final boolean T;
    public final int U;
    public final int[] V;
    public final int W;

    public ColorPreferenceCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.M = -16777216;
        this.q = true;
        Context context2 = this.a;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, a03.c);
        this.N = typedArrayObtainStyledAttributes.getBoolean(9, true);
        this.O = typedArrayObtainStyledAttributes.getInt(5, 1);
        this.P = typedArrayObtainStyledAttributes.getInt(3, 1);
        this.Q = typedArrayObtainStyledAttributes.getBoolean(1, true);
        this.R = typedArrayObtainStyledAttributes.getBoolean(0, true);
        this.S = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.T = typedArrayObtainStyledAttributes.getBoolean(8, true);
        this.U = typedArrayObtainStyledAttributes.getInt(6, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(2, 0);
        this.W = typedArrayObtainStyledAttributes.getResourceId(4, R.string.cpv_default_title);
        if (resourceId != 0) {
            this.V = context2.getResources().getIntArray(resourceId);
        } else {
            this.V = o60.F0;
        }
        int i = this.P;
        int i2 = this.U;
        if (i == 1) {
            this.E = i2 == 1 ? R.layout.cpv_preference_circle_large : R.layout.cpv_preference_circle;
        } else {
            this.E = i2 == 1 ? R.layout.cpv_preference_square_large : R.layout.cpv_preference_square;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final void A(Object obj) {
        if (!(obj instanceof Integer)) {
            this.M = l(-16777216);
            return;
        }
        int iIntValue = ((Integer) obj).intValue();
        this.M = iIntValue;
        D(iIntValue);
    }

    public final z61 L() {
        Context context = this.a;
        if (context instanceof z61) {
            return (z61) context;
        }
        if (context instanceof ContextWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            if (baseContext instanceof z61) {
                return (z61) baseContext;
            }
        }
        xw.p("Error getting activity from context");
        return null;
    }

    public final void M(int i) {
        this.M = i;
        D(i);
        q();
    }

    @Override // defpackage.p60
    public final void g(int i) {
    }

    @Override // defpackage.p60
    public final void h(int i, int i2) {
        M(i2);
    }

    @Override // androidx.preference.Preference
    public final void s() {
        super.s();
        if (this.N) {
            o60 o60Var = (o60) L().m().C("color_" + this.k);
            if (o60Var != null) {
                o60Var.l0 = this;
            }
        }
    }

    @Override // androidx.preference.Preference
    public void u(ov2 ov2Var) {
        super.u(ov2Var);
        ColorPanelView colorPanelView = (ColorPanelView) ov2Var.a.findViewById(R.id.cpv_preference_preview_color_panel);
        if (colorPanelView != null) {
            colorPanelView.setColor(this.M);
        }
    }

    @Override // androidx.preference.Preference
    public void v() {
        if (this.N) {
            n60 n60VarL0 = o60.l0();
            n60VarL0.b = this.O;
            n60VarL0.a = this.W;
            n60VarL0.j = this.P;
            n60VarL0.c = this.V;
            n60VarL0.g = this.Q;
            n60VarL0.h = this.R;
            n60VarL0.f = this.S;
            n60VarL0.i = this.T;
            n60VarL0.d = this.M;
            o60 o60VarA = n60VarL0.a();
            o60VarA.l0 = this;
            n71 n71VarM = L().m();
            n71VarM.getClass();
            rp rpVar = new rp(n71VarM);
            rpVar.f(0, o60VarA, "color_" + this.k, 1);
            rpVar.d(true);
        }
    }

    @Override // androidx.preference.Preference
    public final Object x(TypedArray typedArray, int i) {
        return Integer.valueOf(typedArray.getInteger(i, -16777216));
    }
}
