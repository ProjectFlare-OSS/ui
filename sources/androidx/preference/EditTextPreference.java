package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import com.tombayley.volumepanel.R;
import defpackage.ku0;
import defpackage.s03;
import defpackage.t83;
import defpackage.ul5;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class EditTextPreference extends DialogPreference {
    public String S;

    /* JADX WARN: Illegal instructions before constructor call */
    public EditTextPreference(Context context, AttributeSet attributeSet) {
        int iO = t83.o(context, R.attr.editTextPreferenceStyle, android.R.attr.editTextPreferenceStyle);
        super(context, attributeSet, iO);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s03.d, iO, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(0, typedArrayObtainStyledAttributes.getBoolean(0, false))) {
            if (ul5.l == null) {
                ul5.l = new ul5(24);
            }
            this.K = ul5.l;
            q();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final void A(Object obj) {
        L(m((String) obj));
    }

    @Override // androidx.preference.Preference
    public final boolean I() {
        return TextUtils.isEmpty(this.S) || super.I();
    }

    public final void L(String str) {
        boolean zI = I();
        this.S = str;
        E(str);
        boolean zI2 = I();
        if (zI2 != zI) {
            r(zI2);
        }
        q();
    }

    @Override // androidx.preference.Preference
    public final Object x(TypedArray typedArray, int i) {
        return typedArray.getString(i);
    }

    @Override // androidx.preference.Preference
    public final void y(Parcelable parcelable) {
        if (!parcelable.getClass().equals(ku0.class)) {
            super.y(parcelable);
            return;
        }
        ku0 ku0Var = (ku0) parcelable;
        super.y(ku0Var.getSuperState());
        L(ku0Var.a);
    }

    @Override // androidx.preference.Preference
    public final Parcelable z() {
        super.z();
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.q) {
            return absSavedState;
        }
        ku0 ku0Var = new ku0();
        ku0Var.a = this.S;
        return ku0Var;
    }
}
