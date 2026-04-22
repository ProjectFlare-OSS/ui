package defpackage;

import androidx.preference.Preference;
import com.tombayley.preferences.AdvancedSeekBarPreference;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import com.tombayley.volumepanel.service.ui.panels.PanelCustom;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ih0 implements f91 {
    public final /* synthetic */ int a;
    public final /* synthetic */ StyleCreatorActivity b;
    public final /* synthetic */ gv2 c;

    public /* synthetic */ ih0(StyleCreatorActivity styleCreatorActivity, gv2 gv2Var, int i) {
        this.a = i;
        this.b = styleCreatorActivity;
        this.c = gv2Var;
    }

    @Override // defpackage.f91
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.a;
        y44 y44Var = y44.a;
        gv2 gv2Var = this.c;
        switch (i) {
            case 0:
                final nh0 nh0Var = (nh0) gv2Var;
                final int iIntValue = ((Integer) obj).intValue();
                final boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                final int i2 = 0;
                final StyleCreatorActivity styleCreatorActivity = this.b;
                styleCreatorActivity.w(new q81() { // from class: jh0
                    @Override // defpackage.q81
                    public final Object invoke(Object obj4) {
                        int i3 = i2;
                        y44 y44Var2 = y44.a;
                        boolean z = zBooleanValue;
                        gv2 gv2Var2 = nh0Var;
                        StyleCreatorActivity styleCreatorActivity2 = styleCreatorActivity;
                        int i4 = iIntValue;
                        switch (i3) {
                            case 0:
                                nh0 nh0Var2 = (nh0) gv2Var2;
                                PanelCustom panelCustom = (PanelCustom) obj4;
                                panelCustom.getClass();
                                panelCustom.getCustomStyleData().l0(i4);
                                panelCustom.setCornerRadiusPx(d55.p(styleCreatorActivity2, Integer.valueOf(i4)));
                                if (panelCustom.getCustomStyleData().e0(styleCreatorActivity2)) {
                                    w61 w61VarL = ei4.l(nh0Var2.X(), ai0.class);
                                    w61VarL.getClass();
                                    ai0 ai0Var = (ai0) w61VarL;
                                    Preference preferenceC0 = ai0Var.c0(ai0Var.v(R.string.key_custom_style_slider_corner_radius));
                                    preferenceC0.getClass();
                                    ((AdvancedSeekBarPreference) preferenceC0).N(i4, !z);
                                }
                                break;
                            default:
                                ai0 ai0Var2 = (ai0) gv2Var2;
                                PanelCustom panelCustom2 = (PanelCustom) obj4;
                                panelCustom2.getClass();
                                panelCustom2.getCustomStyleData().G0(i4);
                                panelCustom2.setSliderCornerRadiusDp(i4);
                                if (panelCustom2.getCustomStyleData().e0(styleCreatorActivity2)) {
                                    w61 w61VarL2 = ei4.l(ai0Var2.X(), nh0.class);
                                    w61VarL2.getClass();
                                    nh0 nh0Var3 = (nh0) w61VarL2;
                                    Preference preferenceC02 = nh0Var3.c0(nh0Var3.v(R.string.key_custom_style_panel_corner_radius));
                                    preferenceC02.getClass();
                                    ((AdvancedSeekBarPreference) preferenceC02).N(i4, !z);
                                }
                                break;
                        }
                        return y44Var2;
                    }
                }, !zBooleanValue2);
                break;
            default:
                final ai0 ai0Var = (ai0) gv2Var;
                final int iIntValue2 = ((Integer) obj).intValue();
                final boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                boolean zBooleanValue4 = ((Boolean) obj3).booleanValue();
                final int i3 = 1;
                final StyleCreatorActivity styleCreatorActivity2 = this.b;
                styleCreatorActivity2.w(new q81() { // from class: jh0
                    @Override // defpackage.q81
                    public final Object invoke(Object obj4) {
                        int i32 = i3;
                        y44 y44Var2 = y44.a;
                        boolean z = zBooleanValue3;
                        gv2 gv2Var2 = ai0Var;
                        StyleCreatorActivity styleCreatorActivity22 = styleCreatorActivity2;
                        int i4 = iIntValue2;
                        switch (i32) {
                            case 0:
                                nh0 nh0Var2 = (nh0) gv2Var2;
                                PanelCustom panelCustom = (PanelCustom) obj4;
                                panelCustom.getClass();
                                panelCustom.getCustomStyleData().l0(i4);
                                panelCustom.setCornerRadiusPx(d55.p(styleCreatorActivity22, Integer.valueOf(i4)));
                                if (panelCustom.getCustomStyleData().e0(styleCreatorActivity22)) {
                                    w61 w61VarL = ei4.l(nh0Var2.X(), ai0.class);
                                    w61VarL.getClass();
                                    ai0 ai0Var2 = (ai0) w61VarL;
                                    Preference preferenceC0 = ai0Var2.c0(ai0Var2.v(R.string.key_custom_style_slider_corner_radius));
                                    preferenceC0.getClass();
                                    ((AdvancedSeekBarPreference) preferenceC0).N(i4, !z);
                                }
                                break;
                            default:
                                ai0 ai0Var22 = (ai0) gv2Var2;
                                PanelCustom panelCustom2 = (PanelCustom) obj4;
                                panelCustom2.getClass();
                                panelCustom2.getCustomStyleData().G0(i4);
                                panelCustom2.setSliderCornerRadiusDp(i4);
                                if (panelCustom2.getCustomStyleData().e0(styleCreatorActivity22)) {
                                    w61 w61VarL2 = ei4.l(ai0Var22.X(), nh0.class);
                                    w61VarL2.getClass();
                                    nh0 nh0Var3 = (nh0) w61VarL2;
                                    Preference preferenceC02 = nh0Var3.c0(nh0Var3.v(R.string.key_custom_style_panel_corner_radius));
                                    preferenceC02.getClass();
                                    ((AdvancedSeekBarPreference) preferenceC02).N(i4, !z);
                                }
                                break;
                        }
                        return y44Var2;
                    }
                }, !zBooleanValue4);
                break;
        }
        return y44Var;
    }
}
