package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import com.jaredrummler.android.colorpicker.ColorPreferenceCompat;
import com.tombayley.preferences.AdvancedSeekBarLayout;
import com.tombayley.preferences.AdvancedSeekBarPreference;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.modules.preferences.MultiColorListPreference;
import com.tombayley.volumepanel.app.ui.modules.preferences.SingleAdPreference;
import com.tombayley.volumepanel.app.ui.modules.preferences.ToggleButtonDirectionPreference;
import com.tombayley.volumepanel.app.ui.preferences.CustomSwitchPreference;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nh0 extends gv2 implements SharedPreferences.OnSharedPreferenceChangeListener, fw2, p60, mh1 {
    public final jg d0 = as4.l(this, x33.a(ws3.class), new mh0(this, 0), new mh0(this, 1));
    public boolean e0;
    public MultiColorListPreference f0;
    public ToggleButtonDirectionPreference g0;
    public o14 h0;

    @Override // defpackage.gv2, defpackage.w61
    public final void F(Bundle bundle) {
        super.F(bundle);
        ((ws3) this.d0.getValue()).i().e(this, new o(new h(5, this), 3));
    }

    @Override // defpackage.w61
    public final void H() {
        this.C = true;
        this.h0 = null;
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
        StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) V();
        boolean z = this.e0;
        j();
        Preference preferenceC0 = c0(v(R.string.key_custom_style_background_color));
        preferenceC0.getClass();
        ((ColorPreferenceCompat) preferenceC0).M(ji0Var.h());
        MultiColorListPreference multiColorListPreference = this.f0;
        multiColorListPreference.getClass();
        int[] iArrX = ji0Var.x();
        iArrX.getClass();
        multiColorListPreference.N(new ArrayList(bm.o0(iArrX)), false);
        Preference preferenceC02 = c0(v(R.string.key_custom_style_wrappers_layout_type));
        preferenceC02.getClass();
        ((CustomSwitchPreference) preferenceC02).L(ji0Var.k1(styleCreatorActivity) == ii0.b);
        ToggleButtonDirectionPreference toggleButtonDirectionPreference = this.g0;
        toggleButtonDirectionPreference.getClass();
        String strZ = ji0Var.z();
        strZ.getClass();
        toggleButtonDirectionPreference.S = strZ;
        toggleButtonDirectionPreference.E(strZ);
        toggleButtonDirectionPreference.N(strZ);
        int i = ji0Var.i();
        Preference preferenceC03 = c0(v(R.string.key_custom_style_panel_corner_radius));
        preferenceC03.getClass();
        ((AdvancedSeekBarPreference) preferenceC03).N(i, true);
        h0();
        if (z) {
            b();
        }
    }

    @Override // defpackage.gv2
    public final void d0(String str) throws Exception {
        f0(R.xml.pref_custom_panel, str);
        PreferenceScreen preferenceScreen = (PreferenceScreen) this.W.g;
        preferenceScreen.getClass();
        z51.C(preferenceScreen);
        StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) V();
        Preference preferenceC0 = c0(v(R.string.key_custom_style_panel_outline));
        preferenceC0.getClass();
        this.f0 = (MultiColorListPreference) preferenceC0;
        Preference preferenceC02 = c0(v(R.string.key_custom_style_panel_position));
        preferenceC02.getClass();
        this.g0 = (ToggleButtonDirectionPreference) preferenceC02;
        Preference preferenceC03 = c0("custom_style_panel_outline_settings");
        preferenceC03.getClass();
        int i = 0;
        preferenceC03.e = new hh0(styleCreatorActivity, i);
        Preference preferenceC04 = c0(v(R.string.key_custom_style_panel_corner_radius));
        preferenceC04.getClass();
        ih0 ih0Var = new ih0(styleCreatorActivity, this, i);
        if (!(preferenceC04 instanceof AdvancedSeekBarPreference)) {
            throw new Exception("Unexpected preference");
        }
        AdvancedSeekBarPreference advancedSeekBarPreference = (AdvancedSeekBarPreference) preferenceC04;
        advancedSeekBarPreference.N = new xg0(18, styleCreatorActivity, ih0Var);
        te2 te2Var = new te2(23, ih0Var);
        advancedSeekBarPreference.O = te2Var;
        AdvancedSeekBarLayout advancedSeekBarLayout = advancedSeekBarPreference.M;
        if (advancedSeekBarLayout != null) {
            advancedSeekBarLayout.setAdjustClickListener(te2Var);
        }
        d(styleCreatorActivity.x());
        SingleAdPreference singleAdPreference = (SingleAdPreference) c0("ad");
        if (singleAdPreference != null) {
            ((ws3) this.d0.getValue()).h.l(singleAdPreference);
        }
        Preference preferenceC05 = c0(v(R.string.key_custom_style_screen_animation));
        preferenceC05.getClass();
        preferenceC05.e = new h7(10, this, styleCreatorActivity);
        StyleCreatorActivity styleCreatorActivity2 = (StyleCreatorActivity) V();
        PreferenceScreen preferenceScreen2 = (PreferenceScreen) this.W.g;
        preferenceScreen2.getClass();
        ju0.d(preferenceScreen2, ((ts3) X()).X);
        MultiColorListPreference multiColorListPreference = this.f0;
        multiColorListPreference.getClass();
        multiColorListPreference.T = new xg0(1, this, styleCreatorActivity2);
    }

    @Override // defpackage.p60
    public final void g(int i) {
    }

    public final void g0() {
        StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) V();
        SharedPreferences sharedPreferences = styleCreatorActivity.getSharedPreferences(lv2.b(styleCreatorActivity), 0);
        sharedPreferences.getClass();
        String string = sharedPreferences.getString(styleCreatorActivity.getString(R.string.key_custom_style_panel_position), styleCreatorActivity.getString(R.string.default_custom_style_panel_position));
        string.getClass();
        ph0 ph0Var = new ph0(string, styleCreatorActivity, this, 2);
        int i = StyleCreatorActivity.P;
        styleCreatorActivity.w(ph0Var, true);
        w61 w61VarL = ei4.l(X(), ai0.class);
        w61VarL.getClass();
        ((ai0) w61VarL).h0(styleCreatorActivity.x());
        styleCreatorActivity.J();
    }

    @Override // defpackage.p60
    public final void h(int i, int i2) {
        MultiColorListPreference multiColorListPreference = this.f0;
        multiColorListPreference.getClass();
        multiColorListPreference.h(i2, i);
    }

    public final void h0() {
        StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) o();
        if (styleCreatorActivity == null) {
            return;
        }
        ji0 ji0VarX = styleCreatorActivity.x();
        int iOrdinal = ji0VarX.j1(styleCreatorActivity).ordinal();
        if (iOrdinal != 2 && iOrdinal != 3 && iOrdinal != 4) {
            ToggleButtonDirectionPreference toggleButtonDirectionPreference = this.g0;
            toggleButtonDirectionPreference.getClass();
            toggleButtonDirectionPreference.O(st3.c);
            return;
        }
        ToggleButtonDirectionPreference toggleButtonDirectionPreference2 = this.g0;
        toggleButtonDirectionPreference2.getClass();
        toggleButtonDirectionPreference2.O(st3.b);
        sn2 sn2VarF0 = ji0VarX.f0(styleCreatorActivity);
        if (sn2VarF0 == sn2.a || sn2VarF0 == sn2.b) {
            return;
        }
        ToggleButtonDirectionPreference toggleButtonDirectionPreference3 = this.g0;
        toggleButtonDirectionPreference3.getClass();
        String strV = v(R.string.default_custom_style_panel_position);
        strV.getClass();
        toggleButtonDirectionPreference3.S = strV;
        toggleButtonDirectionPreference3.E(strV);
        toggleButtonDirectionPreference3.N(strV);
        g0();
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
        String string;
        StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) V();
        int i = 1;
        int i2 = 0;
        if (um1.d(str, v(R.string.key_custom_style_background_color))) {
            SharedPreferences sharedPreferences2 = styleCreatorActivity.getSharedPreferences(lv2.b(styleCreatorActivity), 0);
            sharedPreferences2.getClass();
            z50 z50Var = new z50(sharedPreferences2.getInt(styleCreatorActivity.getString(R.string.key_custom_style_background_color), styleCreatorActivity.getColor(R.color.default_custom_style_panel_background_color)), i);
            int i3 = StyleCreatorActivity.P;
            styleCreatorActivity.w(z50Var, true);
            return;
        }
        if (um1.d(str, v(R.string.key_custom_style_panel_position))) {
            g0();
            return;
        }
        if (!um1.d(str, v(R.string.key_custom_style_wrappers_layout_type))) {
            if (um1.d(str, v(R.string.key_custom_style_panel_outline))) {
                SharedPreferences sharedPreferences3 = styleCreatorActivity.getSharedPreferences(lv2.b(styleCreatorActivity), 0);
                sharedPreferences3.getClass();
                String string2 = styleCreatorActivity.getString(R.string.key_custom_style_panel_outline);
                string2.getClass();
                h hVar = new h(6, l50.d0(um1.o(sharedPreferences3, string2, new ArrayList(bm.o0(bi0.a)))));
                int i4 = StyleCreatorActivity.P;
                styleCreatorActivity.w(hVar, true);
                return;
            }
            return;
        }
        SharedPreferences sharedPreferences4 = styleCreatorActivity.getSharedPreferences(lv2.b(styleCreatorActivity), 0);
        sharedPreferences4.getClass();
        if (sharedPreferences4.getBoolean(styleCreatorActivity.getString(R.string.key_custom_style_wrappers_layout_type), styleCreatorActivity.getResources().getBoolean(R.bool.default_custom_style_wrappers_layout_type_merge))) {
            string = styleCreatorActivity.getString(R.string.value_custom_style_wrappers_layout_type_merged);
            string.getClass();
        } else {
            string = styleCreatorActivity.getString(R.string.value_custom_style_wrappers_layout_type_separate);
            string.getClass();
        }
        gh0 gh0Var = new gh0(string, i2);
        int i5 = StyleCreatorActivity.P;
        styleCreatorActivity.w(gh0Var, true);
    }
}
