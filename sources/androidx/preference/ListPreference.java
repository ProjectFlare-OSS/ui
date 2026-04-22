package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.AbsSavedState;
import com.tombayley.volumepanel.R;
import defpackage.iy1;
import defpackage.m51;
import defpackage.s03;
import defpackage.t83;
import defpackage.zu2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class ListPreference extends DialogPreference {
    public final CharSequence[] S;
    public final CharSequence[] T;
    public String U;
    public String V;
    public boolean W;

    public ListPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s03.e, i, 0);
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(2);
        this.S = textArray == null ? typedArrayObtainStyledAttributes.getTextArray(0) : textArray;
        CharSequence[] textArray2 = typedArrayObtainStyledAttributes.getTextArray(3);
        this.T = textArray2 == null ? typedArrayObtainStyledAttributes.getTextArray(1) : textArray2;
        int i2 = 7;
        if (typedArrayObtainStyledAttributes.getBoolean(4, typedArrayObtainStyledAttributes.getBoolean(4, false))) {
            if (m51.b == null) {
                m51.b = new m51(i2);
            }
            this.K = m51.b;
            q();
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, s03.g, i, 0);
        String string = typedArrayObtainStyledAttributes2.getString(33);
        this.V = string == null ? typedArrayObtainStyledAttributes2.getString(7) : string;
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // androidx.preference.Preference
    public final void A(Object obj) {
        M(m((String) obj));
    }

    @Override // androidx.preference.Preference
    public final void G(CharSequence charSequence) {
        super.G(charSequence);
        if (charSequence == null) {
            this.V = null;
        } else {
            this.V = ((String) charSequence).toString();
        }
    }

    public final int L(String str) {
        CharSequence[] charSequenceArr;
        if (str == null || (charSequenceArr = this.T) == null) {
            return -1;
        }
        for (int length = charSequenceArr.length - 1; length >= 0; length--) {
            if (TextUtils.equals(charSequenceArr[length].toString(), str)) {
                return length;
            }
        }
        return -1;
    }

    public final void M(String str) {
        boolean zEquals = TextUtils.equals(this.U, str);
        if (zEquals && this.W) {
            return;
        }
        this.U = str;
        this.W = true;
        E(str);
        if (zEquals) {
            return;
        }
        q();
    }

    @Override // androidx.preference.Preference
    public final CharSequence o() {
        CharSequence[] charSequenceArr;
        zu2 zu2Var = this.K;
        if (zu2Var != null) {
            return zu2Var.d(this);
        }
        int iL = L(this.U);
        CharSequence charSequence = (iL < 0 || (charSequenceArr = this.S) == null) ? null : charSequenceArr[iL];
        CharSequence charSequenceO = super.o();
        String str = this.V;
        if (str != null) {
            if (charSequence == null) {
                charSequence = "";
            }
            String str2 = String.format(str, charSequence);
            if (!TextUtils.equals(str2, charSequenceO)) {
                Log.w("ListPreference", "Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.");
                return str2;
            }
        }
        return charSequenceO;
    }

    @Override // androidx.preference.Preference
    public final Object x(TypedArray typedArray, int i) {
        return typedArray.getString(i);
    }

    @Override // androidx.preference.Preference
    public final void y(Parcelable parcelable) {
        if (!parcelable.getClass().equals(iy1.class)) {
            super.y(parcelable);
            return;
        }
        iy1 iy1Var = (iy1) parcelable;
        super.y(iy1Var.getSuperState());
        M(iy1Var.a);
    }

    @Override // androidx.preference.Preference
    public final Parcelable z() {
        super.z();
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.q) {
            return absSavedState;
        }
        iy1 iy1Var = new iy1();
        iy1Var.a = this.U;
        return iy1Var;
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, t83.o(context, R.attr.dialogPreferenceStyle, android.R.attr.dialogPreferenceStyle));
    }
}
