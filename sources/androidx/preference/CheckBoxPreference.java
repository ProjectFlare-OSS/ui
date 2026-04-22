package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import com.tombayley.volumepanel.R;
import defpackage.h20;
import defpackage.ov2;
import defpackage.s03;
import defpackage.t83;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class CheckBoxPreference extends TwoStatePreference {
    public final h20 R;

    /* JADX WARN: Illegal instructions before constructor call */
    public CheckBoxPreference(Context context, AttributeSet attributeSet) {
        int iO = t83.o(context, R.attr.checkBoxPreferenceStyle, android.R.attr.checkBoxPreferenceStyle);
        super(context, attributeSet, iO, 0);
        this.R = new h20(this, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s03.b, iO, 0);
        String string = typedArrayObtainStyledAttributes.getString(5);
        this.N = string == null ? typedArrayObtainStyledAttributes.getString(0) : string;
        if (this.M) {
            q();
        }
        String string2 = typedArrayObtainStyledAttributes.getString(4);
        this.O = string2 == null ? typedArrayObtainStyledAttributes.getString(1) : string2;
        if (!this.M) {
            q();
        }
        this.Q = typedArrayObtainStyledAttributes.getBoolean(3, typedArrayObtainStyledAttributes.getBoolean(2, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final void B(View view) {
        super.B(view);
        if (((AccessibilityManager) this.a.getSystemService("accessibility")).isEnabled()) {
            N(view.findViewById(android.R.id.checkbox));
            M(view.findViewById(android.R.id.summary));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N(View view) {
        boolean z = view instanceof CompoundButton;
        if (z) {
            ((CompoundButton) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.M);
        }
        if (z) {
            ((CompoundButton) view).setOnCheckedChangeListener(this.R);
        }
    }

    @Override // androidx.preference.Preference
    public final void u(ov2 ov2Var) {
        super.u(ov2Var);
        N(ov2Var.s(android.R.id.checkbox));
        M(ov2Var.s(android.R.id.summary));
    }
}
