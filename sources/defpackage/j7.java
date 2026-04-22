package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import com.tombayley.volumepanel.service.MyAccessibilityService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j7 extends gv2 implements SharedPreferences.OnSharedPreferenceChangeListener, fw2 {
    public final jg d0 = as4.l(this, x33.a(uf1.class), new i7(this, 0), new i7(this, 1));
    public ly2 e0;

    @Override // defpackage.gv2, defpackage.w61
    public final void F(Bundle bundle) {
        super.F(bundle);
        Context contextW = W();
        ((uf1) this.d0.getValue()).e().e(this, new o(new h(4, this), 2));
        Preference preferenceC0 = c0(v(R.string.key_reset_to_default));
        preferenceC0.getClass();
        int i = 0;
        preferenceC0.e = new g7(i, this);
        Preference preferenceC02 = c0("backup_restore");
        preferenceC02.getClass();
        preferenceC02.e = new h7(i, this, contextW);
    }

    @Override // defpackage.w61
    public final void M() {
        this.C = true;
        j();
    }

    @Override // defpackage.w61
    public final void N(int i, String[] strArr, int[] iArr) {
        ly2 ly2Var;
        strArr.getClass();
        if (i != 2 || (ly2Var = this.e0) == null) {
            return;
        }
        ly2Var.t((MainActivity) V());
    }

    @Override // defpackage.w61
    public final void O() {
        this.C = true;
        b();
    }

    @Override // defpackage.fw2
    public final void b() {
        SharedPreferences sharedPreferencesD = this.W.d();
        sharedPreferencesD.getClass();
        sharedPreferencesD.registerOnSharedPreferenceChangeListener(this);
    }

    @Override // defpackage.gv2
    public final void d0(String str) {
        f0(R.xml.pref_main_advanced, str);
        PreferenceScreen preferenceScreen = (PreferenceScreen) this.W.g;
        preferenceScreen.getClass();
        z51.C(preferenceScreen);
    }

    @Override // defpackage.fw2
    public final void j() {
        SharedPreferences sharedPreferencesD = this.W.d();
        sharedPreferencesD.getClass();
        sharedPreferencesD.unregisterOnSharedPreferenceChangeListener(this);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        MyAccessibilityService myAccessibilityService;
        or1 or1Var;
        or1 or1Var2;
        or1 or1Var3;
        sharedPreferences.getClass();
        if (q() == null) {
            return;
        }
        Context contextW = W();
        if (um1.d(str, v(R.string.key_volume_key_repeat_delay))) {
            MyAccessibilityService myAccessibilityService2 = MyAccessibilityService.z;
            if (myAccessibilityService2 == null || (or1Var3 = myAccessibilityService2.s) == null) {
                return;
            }
            or1Var3.c = rj2.w(contextW);
            return;
        }
        if (um1.d(str, v(R.string.key_volume_key_initial_delay))) {
            MyAccessibilityService myAccessibilityService3 = MyAccessibilityService.z;
            if (myAccessibilityService3 == null || (or1Var2 = myAccessibilityService3.s) == null) {
                return;
            }
            or1Var2.d = rj2.v(contextW);
            return;
        }
        if (um1.d(str, v(R.string.key_allow_changing_auto_brightness))) {
            ww wwVar = ww.g;
            if (wwVar != null) {
                wwVar.b = nm4.o(contextW, R.bool.default_allow_changing_auto_brightness, s82.m(contextW, 0), contextW.getString(R.string.key_allow_changing_auto_brightness));
                return;
            }
            return;
        }
        if (um1.d(str, v(R.string.key_dim_background))) {
            eo2 eo2Var = eo2.O;
            if (eo2Var != null) {
                boolean zO = nm4.o(contextW, R.bool.default_dim_background, s82.m(contextW, 0), contextW.getString(R.string.key_dim_background));
                eo2Var.t = zO;
                zp zpVar = eo2Var.j;
                if (zO) {
                    zpVar.h = eo2Var.s;
                    return;
                } else {
                    zpVar.h = 0;
                    return;
                }
            }
            return;
        }
        if (um1.d(str, v(R.string.key_change_volume_on_first_click))) {
            MyAccessibilityService myAccessibilityService4 = MyAccessibilityService.z;
            if (myAccessibilityService4 != null) {
                myAccessibilityService4.m = nm4.o(contextW, R.bool.default_change_volume_on_first_click, s82.m(contextW, 0), contextW.getString(R.string.key_change_volume_on_first_click));
                return;
            }
            return;
        }
        if (!um1.d(str, v(R.string.key_sound_on_volume_change))) {
            if (!um1.d(str, v(R.string.key_hide_panel_taking_screenshot)) || (myAccessibilityService = MyAccessibilityService.z) == null || (or1Var = myAccessibilityService.s) == null) {
                return;
            }
            or1Var.b = nm4.o(contextW, R.bool.default_hide_panel_taking_screenshot, s82.m(contextW, 0), contextW.getString(R.string.key_hide_panel_taking_screenshot));
            return;
        }
        MyAccessibilityService myAccessibilityService5 = MyAccessibilityService.z;
        if (myAccessibilityService5 != null) {
            boolean zO2 = nm4.o(contextW, R.bool.default_sound_on_volume_change, s82.m(contextW, 0), contextW.getString(R.string.key_sound_on_volume_change));
            kv kvVar = myAccessibilityService5.a;
            kvVar.c = zO2;
            if (zO2) {
                return;
            }
            mk5.T((ce0) kvVar.d, null, new b0(kvVar, null, 8), 3);
        }
    }
}
