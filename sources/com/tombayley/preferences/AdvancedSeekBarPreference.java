package com.tombayley.preferences;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.preference.Preference;
import com.tombayley.volumepanel.R;
import defpackage.j03;
import defpackage.ll0;
import defpackage.n7;
import defpackage.ov2;
import defpackage.p7;
import defpackage.r33;
import defpackage.s03;
import defpackage.te2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class AdvancedSeekBarPreference extends Preference {
    public AdvancedSeekBarLayout M;
    public n7 N;
    public te2 O;
    public int P;
    public float Q;
    public String R;
    public boolean S;
    public int T;
    public int U;
    public int V;
    public String W;
    public String X;
    public boolean Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdvancedSeekBarPreference(Context context) {
        super(context, null);
        context.getClass();
        this.Q = 1.0f;
        this.R = "";
        this.T = 1;
        this.V = 100;
        M(this, context, null, 0, 14);
    }

    public static /* synthetic */ void M(AdvancedSeekBarPreference advancedSeekBarPreference, Context context, AttributeSet attributeSet, int i, int i2) {
        if ((i2 & 2) != 0) {
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        advancedSeekBarPreference.L(context, attributeSet, i, 0);
    }

    public final void L(Context context, AttributeSet attributeSet, int i, int i2) {
        int i3;
        this.D = R.layout.preference_advanced_seekbar_layout;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j03.b, i, i2);
        typedArrayObtainStyledAttributes.getClass();
        this.S = typedArrayObtainStyledAttributes.getBoolean(3, this.S);
        this.T = typedArrayObtainStyledAttributes.getInt(0, this.T);
        this.Q = typedArrayObtainStyledAttributes.getFloat(6, this.Q);
        String string = typedArrayObtainStyledAttributes.getString(7);
        if (string == null) {
            string = this.R;
        }
        this.R = string;
        this.U = typedArrayObtainStyledAttributes.getInt(2, this.U);
        this.V = typedArrayObtainStyledAttributes.getInt(1, this.V);
        this.W = typedArrayObtainStyledAttributes.getString(5);
        this.X = typedArrayObtainStyledAttributes.getString(4);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, s03.g, i, i2);
        typedArrayObtainStyledAttributes2.getClass();
        try {
            if (typedArrayObtainStyledAttributes2.hasValue(18)) {
                i3 = typedArrayObtainStyledAttributes2.getInt(18, this.P);
            } else {
                boolean zHasValue = typedArrayObtainStyledAttributes2.hasValue(11);
                int i4 = this.P;
                i3 = zHasValue ? typedArrayObtainStyledAttributes2.getInt(11, i4) : i4;
            }
            this.P = i3;
        } catch (Exception e) {
            e.printStackTrace();
        }
        typedArrayObtainStyledAttributes2.recycle();
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void N(int i, boolean z) {
        this.Y = z;
        int iO = ll0.o(i, this.U, this.V);
        D(iO);
        AdvancedSeekBarLayout advancedSeekBarLayout = this.M;
        if (advancedSeekBarLayout != null) {
            advancedSeekBarLayout.setProgress(iO);
        }
        this.Y = false;
    }

    @Override // androidx.preference.Preference
    public final void u(ov2 ov2Var) {
        super.u(ov2Var);
        r33 r33Var = new r33();
        View view = ov2Var.a;
        view.getClass();
        AdvancedSeekBarLayout advancedSeekBarLayout = (AdvancedSeekBarLayout) view;
        advancedSeekBarLayout.setSeekBarChangeListener(null);
        advancedSeekBarLayout.setAdjustClickListener(null);
        advancedSeekBarLayout.setTitle(this.W);
        advancedSeekBarLayout.setSummary(this.X);
        advancedSeekBarLayout.setValueMult(this.Q);
        advancedSeekBarLayout.setValueSuffix(this.R);
        advancedSeekBarLayout.p(this.S);
        advancedSeekBarLayout.setPlusMinusAmount(this.T);
        advancedSeekBarLayout.setSeekBarMin(this.U);
        advancedSeekBarLayout.setSeekBarMax(this.V);
        int iL = l(this.P);
        int i = this.U;
        int iO = ll0.o(iL - i, 0, this.V - i);
        int i2 = this.T;
        int i3 = (iO / i2) * i2;
        int i4 = this.U;
        advancedSeekBarLayout.setProgress(ll0.o(i3 + i4, i4, this.V));
        advancedSeekBarLayout.setAdjustClickListener(this.O);
        advancedSeekBarLayout.setSeekBarChangeListener(new p7(this, r33Var));
        advancedSeekBarLayout.setAdjustClickListener(new p7(r33Var, this));
        this.M = advancedSeekBarLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdvancedSeekBarPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        context.getClass();
        this.Q = 1.0f;
        this.R = "";
        this.T = 1;
        this.V = 100;
        L(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdvancedSeekBarPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0);
        context.getClass();
        this.Q = 1.0f;
        this.R = "";
        this.T = 1;
        this.V = 100;
        M(this, context, attributeSet, i, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdvancedSeekBarPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.Q = 1.0f;
        this.R = "";
        this.T = 1;
        this.V = 100;
        M(this, context, attributeSet, 0, 12);
    }
}
