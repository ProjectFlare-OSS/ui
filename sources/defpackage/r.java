package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r extends gv2 implements SharedPreferences.OnSharedPreferenceChangeListener {
    public final jg d0 = as4.l(this, x33.a(uf1.class), new p(this, 0), new p(this, 1));
    public final jg e0 = as4.l(this, x33.a(s.class), new q(0, new p(this, 2)), null);
    public Preference f0;

    @Override // defpackage.gv2, defpackage.w61
    public final void F(Bundle bundle) {
        super.F(bundle);
        Context contextW = W();
        Preference preferenceC0 = c0("reset_ad_personalization");
        preferenceC0.getClass();
        this.f0 = preferenceC0;
        ((uf1) this.d0.getValue()).e().e(this, new o(new h(0, this), 0));
        PreferenceScreen preferenceScreen = (PreferenceScreen) this.W.g;
        preferenceScreen.getClass();
        z34.u(preferenceScreen, new i(0, this, contextW));
        h0();
    }

    @Override // defpackage.w61
    public final void M() {
        this.C = true;
        SharedPreferences sharedPreferencesD = this.W.d();
        sharedPreferencesD.getClass();
        sharedPreferencesD.unregisterOnSharedPreferenceChangeListener(this);
    }

    @Override // defpackage.w61
    public final void O() {
        this.C = true;
        SharedPreferences sharedPreferencesD = this.W.d();
        sharedPreferencesD.getClass();
        sharedPreferencesD.registerOnSharedPreferenceChangeListener(this);
    }

    @Override // defpackage.gv2
    public final void d0(String str) {
        f0(R.xml.pref_main_about_app, str);
        PreferenceScreen preferenceScreen = (PreferenceScreen) this.W.g;
        preferenceScreen.getClass();
        z51.C(preferenceScreen);
    }

    public final String g0(int i, String str) {
        return s82.y(v(i), " - ", str);
    }

    public final void h0() {
        Preference preference = this.f0;
        if (preference != null) {
            boolean z = false;
            if (!((uf1) this.d0.getValue()).d()) {
                SharedPreferences sharedPreferences = W().getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
                sharedPreferences.getClass();
                if (sharedPreferences.getBoolean("is_in_eea", false)) {
                    z = true;
                }
            }
            preference.H(z);
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (str != null && str.equals("is_in_eea")) {
            h0();
        }
    }
}
