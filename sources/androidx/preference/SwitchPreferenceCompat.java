package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import androidx.appcompat.widget.SwitchCompat;
import com.tombayley.volumepanel.R;
import defpackage.h20;
import defpackage.ov2;
import defpackage.s03;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class SwitchPreferenceCompat extends TwoStatePreference {
    public final h20 R;
    public final String S;
    public final String T;

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.switchPreferenceCompatStyle, 0);
        this.R = new h20(this, 2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s03.m, R.attr.switchPreferenceCompatStyle, 0);
        String string = typedArrayObtainStyledAttributes.getString(7);
        this.N = string == null ? typedArrayObtainStyledAttributes.getString(0) : string;
        if (this.M) {
            q();
        }
        String string2 = typedArrayObtainStyledAttributes.getString(6);
        this.O = string2 == null ? typedArrayObtainStyledAttributes.getString(1) : string2;
        if (!this.M) {
            q();
        }
        String string3 = typedArrayObtainStyledAttributes.getString(9);
        this.S = string3 == null ? typedArrayObtainStyledAttributes.getString(3) : string3;
        q();
        String string4 = typedArrayObtainStyledAttributes.getString(8);
        this.T = string4 == null ? typedArrayObtainStyledAttributes.getString(4) : string4;
        q();
        this.Q = typedArrayObtainStyledAttributes.getBoolean(5, typedArrayObtainStyledAttributes.getBoolean(2, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final void B(View view) {
        super.B(view);
        if (((AccessibilityManager) this.a.getSystemService("accessibility")).isEnabled()) {
            N(view.findViewById(R.id.switchWidget));
            M(view.findViewById(android.R.id.summary));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N(View view) {
        boolean z = view instanceof SwitchCompat;
        if (z) {
            ((SwitchCompat) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.M);
        }
        if (z) {
            SwitchCompat switchCompat = (SwitchCompat) view;
            switchCompat.setTextOn(this.S);
            switchCompat.setTextOff(this.T);
            switchCompat.setOnCheckedChangeListener(this.R);
        }
    }

    @Override // androidx.preference.Preference
    public final void u(ov2 ov2Var) {
        super.u(ov2Var);
        N(ov2Var.s(R.id.switchWidget));
        M(ov2Var.s(android.R.id.summary));
    }
}
