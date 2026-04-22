package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.AbsSavedState;
import defpackage.cd;
import defpackage.hv2;
import defpackage.s03;
import defpackage.ul3;
import defpackage.xw;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class PreferenceGroup extends Preference {
    public final ul3 M;
    public final Handler N;
    public final ArrayList O;
    public boolean P;
    public int Q;
    public boolean R;
    public int S;
    public final cd T;

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.M = new ul3(0);
        this.N = new Handler(Looper.getMainLooper());
        this.P = true;
        this.Q = 0;
        this.R = false;
        this.S = Integer.MAX_VALUE;
        this.T = new cd(20, this);
        this.O = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s03.i, i, i2);
        this.P = typedArrayObtainStyledAttributes.getBoolean(2, typedArrayObtainStyledAttributes.getBoolean(2, true));
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            int i3 = typedArrayObtainStyledAttributes.getInt(1, typedArrayObtainStyledAttributes.getInt(1, Integer.MAX_VALUE));
            if (i3 != Integer.MAX_VALUE && TextUtils.isEmpty(this.k)) {
                Log.e("PreferenceGroup", getClass().getSimpleName().concat(" should have a key defined if it contains an expandable preference"));
            }
            this.S = i3;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final Preference L(CharSequence charSequence) {
        Preference preferenceL;
        if (charSequence == null) {
            xw.l("Key cannot be null");
            return null;
        }
        if (TextUtils.equals(this.k, charSequence)) {
            return this;
        }
        int size = this.O.size();
        for (int i = 0; i < size; i++) {
            Preference preferenceM = M(i);
            if (TextUtils.equals(preferenceM.k, charSequence)) {
                return preferenceM;
            }
            if ((preferenceM instanceof PreferenceGroup) && (preferenceL = ((PreferenceGroup) preferenceM).L(charSequence)) != null) {
                return preferenceL;
            }
        }
        return null;
    }

    public final Preference M(int i) {
        return (Preference) this.O.get(i);
    }

    @Override // androidx.preference.Preference
    public final void f(Bundle bundle) {
        super.f(bundle);
        int size = this.O.size();
        for (int i = 0; i < size; i++) {
            M(i).f(bundle);
        }
    }

    @Override // androidx.preference.Preference
    public final void i(Bundle bundle) {
        super.i(bundle);
        int size = this.O.size();
        for (int i = 0; i < size; i++) {
            M(i).i(bundle);
        }
    }

    @Override // androidx.preference.Preference
    public final void r(boolean z) {
        super.r(z);
        int size = this.O.size();
        for (int i = 0; i < size; i++) {
            Preference preferenceM = M(i);
            if (preferenceM.u == z) {
                preferenceM.u = !z;
                preferenceM.r(preferenceM.I());
                preferenceM.q();
            }
        }
    }

    @Override // androidx.preference.Preference
    public void s() {
        super.s();
        this.R = true;
        int size = this.O.size();
        for (int i = 0; i < size; i++) {
            M(i).s();
        }
    }

    @Override // androidx.preference.Preference
    public void w() {
        K();
        this.R = false;
        int size = this.O.size();
        for (int i = 0; i < size; i++) {
            M(i).w();
        }
    }

    @Override // androidx.preference.Preference
    public final void y(Parcelable parcelable) {
        if (!parcelable.getClass().equals(hv2.class)) {
            super.y(parcelable);
            return;
        }
        hv2 hv2Var = (hv2) parcelable;
        this.S = hv2Var.a;
        super.y(hv2Var.getSuperState());
    }

    @Override // androidx.preference.Preference
    public final Parcelable z() {
        super.z();
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        return new hv2(this.S);
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0);
    }
}
