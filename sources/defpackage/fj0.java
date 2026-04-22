package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tombayley.preferences.AdvancedSeekBarPreference;
import com.tombayley.preferences.IconPreference;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.modules.preferences.SingleAdPreference;
import com.tombayley.volumepanel.app.ui.modules.preferences.ToggleButtonPreference;
import com.tombayley.volumepanel.app.ui.preferences.CustomSwitchPreference;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fj0 extends gv2 implements SharedPreferences.OnSharedPreferenceChangeListener, fw2, mh1 {
    public boolean e0;
    public final jg d0 = as4.l(this, x33.a(ws3.class), new ej0(this, 0), new ej0(this, 1));
    public final ArrayList f0 = new ArrayList();

    public static final void g0(fj0 fj0Var, ji0 ji0Var, String str, String str2, Context context) {
        if (um1.d(str, context.getString(R.string.key_custom_style_icon_style_brightness))) {
            ji0Var.p0(str2);
            return;
        }
        if (um1.d(str, context.getString(R.string.key_custom_style_icon_style_media))) {
            ji0Var.r0(str2);
            return;
        }
        if (um1.d(str, context.getString(R.string.key_custom_style_icon_style_ring))) {
            ji0Var.t0(str2);
            return;
        }
        if (um1.d(str, context.getString(R.string.key_custom_style_icon_style_alarm))) {
            ji0Var.o0(str2);
            return;
        }
        if (um1.d(str, context.getString(R.string.key_custom_style_icon_style_voice_call))) {
            ji0Var.v0(str2);
            return;
        }
        if (um1.d(str, context.getString(R.string.key_custom_style_icon_style_notification))) {
            ji0Var.s0(str2);
            return;
        }
        if (um1.d(str, context.getString(R.string.key_custom_style_icon_style_cast))) {
            ji0Var.q0(str2);
        } else if (um1.d(str, context.getString(R.string.key_custom_style_icon_style_voice_call_bt))) {
            ji0Var.w0(str2);
        } else if (um1.d(str, context.getString(R.string.key_custom_style_icon_style_system))) {
            ji0Var.u0(str2);
        }
    }

    @Override // defpackage.gv2, defpackage.w61
    public final void F(Bundle bundle) {
        super.F(bundle);
        ((ws3) this.d0.getValue()).i().e(this, new o(new h(8, this), 5));
    }

    @Override // defpackage.w61
    public final void M() {
        this.C = true;
        j();
    }

    @Override // defpackage.w61
    public final void O() {
        this.C = true;
        b();
    }

    @Override // defpackage.fw2
    public final void b() {
        this.e0 = true;
        SharedPreferences sharedPreferencesD = this.W.d();
        sharedPreferencesD.getClass();
        sharedPreferencesD.registerOnSharedPreferenceChangeListener(this);
    }

    @Override // defpackage.mh1
    public final void d(ji0 ji0Var) {
        ji0Var.getClass();
        boolean z = this.e0;
        j();
        Preference preferenceC0 = c0(v(R.string.key_custom_style_wrapper_thickness));
        preferenceC0.getClass();
        ((AdvancedSeekBarPreference) preferenceC0).N(ji0Var.c0(), true);
        Preference preferenceC02 = c0(v(R.string.key_custom_style_wrapper_spacing));
        preferenceC02.getClass();
        ((AdvancedSeekBarPreference) preferenceC02).N(ji0Var.b0(), true);
        Preference preferenceC03 = c0(v(R.string.key_custom_style_accent_icons));
        preferenceC03.getClass();
        ((CustomSwitchPreference) preferenceC03).L(ji0Var.U());
        Preference preferenceC04 = c0(v(R.string.key_custom_style_expand_btn_position));
        preferenceC04.getClass();
        ToggleButtonPreference toggleButtonPreference = (ToggleButtonPreference) preferenceC04;
        String strK = ji0Var.k();
        strK.getClass();
        toggleButtonPreference.S = strK;
        toggleButtonPreference.E(strK);
        toggleButtonPreference.N(strK);
        ArrayList arrayList = this.f0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            h0((IconPreference) obj, ji0Var);
        }
        if (z) {
            b();
        }
    }

    @Override // defpackage.gv2
    public final void d0(String str) throws Exception {
        f0(R.xml.pref_custom_wrapper, str);
        PreferenceScreen preferenceScreen = (PreferenceScreen) this.W.g;
        preferenceScreen.getClass();
        z51.C(preferenceScreen);
        StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) V();
        Preference preferenceC0 = c0(v(R.string.key_custom_style_wrapper_items));
        preferenceC0.getClass();
        preferenceC0.e = new hh0(styleCreatorActivity, 5);
        Preference preferenceC02 = c0(v(R.string.key_custom_style_wrapper_thickness));
        preferenceC02.getClass();
        q74.R(styleCreatorActivity, preferenceC02, new rh0(styleCreatorActivity, 2));
        Preference preferenceC03 = c0(v(R.string.key_custom_style_wrapper_spacing));
        preferenceC03.getClass();
        q74.R(styleCreatorActivity, preferenceC03, new rh0(styleCreatorActivity, 3));
        String[] strArr = {styleCreatorActivity.getString(R.string.key_custom_style_icon_style_brightness), styleCreatorActivity.getString(R.string.key_custom_style_icon_style_media), styleCreatorActivity.getString(R.string.key_custom_style_icon_style_ring), styleCreatorActivity.getString(R.string.key_custom_style_icon_style_alarm), styleCreatorActivity.getString(R.string.key_custom_style_icon_style_voice_call), styleCreatorActivity.getString(R.string.key_custom_style_icon_style_notification), styleCreatorActivity.getString(R.string.key_custom_style_icon_style_cast), styleCreatorActivity.getString(R.string.key_custom_style_icon_style_voice_call_bt), styleCreatorActivity.getString(R.string.key_custom_style_icon_style_system)};
        Preference preferenceC04 = c0("custom_style_icons_global_style");
        preferenceC04.getClass();
        preferenceC04.e = new j(styleCreatorActivity, strArr, this, 6);
        for (int i = 0; i < 9; i++) {
            Preference preferenceC05 = c0(strArr[i]);
            preferenceC05.getClass();
            IconPreference iconPreference = (IconPreference) preferenceC05;
            this.f0.add(iconPreference);
            iconPreference.e = new j(styleCreatorActivity, iconPreference, this, 7);
        }
        d(styleCreatorActivity.x());
        SingleAdPreference singleAdPreference = (SingleAdPreference) c0("ad");
        if (singleAdPreference != null) {
            ((ws3) this.d0.getValue()).g.l(singleAdPreference);
        }
        PreferenceScreen preferenceScreen2 = (PreferenceScreen) this.W.g;
        preferenceScreen2.getClass();
        ju0.d(preferenceScreen2, ((ts3) X()).X);
    }

    public final void h0(IconPreference iconPreference, ji0 ji0Var) {
        String strS;
        Integer numValueOf;
        Context contextW = W();
        String str = iconPreference.k;
        str.getClass();
        if (str.equals(contextW.getString(R.string.key_custom_style_icon_style_brightness))) {
            strS = ji0Var.n();
            strS.getClass();
        } else if (str.equals(contextW.getString(R.string.key_custom_style_icon_style_media))) {
            strS = ji0Var.p();
            strS.getClass();
        } else if (str.equals(contextW.getString(R.string.key_custom_style_icon_style_ring))) {
            strS = ji0Var.r();
            strS.getClass();
        } else if (str.equals(contextW.getString(R.string.key_custom_style_icon_style_alarm))) {
            strS = ji0Var.m();
            strS.getClass();
        } else if (str.equals(contextW.getString(R.string.key_custom_style_icon_style_voice_call))) {
            strS = ji0Var.t();
            strS.getClass();
        } else if (str.equals(contextW.getString(R.string.key_custom_style_icon_style_voice_call_bt))) {
            strS = ji0Var.u();
            strS.getClass();
        } else if (str.equals(contextW.getString(R.string.key_custom_style_icon_style_notification))) {
            strS = ji0Var.q();
            strS.getClass();
        } else if (str.equals(contextW.getString(R.string.key_custom_style_icon_style_cast))) {
            strS = ji0Var.o();
            strS.getClass();
        } else if (str.equals(contextW.getString(R.string.key_custom_style_icon_style_system))) {
            strS = ji0Var.s();
            strS.getClass();
        } else {
            RuntimeException runtimeException = new RuntimeException("Unexpected icon style type key: ".concat(str));
            Log.e("VolumeStyles", "", runtimeException);
            FirebaseCrashlytics.getInstance().recordException(runtimeException);
            strS = null;
        }
        if (strS == null) {
            return;
        }
        ut3 ut3Var = xt3.a;
        sh1 sh1VarL = xt3.l(xt3.x(strS));
        if (um1.d(str, contextW.getString(R.string.key_custom_style_icon_style_brightness))) {
            numValueOf = Integer.valueOf(sh1VarL.h(100));
        } else if (um1.d(str, contextW.getString(R.string.key_custom_style_icon_style_media))) {
            numValueOf = Integer.valueOf(sh1VarL.v(100));
        } else if (um1.d(str, contextW.getString(R.string.key_custom_style_icon_style_ring))) {
            numValueOf = Integer.valueOf(sh1VarL.f(100));
        } else if (um1.d(str, contextW.getString(R.string.key_custom_style_icon_style_alarm))) {
            numValueOf = Integer.valueOf(sh1VarL.t(100));
        } else if (um1.d(str, contextW.getString(R.string.key_custom_style_icon_style_voice_call))) {
            numValueOf = Integer.valueOf(sh1VarL.e());
        } else if (um1.d(str, contextW.getString(R.string.key_custom_style_icon_style_voice_call_bt))) {
            numValueOf = Integer.valueOf(sh1VarL.w());
        } else if (um1.d(str, contextW.getString(R.string.key_custom_style_icon_style_notification))) {
            numValueOf = Integer.valueOf(sh1VarL.r(100));
        } else if (um1.d(str, contextW.getString(R.string.key_custom_style_icon_style_cast))) {
            numValueOf = Integer.valueOf(sh1VarL.p(100));
        } else if (um1.d(str, contextW.getString(R.string.key_custom_style_icon_style_system))) {
            numValueOf = Integer.valueOf(sh1VarL.k(100));
        } else {
            RuntimeException runtimeException2 = new RuntimeException(s82.p("Unexpected icon style type key: ", str));
            Log.e("VolumeStyles", "", runtimeException2);
            FirebaseCrashlytics.getInstance().recordException(runtimeException2);
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            if (iIntValue == 0) {
                iconPreference.N = null;
                AppCompatImageView appCompatImageView = iconPreference.M;
                if (appCompatImageView != null) {
                    appCompatImageView.setImageDrawable(null);
                    return;
                }
                return;
            }
            Drawable drawable = iconPreference.a.getDrawable(iIntValue);
            iconPreference.N = drawable;
            AppCompatImageView appCompatImageView2 = iconPreference.M;
            if (appCompatImageView2 != null) {
                appCompatImageView2.setImageDrawable(drawable);
            }
        }
    }

    @Override // defpackage.fw2
    public final void j() {
        this.e0 = false;
        SharedPreferences sharedPreferencesD = this.W.d();
        sharedPreferencesD.getClass();
        sharedPreferencesD.unregisterOnSharedPreferenceChangeListener(this);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        sharedPreferences.getClass();
        StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) V();
        int i = 4;
        if (um1.d(str, v(R.string.key_custom_style_expand_btn_position))) {
            SharedPreferences sharedPreferences2 = styleCreatorActivity.getSharedPreferences(lv2.b(styleCreatorActivity), 0);
            sharedPreferences2.getClass();
            String string = sharedPreferences2.getString(styleCreatorActivity.getString(R.string.key_custom_style_expand_btn_position), styleCreatorActivity.getResources().getString(R.string.default_custom_style_expand_btn_position));
            string.getClass();
            gh0 gh0Var = new gh0(string, i);
            int i2 = StyleCreatorActivity.P;
            styleCreatorActivity.w(gh0Var, true);
            return;
        }
        if (um1.d(str, v(R.string.key_custom_style_accent_icons))) {
            SharedPreferences sharedPreferences3 = styleCreatorActivity.getSharedPreferences(lv2.b(styleCreatorActivity), 0);
            sharedPreferences3.getClass();
            b60 b60Var = new b60(i, sharedPreferences3.getBoolean(styleCreatorActivity.getString(R.string.key_custom_style_accent_icons), styleCreatorActivity.getResources().getBoolean(R.bool.default_custom_style_accent_icons)));
            int i3 = StyleCreatorActivity.P;
            styleCreatorActivity.w(b60Var, true);
        }
    }
}
