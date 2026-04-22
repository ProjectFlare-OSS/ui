package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.preference.Preference;
import com.jaredrummler.android.colorpicker.ColorPreferenceCompat;
import com.tombayley.preferences.AdvancedSeekBarPreference;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.modules.preferences.ColorOptionsPreference;
import com.tombayley.volumepanel.app.ui.modules.preferences.MultiColorListPreference;
import com.tombayley.volumepanel.app.ui.modules.preferences.ToggleButtonPreference;
import com.tombayley.volumepanel.app.ui.preferences.CustomSwitchPreference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mt3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ qt3 b;

    public /* synthetic */ mt3(qt3 qt3Var, int i) {
        this.a = i;
        this.b = qt3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        qt3 qt3Var = this.b;
        switch (i) {
            case 0:
                Context contextW = qt3Var.W();
                SharedPreferences sharedPreferencesM = s82.m(contextW, 0);
                ut3 ut3VarY = nl1.y(contextW);
                Preference preferenceC0 = qt3Var.c0("panel_color_type");
                preferenceC0.getClass();
                ut3 ut3Var = xt3.a;
                ((ColorOptionsPreference) preferenceC0).N("solid", false);
                Preference preferenceC02 = qt3Var.c0("accent_color");
                preferenceC02.getClass();
                ((ColorPreferenceCompat) preferenceC02).M(xt3.b(ut3VarY, contextW));
                MultiColorListPreference multiColorListPreferenceG0 = qt3Var.g0();
                multiColorListPreferenceG0.getClass();
                multiColorListPreferenceG0.N(xt3.c(ut3VarY, contextW), true);
                Preference preferenceC03 = qt3Var.c0("background_color");
                preferenceC03.getClass();
                ((ColorPreferenceCompat) preferenceC03).M(xt3.d(ut3VarY, contextW));
                String strF = xt3.f(ut3VarY, contextW);
                if (strF != null) {
                    Preference preferenceC04 = qt3Var.c0("panel_position");
                    preferenceC04.getClass();
                    ToggleButtonPreference toggleButtonPreference = (ToggleButtonPreference) preferenceC04;
                    toggleButtonPreference.S = strF;
                    toggleButtonPreference.E(strF);
                    toggleButtonPreference.N(strF);
                }
                Preference preferenceC05 = qt3Var.c0(qt3Var.v(R.string.key_panel_auto_dark_mode));
                preferenceC05.getClass();
                ((CustomSwitchPreference) preferenceC05).L(contextW.getResources().getBoolean(R.bool.default_panel_auto_dark_mode));
                Preference preferenceC06 = qt3Var.c0("slider_length");
                preferenceC06.getClass();
                AdvancedSeekBarPreference advancedSeekBarPreference = (AdvancedSeekBarPreference) preferenceC06;
                Integer numH = xt3.h(ut3VarY);
                advancedSeekBarPreference.N(numH != null ? numH.intValue() : 0, false);
                Preference preferenceC07 = qt3Var.c0("slider_thickness");
                preferenceC07.getClass();
                AdvancedSeekBarPreference advancedSeekBarPreference2 = (AdvancedSeekBarPreference) preferenceC07;
                Integer numJ = xt3.j(ut3VarY);
                advancedSeekBarPreference2.N(numJ != null ? numJ.intValue() : 0, false);
                Preference preferenceC08 = qt3Var.c0("panel_corner_radius");
                preferenceC08.getClass();
                ((AdvancedSeekBarPreference) preferenceC08).N(xt3.e(ut3VarY, contextW), false);
                Preference preferenceC09 = qt3Var.c0("slider_jump_to_touch");
                preferenceC09.getClass();
                ((CustomSwitchPreference) preferenceC09).L(xt3.g(ut3VarY));
                ei1 ei1Var = qt3Var.h0;
                if (ei1Var != null) {
                    ei1Var.j(qt3Var);
                }
                String strY = xt3.y(ut3VarY, "accent_gradient_anim_speed");
                sharedPreferencesM.edit().putInt(strY, 2000).apply();
                qt3Var.onSharedPreferenceChanged(sharedPreferencesM, strY);
                return;
            default:
                r22 r22Var = qt3Var.g0;
                if (r22Var != null) {
                    r22Var.a("premium");
                    return;
                } else {
                    um1.w("activityCallback");
                    throw null;
                }
        }
    }
}
