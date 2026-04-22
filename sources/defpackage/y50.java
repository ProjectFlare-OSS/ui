package defpackage;

import androidx.preference.Preference;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.modules.preferences.ColorOptionsPreference;
import com.tombayley.volumepanel.app.ui.modules.preferences.ToggleButtonPreference;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y50 implements v42 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Preference b;

    public /* synthetic */ y50(Preference preference, int i) {
        this.a = i;
        this.b = preference;
    }

    @Override // defpackage.v42
    public final void a(MaterialButtonToggleGroup materialButtonToggleGroup, int i, boolean z) {
        int i2 = this.a;
        Preference preference = this.b;
        switch (i2) {
            case 0:
                ColorOptionsPreference colorOptionsPreference = (ColorOptionsPreference) preference;
                if (!z || colorOptionsPreference.Q) {
                    return;
                }
                String str = null;
                for (Map.Entry entry : colorOptionsPreference.M.entrySet()) {
                    String str2 = (String) entry.getKey();
                    if (((Number) entry.getValue()).intValue() == i) {
                        str = str2;
                    }
                }
                th0 th0Var = colorOptionsPreference.R;
                if (th0Var != null) {
                    str.getClass();
                    ai0 ai0Var = th0Var.a;
                    if (!ai0Var.g0().h() && !str.equals(ai0Var.v(R.string.value_custom_style_accent_color_type_solid))) {
                        th0Var.b.F();
                        MaterialButtonToggleGroup materialButtonToggleGroup2 = colorOptionsPreference.N;
                        if (materialButtonToggleGroup2 != null) {
                            materialButtonToggleGroup2.post(new d5(12, colorOptionsPreference));
                            return;
                        } else {
                            um1.w("toggleBtnGroup");
                            throw null;
                        }
                    }
                }
                str.getClass();
                colorOptionsPreference.O = str;
                colorOptionsPreference.E(str);
                return;
            default:
                ToggleButtonPreference toggleButtonPreference = (ToggleButtonPreference) preference;
                if (z) {
                    String[] strArr = toggleButtonPreference.O;
                    strArr.getClass();
                    String str3 = strArr[i];
                    toggleButtonPreference.S = str3;
                    th0 th0Var2 = toggleButtonPreference.U;
                    if (th0Var2 != null) {
                        str3.getClass();
                        ai0 ai0Var2 = th0Var2.a;
                        if (!ai0Var2.g0().h() && !ei4.s(ai0Var2.v(R.string.value_custom_style_slider_type_track), ai0Var2.v(R.string.value_custom_style_slider_type_fill), ai0Var2.v(R.string.value_custom_style_slider_type_wave)).contains(str3)) {
                            th0Var2.b.F();
                            String strM = toggleButtonPreference.m(toggleButtonPreference.Q);
                            strM.getClass();
                            toggleButtonPreference.N(strM);
                            return;
                        }
                    }
                    toggleButtonPreference.E(toggleButtonPreference.S);
                    return;
                }
                return;
        }
    }
}
