package defpackage;

import android.content.SharedPreferences;
import androidx.preference.Preference;
import com.tombayley.preferences.IconPreference;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import com.tombayley.volumepanel.app.ui.preferences.CustomSwitchPreference;
import com.tombayley.volumepanel.service.ui.panels.PanelColorOs6;
import com.tombayley.volumepanel.service.ui.panels.PanelEMUI;
import com.tombayley.volumepanel.service.ui.panels.PanelOneUi;
import com.tombayley.volumepanel.service.ui.panels.PanelWindows10;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c60 implements ei1, di1 {
    public final /* synthetic */ int a;
    public IconPreference b;

    public /* synthetic */ c60(int i) {
        this.a = i;
    }

    private final void d() {
    }

    private final void e() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void k(ot3 ot3Var) {
    }

    private final void l(ot3 ot3Var) {
    }

    private final void m(ot3 ot3Var) {
    }

    @Override // defpackage.di1
    public final void a(MainActivity mainActivity) {
        switch (this.a) {
            case 0:
                ArrayList arrayListW = mainActivity.w(ut3.p);
                IconPreference iconPreference = this.b;
                if (iconPreference != null) {
                    di1.b(arrayListW, new ci1[]{new ci1(iconPreference, mainActivity.getResources().getInteger(R.integer.default_color_os_6_panel_shortcut))});
                    return;
                } else {
                    um1.w("customShortcutPref");
                    throw null;
                }
            case 1:
                ArrayList arrayListW2 = mainActivity.w(ut3.h);
                IconPreference iconPreference2 = this.b;
                if (iconPreference2 != null) {
                    di1.b(arrayListW2, new ci1[]{new ci1(iconPreference2, mainActivity.getResources().getInteger(R.integer.default_emui_panel_shortcut))});
                    return;
                } else {
                    um1.w("customShortcutPref");
                    throw null;
                }
            case 2:
                ArrayList arrayListW3 = mainActivity.w(ut3.g);
                IconPreference iconPreference3 = this.b;
                if (iconPreference3 != null) {
                    di1.b(arrayListW3, new ci1[]{new ci1(iconPreference3, mainActivity.getResources().getInteger(R.integer.default_one_ui_panel_shortcut))});
                    return;
                } else {
                    um1.w("customShortcutPref");
                    throw null;
                }
            default:
                ArrayList arrayListW4 = mainActivity.w(ut3.l);
                IconPreference iconPreference4 = this.b;
                if (iconPreference4 != null) {
                    di1.b(arrayListW4, new ci1[]{new ci1(iconPreference4, mainActivity.getResources().getInteger(R.integer.default_windows_10_panel_shortcut))});
                    return;
                } else {
                    um1.w("customShortcutPref");
                    throw null;
                }
        }
    }

    @Override // defpackage.di1
    public final void c(int i, MainActivity mainActivity, String str) {
        bi1 bi1VarG;
        int i2 = this.a;
        str.getClass();
        switch (i2) {
            case 0:
                vo2 vo2VarL = mainActivity.R.l();
                vo2VarL.getClass();
                PanelColorOs6 panelColorOs6 = (PanelColorOs6) vo2VarL;
                eo2 eo2Var = eo2.O;
                bi1VarG = eo2Var != null ? eo2Var.g() : null;
                panelColorOs6.setCustomShortcut(i);
                if (bi1VarG != null) {
                    bi1VarG.e(new z50(i, 0));
                }
                break;
            case 1:
                vo2 vo2VarL2 = mainActivity.R.l();
                vo2VarL2.getClass();
                PanelEMUI panelEMUI = (PanelEMUI) vo2VarL2;
                eo2 eo2Var2 = eo2.O;
                bi1VarG = eo2Var2 != null ? eo2Var2.g() : null;
                panelEMUI.setCustomShortcut(i);
                if (bi1VarG != null) {
                    bi1VarG.e(new z50(i, 9));
                }
                break;
            case 2:
                vo2 vo2VarL3 = mainActivity.R.l();
                vo2VarL3.getClass();
                PanelOneUi panelOneUi = (PanelOneUi) vo2VarL3;
                eo2 eo2Var3 = eo2.O;
                bi1VarG = eo2Var3 != null ? eo2Var3.g() : null;
                panelOneUi.setCustomShortcut(i);
                if (bi1VarG != null) {
                    bi1VarG.e(new z50(i, 11));
                }
                break;
            default:
                vo2 vo2VarL4 = mainActivity.R.l();
                vo2VarL4.getClass();
                PanelWindows10 panelWindows10 = (PanelWindows10) vo2VarL4;
                eo2 eo2Var4 = eo2.O;
                bi1VarG = eo2Var4 != null ? eo2Var4.g() : null;
                panelWindows10.setCustomShortcut(i);
                if (bi1VarG != null) {
                    bi1VarG.e(new z50(i, 19));
                }
                break;
        }
    }

    @Override // defpackage.ei1
    public final void i(qt3 qt3Var) {
        switch (this.a) {
            case 0:
                MainActivity mainActivity = (MainActivity) qt3Var.V();
                String strV = qt3Var.v(R.string.key_color_os_6_panel_shortcut);
                strV.getClass();
                Preference preferenceC0 = qt3Var.c0(strV);
                preferenceC0.getClass();
                IconPreference iconPreference = (IconPreference) preferenceC0;
                this.b = iconPreference;
                iconPreference.e = new a60(0, mainActivity, strV);
                a(mainActivity);
                break;
            case 1:
                MainActivity mainActivity2 = (MainActivity) qt3Var.V();
                String strV2 = qt3Var.v(R.string.key_emui_panel_shortcut);
                strV2.getClass();
                Preference preferenceC02 = qt3Var.c0(strV2);
                preferenceC02.getClass();
                IconPreference iconPreference2 = (IconPreference) preferenceC02;
                this.b = iconPreference2;
                iconPreference2.e = new a60(1, mainActivity2, strV2);
                a(mainActivity2);
                break;
            case 2:
                MainActivity mainActivity3 = (MainActivity) qt3Var.V();
                String strV3 = qt3Var.v(R.string.key_one_ui_panel_shortcut);
                strV3.getClass();
                Preference preferenceC03 = qt3Var.c0(strV3);
                preferenceC03.getClass();
                IconPreference iconPreference3 = (IconPreference) preferenceC03;
                this.b = iconPreference3;
                iconPreference3.e = new a60(4, mainActivity3, strV3);
                a(mainActivity3);
                break;
            default:
                MainActivity mainActivity4 = (MainActivity) qt3Var.V();
                String strV4 = qt3Var.v(R.string.key_windows_10_panel_shortcut);
                strV4.getClass();
                Preference preferenceC04 = qt3Var.c0(strV4);
                preferenceC04.getClass();
                IconPreference iconPreference4 = (IconPreference) preferenceC04;
                this.b = iconPreference4;
                iconPreference4.e = new a60(7, mainActivity4, strV4);
                a(mainActivity4);
                break;
        }
    }

    @Override // defpackage.ei1
    public final void j(gv2 gv2Var) {
        switch (this.a) {
            case 0:
                MainActivity mainActivity = (MainActivity) gv2Var.V();
                CustomSwitchPreference customSwitchPreference = (CustomSwitchPreference) gv2Var.c0(gv2Var.v(R.string.key_coloros6_tap_outside_to_collapse));
                if (customSwitchPreference != null) {
                    customSwitchPreference.L(gv2Var.u().getBoolean(R.bool.default_coloros6_tap_outside_to_collapse));
                }
                int integer = gv2Var.u().getInteger(R.integer.default_color_os_6_panel_shortcut);
                SharedPreferences sharedPreferences = mainActivity.getSharedPreferences(lv2.b(mainActivity), 0);
                sharedPreferences.getClass();
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                IconPreference iconPreference = this.b;
                if (iconPreference == null) {
                    um1.w("customShortcutPref");
                    throw null;
                }
                editorEdit.putInt(iconPreference.k, integer).apply();
                a(mainActivity);
                IconPreference iconPreference2 = this.b;
                if (iconPreference2 == null) {
                    um1.w("customShortcutPref");
                    throw null;
                }
                String str = iconPreference2.k;
                str.getClass();
                c(integer, mainActivity, str);
                return;
            case 1:
                MainActivity mainActivity2 = (MainActivity) gv2Var.V();
                int integer2 = gv2Var.u().getInteger(R.integer.default_emui_panel_shortcut);
                SharedPreferences sharedPreferences2 = mainActivity2.getSharedPreferences(lv2.b(mainActivity2), 0);
                sharedPreferences2.getClass();
                SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
                IconPreference iconPreference3 = this.b;
                if (iconPreference3 == null) {
                    um1.w("customShortcutPref");
                    throw null;
                }
                editorEdit2.putInt(iconPreference3.k, integer2).apply();
                a(mainActivity2);
                IconPreference iconPreference4 = this.b;
                if (iconPreference4 == null) {
                    um1.w("customShortcutPref");
                    throw null;
                }
                String str2 = iconPreference4.k;
                str2.getClass();
                c(integer2, mainActivity2, str2);
                return;
            case 2:
                MainActivity mainActivity3 = (MainActivity) gv2Var.V();
                int integer3 = gv2Var.u().getInteger(R.integer.default_one_ui_panel_shortcut);
                SharedPreferences sharedPreferences3 = mainActivity3.getSharedPreferences(lv2.b(mainActivity3), 0);
                sharedPreferences3.getClass();
                SharedPreferences.Editor editorEdit3 = sharedPreferences3.edit();
                IconPreference iconPreference5 = this.b;
                if (iconPreference5 == null) {
                    um1.w("customShortcutPref");
                    throw null;
                }
                editorEdit3.putInt(iconPreference5.k, integer3).apply();
                a(mainActivity3);
                IconPreference iconPreference6 = this.b;
                if (iconPreference6 == null) {
                    um1.w("customShortcutPref");
                    throw null;
                }
                String str3 = iconPreference6.k;
                str3.getClass();
                c(integer3, mainActivity3, str3);
                return;
            default:
                MainActivity mainActivity4 = (MainActivity) gv2Var.V();
                int integer4 = gv2Var.u().getInteger(R.integer.default_windows_10_panel_shortcut);
                SharedPreferences sharedPreferences4 = mainActivity4.getSharedPreferences(lv2.b(mainActivity4), 0);
                sharedPreferences4.getClass();
                SharedPreferences.Editor editorEdit4 = sharedPreferences4.edit();
                IconPreference iconPreference7 = this.b;
                if (iconPreference7 == null) {
                    um1.w("customShortcutPref");
                    throw null;
                }
                editorEdit4.putInt(iconPreference7.k, integer4).apply();
                a(mainActivity4);
                IconPreference iconPreference8 = this.b;
                if (iconPreference8 == null) {
                    um1.w("customShortcutPref");
                    throw null;
                }
                String str4 = iconPreference8.k;
                str4.getClass();
                c(integer4, mainActivity4, str4);
                return;
        }
    }

    @Override // defpackage.ei1
    public final void o(ot3 ot3Var) {
        switch (this.a) {
            case 0:
                MainActivity mainActivity = ot3Var.a;
                PanelColorOs6 panelColorOs6 = (PanelColorOs6) ot3Var.d;
                bi1 bi1Var = ot3Var.e;
                if (ot3Var.c.equals(mainActivity.getString(R.string.key_coloros6_tap_outside_to_collapse))) {
                    int i = 0;
                    SharedPreferences sharedPreferences = mainActivity.getSharedPreferences(lv2.b(mainActivity), 0);
                    sharedPreferences.getClass();
                    boolean z = sharedPreferences.getBoolean(mainActivity.getString(R.string.key_coloros6_tap_outside_to_collapse), mainActivity.getResources().getBoolean(R.bool.default_coloros6_tap_outside_to_collapse));
                    panelColorOs6.setTapOutsideToCollapse(z);
                    if (bi1Var != null) {
                        bi1Var.e(new b60(i, z));
                    }
                }
                break;
        }
    }

    @Override // defpackage.ei1
    public final void onDestroy() {
        int i = this.a;
    }

    @Override // defpackage.ei1
    public final int s() {
        switch (this.a) {
            case 0:
                return R.xml.pref_style_settings_coloros6;
            case 1:
                return R.xml.pref_style_settings_emui;
            case 2:
                return R.xml.pref_style_settings_one_ui;
            default:
                return R.xml.pref_style_settings_windows_10;
        }
    }
}
