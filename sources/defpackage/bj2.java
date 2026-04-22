package defpackage;

import android.content.SharedPreferences;
import android.os.Build;
import androidx.preference.Preference;
import com.tombayley.preferences.AdvancedSeekBarPreference;
import com.tombayley.preferences.IconPreference;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import com.tombayley.volumepanel.app.ui.preferences.CustomSwitchPreference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bj2 implements ei1, di1 {
    public IconPreference a;
    public IconPreference b;

    @Override // defpackage.di1
    public final void a(MainActivity mainActivity) {
        ArrayList arrayListW = mainActivity.w(ut3.D);
        IconPreference iconPreference = this.a;
        if (iconPreference == null) {
            um1.w("customShortcutPrefLeft");
            throw null;
        }
        ci1 ci1Var = new ci1(iconPreference, mainActivity.getResources().getInteger(R.integer.default_one_ui_3_panel_shortcut_left));
        IconPreference iconPreference2 = this.b;
        if (iconPreference2 != null) {
            di1.b(arrayListW, new ci1[]{ci1Var, new ci1(iconPreference2, mainActivity.getResources().getInteger(R.integer.default_one_ui_3_panel_shortcut_right))});
        } else {
            um1.w("customShortcutPrefRight");
            throw null;
        }
    }

    @Override // defpackage.di1
    public final void c(int i, MainActivity mainActivity, String str) {
        str.getClass();
        eo2 eo2Var = eo2.O;
        if (eo2Var != null) {
            eo2Var.g().e(new aj2(i, mainActivity, str));
        }
    }

    @Override // defpackage.ei1
    public final void h(qt3 qt3Var, boolean z) {
        CustomSwitchPreference customSwitchPreference = (CustomSwitchPreference) qt3Var.c0(qt3Var.v(R.string.key_one_ui_3_blur_panel));
        customSwitchPreference.getClass();
        customSwitchPreference.L(z);
        eo2 eo2Var = eo2.O;
        if (eo2Var != null) {
            eo2Var.g().e(new b60(9, z));
        }
    }

    @Override // defpackage.ei1
    public final void i(qt3 qt3Var) {
        MainActivity mainActivity = (MainActivity) qt3Var.V();
        String strV = qt3Var.v(R.string.key_one_ui_3_panel_shortcut_left);
        strV.getClass();
        String strV2 = qt3Var.v(R.string.key_one_ui_3_panel_shortcut_right);
        strV2.getClass();
        Preference preferenceC0 = qt3Var.c0(strV);
        preferenceC0.getClass();
        this.a = (IconPreference) preferenceC0;
        Preference preferenceC02 = qt3Var.c0(strV2);
        preferenceC02.getClass();
        IconPreference iconPreference = (IconPreference) preferenceC02;
        this.b = iconPreference;
        IconPreference iconPreference2 = this.a;
        if (iconPreference2 == null) {
            um1.w("customShortcutPrefLeft");
            throw null;
        }
        iconPreference2.e = new a60(2, mainActivity, strV);
        iconPreference.e = new a60(3, mainActivity, strV2);
        a(mainActivity);
        if (Build.VERSION.SDK_INT <= 33) {
            return;
        }
        CustomSwitchPreference customSwitchPreference = (CustomSwitchPreference) qt3Var.c0(qt3Var.v(R.string.key_one_ui_3_blur_panel));
        customSwitchPreference.getClass();
        customSwitchPreference.H(false);
        AdvancedSeekBarPreference advancedSeekBarPreference = (AdvancedSeekBarPreference) qt3Var.c0(qt3Var.v(R.string.key_one_ui_3_blur_amount));
        advancedSeekBarPreference.getClass();
        advancedSeekBarPreference.H(false);
    }

    @Override // defpackage.ei1
    public final void j(gv2 gv2Var) {
        MainActivity mainActivity = (MainActivity) gv2Var.V();
        CustomSwitchPreference customSwitchPreference = (CustomSwitchPreference) gv2Var.c0(gv2Var.v(R.string.key_one_ui_3_blur_panel));
        if (customSwitchPreference != null) {
            customSwitchPreference.L(gv2Var.u().getBoolean(R.bool.default_one_ui_3_blur_panel));
        }
        AdvancedSeekBarPreference advancedSeekBarPreference = (AdvancedSeekBarPreference) gv2Var.c0(gv2Var.v(R.string.key_one_ui_3_blur_amount));
        if (advancedSeekBarPreference != null) {
            advancedSeekBarPreference.N(gv2Var.u().getInteger(R.integer.default_one_ui_3_blur_amount), false);
        }
        int integer = gv2Var.u().getInteger(R.integer.default_one_ui_3_panel_shortcut_left);
        int integer2 = gv2Var.u().getInteger(R.integer.default_one_ui_3_panel_shortcut_right);
        SharedPreferences sharedPreferences = mainActivity.getSharedPreferences(lv2.b(mainActivity), 0);
        sharedPreferences.getClass();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        IconPreference iconPreference = this.a;
        if (iconPreference == null) {
            um1.w("customShortcutPrefLeft");
            throw null;
        }
        SharedPreferences.Editor editorPutInt = editorEdit.putInt(iconPreference.k, integer);
        IconPreference iconPreference2 = this.b;
        if (iconPreference2 == null) {
            um1.w("customShortcutPrefRight");
            throw null;
        }
        editorPutInt.putInt(iconPreference2.k, integer2).apply();
        a(mainActivity);
        IconPreference iconPreference3 = this.a;
        if (iconPreference3 == null) {
            um1.w("customShortcutPrefLeft");
            throw null;
        }
        String str = iconPreference3.k;
        str.getClass();
        c(integer, mainActivity, str);
        IconPreference iconPreference4 = this.b;
        if (iconPreference4 == null) {
            um1.w("customShortcutPrefRight");
            throw null;
        }
        String str2 = iconPreference4.k;
        str2.getClass();
        c(integer2, mainActivity, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0073  */
    @Override // defpackage.ei1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o(defpackage.ot3 r11) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bj2.o(ot3):void");
    }

    @Override // defpackage.ei1
    public final void onDestroy() {
    }

    @Override // defpackage.ei1
    public final int s() {
        return R.xml.pref_style_settings_one_ui_3;
    }
}
