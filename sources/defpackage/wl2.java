package defpackage;

import android.content.SharedPreferences;
import androidx.preference.Preference;
import com.tombayley.preferences.IconPreference;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import com.tombayley.volumepanel.service.ui.panels.PanelOxygenOs;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wl2 implements ei1, di1 {
    public IconPreference a;
    public IconPreference b;

    @Override // defpackage.di1
    public final void a(MainActivity mainActivity) {
        ArrayList arrayListW = mainActivity.w(ut3.f);
        IconPreference iconPreference = this.b;
        if (iconPreference == null) {
            um1.w("customShortcutPref");
            throw null;
        }
        ci1 ci1Var = new ci1(iconPreference, mainActivity.getResources().getInteger(R.integer.default_oxygen_os_panel_shortcut));
        IconPreference iconPreference2 = this.a;
        if (iconPreference2 != null) {
            di1.b(arrayListW, new ci1[]{ci1Var, new ci1(iconPreference2, mainActivity.getResources().getInteger(R.integer.default_oxygen_os_panel_shortcut_top))});
        } else {
            um1.w("customShortcutTopPref");
            throw null;
        }
    }

    @Override // defpackage.di1
    public final void c(int i, MainActivity mainActivity, String str) {
        str.getClass();
        vo2 vo2VarL = mainActivity.R.l();
        vo2VarL.getClass();
        PanelOxygenOs panelOxygenOs = (PanelOxygenOs) vo2VarL;
        eo2 eo2Var = eo2.O;
        bi1 bi1VarG = eo2Var != null ? eo2Var.g() : null;
        if (str.equals(mainActivity.getString(R.string.key_oxygen_os_panel_shortcut))) {
            panelOxygenOs.setCustomShortcut(i);
            if (bi1VarG != null) {
                bi1VarG.e(new z50(i, 12));
                return;
            }
            return;
        }
        if (str.equals(mainActivity.getString(R.string.key_oxygen_os_panel_shortcut_top))) {
            panelOxygenOs.setCustomShortcutTop(i);
            if (bi1VarG != null) {
                bi1VarG.e(new z50(i, 13));
            }
        }
    }

    @Override // defpackage.ei1
    public final void i(qt3 qt3Var) {
        MainActivity mainActivity = (MainActivity) qt3Var.V();
        String strV = qt3Var.v(R.string.key_oxygen_os_panel_shortcut);
        strV.getClass();
        String strV2 = qt3Var.v(R.string.key_oxygen_os_panel_shortcut_top);
        strV2.getClass();
        Preference preferenceC0 = qt3Var.c0(strV);
        preferenceC0.getClass();
        this.b = (IconPreference) preferenceC0;
        Preference preferenceC02 = qt3Var.c0(strV2);
        preferenceC02.getClass();
        IconPreference iconPreference = (IconPreference) preferenceC02;
        this.a = iconPreference;
        IconPreference iconPreference2 = this.b;
        if (iconPreference2 == null) {
            um1.w("customShortcutPref");
            throw null;
        }
        iconPreference2.e = new a60(5, mainActivity, strV);
        iconPreference.e = new a60(6, mainActivity, strV2);
        a(mainActivity);
    }

    @Override // defpackage.ei1
    public final void j(gv2 gv2Var) {
        MainActivity mainActivity = (MainActivity) gv2Var.V();
        int integer = gv2Var.u().getInteger(R.integer.default_oxygen_os_panel_shortcut);
        int integer2 = gv2Var.u().getInteger(R.integer.default_oxygen_os_panel_shortcut_top);
        SharedPreferences sharedPreferences = mainActivity.getSharedPreferences(lv2.b(mainActivity), 0);
        sharedPreferences.getClass();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        IconPreference iconPreference = this.b;
        if (iconPreference == null) {
            um1.w("customShortcutPref");
            throw null;
        }
        SharedPreferences.Editor editorPutInt = editorEdit.putInt(iconPreference.k, integer);
        IconPreference iconPreference2 = this.a;
        if (iconPreference2 == null) {
            um1.w("customShortcutTopPref");
            throw null;
        }
        editorPutInt.putInt(iconPreference2.k, integer2).apply();
        a(mainActivity);
        IconPreference iconPreference3 = this.b;
        if (iconPreference3 == null) {
            um1.w("customShortcutPref");
            throw null;
        }
        String str = iconPreference3.k;
        str.getClass();
        c(integer, mainActivity, str);
        IconPreference iconPreference4 = this.a;
        if (iconPreference4 == null) {
            um1.w("customShortcutTopPref");
            throw null;
        }
        String str2 = iconPreference4.k;
        str2.getClass();
        c(integer2, mainActivity, str2);
    }

    @Override // defpackage.ei1
    public final void o(ot3 ot3Var) {
    }

    @Override // defpackage.ei1
    public final void onDestroy() {
    }

    @Override // defpackage.ei1
    public final int s() {
        return R.xml.pref_style_settings_oxygen_os;
    }
}
