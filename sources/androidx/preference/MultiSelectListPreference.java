package androidx.preference;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import com.tombayley.volumepanel.R;
import defpackage.bb2;
import defpackage.s03;
import defpackage.t83;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class MultiSelectListPreference extends DialogPreference {
    public final CharSequence[] S;
    public final CharSequence[] T;
    public final HashSet U;

    /* JADX WARN: Illegal instructions before constructor call */
    public MultiSelectListPreference(Context context, AttributeSet attributeSet) {
        int iO = t83.o(context, R.attr.dialogPreferenceStyle, android.R.attr.dialogPreferenceStyle);
        super(context, attributeSet, iO);
        this.U = new HashSet();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s03.f, iO, 0);
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(2);
        this.S = textArray == null ? typedArrayObtainStyledAttributes.getTextArray(0) : textArray;
        CharSequence[] textArray2 = typedArrayObtainStyledAttributes.getTextArray(3);
        this.T = textArray2 == null ? typedArrayObtainStyledAttributes.getTextArray(1) : textArray2;
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final void A(Object obj) {
        Set<String> stringSet = (Set) obj;
        if (J()) {
            stringSet = this.b.d().getStringSet(this.k, stringSet);
        }
        L(stringSet);
    }

    public final void L(Set set) {
        HashSet hashSet = this.U;
        hashSet.clear();
        hashSet.addAll(set);
        if (J()) {
            boolean zJ = J();
            String str = this.k;
            if (!set.equals(zJ ? this.b.d().getStringSet(str, null) : null)) {
                SharedPreferences.Editor editorC = this.b.c();
                editorC.putStringSet(str, set);
                if (!this.b.a) {
                    editorC.apply();
                }
            }
        }
        q();
    }

    @Override // androidx.preference.Preference
    public final Object x(TypedArray typedArray, int i) {
        CharSequence[] textArray = typedArray.getTextArray(i);
        HashSet hashSet = new HashSet();
        for (CharSequence charSequence : textArray) {
            hashSet.add(charSequence.toString());
        }
        return hashSet;
    }

    @Override // androidx.preference.Preference
    public final void y(Parcelable parcelable) {
        if (!parcelable.getClass().equals(bb2.class)) {
            super.y(parcelable);
            return;
        }
        bb2 bb2Var = (bb2) parcelable;
        super.y(bb2Var.getSuperState());
        L(bb2Var.a);
    }

    @Override // androidx.preference.Preference
    public final Parcelable z() {
        super.z();
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.q) {
            return absSavedState;
        }
        bb2 bb2Var = new bb2();
        bb2Var.a = this.U;
        return bb2Var;
    }
}
