package com.tombayley.volumepanel.app.ui.modules.preferences;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import com.tombayley.volumepanel.R;
import defpackage.ki4;
import defpackage.l03;
import defpackage.um1;
import defpackage.y60;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ColorsPreferenceGroup extends PreferenceCategory implements SharedPreferences.OnSharedPreferenceChangeListener {
    public String U;
    public String V;
    public String W;
    public String X;
    public boolean Y;
    public ColorOptionsPreference Z;
    public Preference a0;
    public Preference b0;
    public Preference c0;
    public y60 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorsPreferenceGroup(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0);
        context.getClass();
        N(context, attributeSet);
    }

    public final void N(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l03.b);
        typedArrayObtainStyledAttributes.getClass();
        String string = typedArrayObtainStyledAttributes.getString(3);
        string.getClass();
        this.U = string;
        String string2 = typedArrayObtainStyledAttributes.getString(0);
        string2.getClass();
        this.V = string2;
        String string3 = typedArrayObtainStyledAttributes.getString(1);
        string3.getClass();
        this.W = string3;
        String string4 = typedArrayObtainStyledAttributes.getString(2);
        string4.getClass();
        this.X = string4;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void O() {
        this.Y = true;
        String str = this.U;
        if (str == null) {
            um1.w("keyColorType");
            throw null;
        }
        Preference preferenceL = L(str);
        preferenceL.getClass();
        this.Z = (ColorOptionsPreference) preferenceL;
        String str2 = this.V;
        if (str2 == null) {
            um1.w("keyAccentColor");
            throw null;
        }
        Preference preferenceL2 = L(str2);
        preferenceL2.getClass();
        this.a0 = preferenceL2;
        String str3 = this.W;
        if (str3 == null) {
            um1.w("keyAccentGradientColors");
            throw null;
        }
        Preference preferenceL3 = L(str3);
        preferenceL3.getClass();
        this.b0 = preferenceL3;
        String str4 = this.X;
        if (str4 == null) {
            um1.w("keyAccentGradientType");
            throw null;
        }
        Preference preferenceL4 = L(str4);
        preferenceL4.getClass();
        this.c0 = preferenceL4;
    }

    public final void P() {
        String string;
        if (!this.Y) {
            O();
        }
        y60 y60Var = this.d0;
        if (y60Var == null) {
            um1.w("callback");
            throw null;
        }
        boolean zF = y60Var.f();
        Preference preference = this.c0;
        preference.getClass();
        if (preference.o != zF) {
            preference.o = zF;
            preference.r(preference.I());
            preference.q();
        }
        Preference preference2 = this.c0;
        Context context = this.a;
        if (!zF) {
            preference2.getClass();
            preference2.G(context.getString(R.string.not_compatible));
            return;
        }
        preference2.getClass();
        context.getClass();
        y60 y60Var2 = this.d0;
        if (y60Var2 == null) {
            um1.w("callback");
            throw null;
        }
        int iOrdinal = y60Var2.i().ordinal();
        if (iOrdinal == 0) {
            string = context.getString(R.string.accent_gradient_type_none);
            string.getClass();
        } else if (iOrdinal == 1) {
            string = context.getString(R.string.accent_gradient_type_reflect);
            string.getClass();
        } else if (iOrdinal != 2) {
            ki4.a();
            return;
        } else {
            string = context.getString(R.string.accent_gradient_type_pulse);
            string.getClass();
        }
        preference2.G(string);
    }

    public final void Q() {
        if (!this.Y) {
            O();
        }
        SharedPreferences sharedPreferencesN = n();
        sharedPreferencesN.getClass();
        ColorOptionsPreference colorOptionsPreference = this.Z;
        colorOptionsPreference.getClass();
        String string = sharedPreferencesN.getString(colorOptionsPreference.k, "");
        y60 y60Var = this.d0;
        if (y60Var == null) {
            um1.w("callback");
            throw null;
        }
        boolean zC = y60Var.c();
        ColorOptionsPreference colorOptionsPreference2 = this.Z;
        colorOptionsPreference2.getClass();
        colorOptionsPreference2.H(zC);
        if (!zC) {
            Preference preference = this.a0;
            preference.getClass();
            preference.H(true);
            Preference preference2 = this.b0;
            preference2.getClass();
            preference2.H(false);
            Preference preference3 = this.c0;
            preference3.getClass();
            preference3.H(false);
            return;
        }
        boolean zD = um1.d(string, "gradient");
        Preference preference4 = this.a0;
        if (!zD) {
            preference4.getClass();
            preference4.H(true);
            Preference preference5 = this.b0;
            preference5.getClass();
            preference5.H(false);
            Preference preference6 = this.c0;
            preference6.getClass();
            preference6.H(false);
            return;
        }
        preference4.getClass();
        preference4.H(false);
        Preference preference7 = this.b0;
        preference7.getClass();
        preference7.H(true);
        Preference preference8 = this.c0;
        preference8.getClass();
        preference8.H(true);
        P();
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        sharedPreferences.getClass();
        String str2 = this.U;
        if (str2 == null) {
            um1.w("keyColorType");
            throw null;
        }
        if (um1.d(str, str2)) {
            Q();
        }
    }

    @Override // androidx.preference.PreferenceGroup, androidx.preference.Preference
    public final void s() {
        super.s();
        SharedPreferences sharedPreferencesD = this.b.d();
        sharedPreferencesD.getClass();
        sharedPreferencesD.registerOnSharedPreferenceChangeListener(this);
        Q();
    }

    @Override // androidx.preference.PreferenceGroup, androidx.preference.Preference
    public final void w() {
        super.w();
        SharedPreferences sharedPreferencesD = this.b.d();
        sharedPreferencesD.getClass();
        sharedPreferencesD.unregisterOnSharedPreferenceChangeListener(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorsPreferenceGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        N(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorsPreferenceGroup(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        context.getClass();
        N(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorsPreferenceGroup(Context context) {
        super(context, null);
        context.getClass();
        N(context, null);
    }
}
