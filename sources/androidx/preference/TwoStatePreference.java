package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import defpackage.w34;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class TwoStatePreference extends Preference {
    public boolean M;
    public CharSequence N;
    public CharSequence O;
    public boolean P;
    public boolean Q;

    public TwoStatePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
    }

    @Override // androidx.preference.Preference
    public final void A(Object obj) {
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        L(k(((Boolean) obj).booleanValue()));
    }

    @Override // androidx.preference.Preference
    public final boolean I() {
        boolean z = this.Q;
        boolean z2 = this.M;
        if (!z) {
            z2 = !z2;
        }
        return z2 || super.I();
    }

    public final void L(boolean z) {
        boolean z2 = this.M != z;
        if (z2 || !this.P) {
            this.M = z;
            this.P = true;
            C(z);
            if (z2) {
                r(I());
                q();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void M(android.view.View r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof android.widget.TextView
            if (r0 != 0) goto L5
            goto L4c
        L5:
            android.widget.TextView r4 = (android.widget.TextView) r4
            boolean r0 = r3.M
            r1 = 0
            if (r0 == 0) goto L1b
            java.lang.CharSequence r0 = r3.N
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L1b
            java.lang.CharSequence r0 = r3.N
            r4.setText(r0)
        L19:
            r0 = r1
            goto L2e
        L1b:
            boolean r0 = r3.M
            if (r0 != 0) goto L2d
            java.lang.CharSequence r0 = r3.O
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L2d
            java.lang.CharSequence r0 = r3.O
            r4.setText(r0)
            goto L19
        L2d:
            r0 = 1
        L2e:
            if (r0 == 0) goto L3e
            java.lang.CharSequence r3 = r3.o()
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            if (r2 != 0) goto L3e
            r4.setText(r3)
            r0 = r1
        L3e:
            if (r0 != 0) goto L41
            goto L43
        L41:
            r1 = 8
        L43:
            int r3 = r4.getVisibility()
            if (r1 == r3) goto L4c
            r4.setVisibility(r1)
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.preference.TwoStatePreference.M(android.view.View):void");
    }

    @Override // androidx.preference.Preference
    public final void v() {
        L(!this.M);
    }

    @Override // androidx.preference.Preference
    public final Object x(TypedArray typedArray, int i) {
        return Boolean.valueOf(typedArray.getBoolean(i, false));
    }

    @Override // androidx.preference.Preference
    public final void y(Parcelable parcelable) {
        if (!parcelable.getClass().equals(w34.class)) {
            super.y(parcelable);
            return;
        }
        w34 w34Var = (w34) parcelable;
        super.y(w34Var.getSuperState());
        L(w34Var.a);
    }

    @Override // androidx.preference.Preference
    public final Parcelable z() {
        super.z();
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.q) {
            return absSavedState;
        }
        w34 w34Var = new w34();
        w34Var.a = this.M;
        return w34Var;
    }
}
