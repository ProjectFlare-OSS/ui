package defpackage;

import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import com.tombayley.volumepanel.service.ui.panels.PanelCustom;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ph0 implements q81 {
    public final /* synthetic */ int a;
    public final /* synthetic */ gv2 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ StyleCreatorActivity d;

    public /* synthetic */ ph0(ai0 ai0Var, String str, StyleCreatorActivity styleCreatorActivity) {
        this.a = 1;
        this.b = ai0Var;
        this.c = str;
        this.d = styleCreatorActivity;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        int i = this.a;
        y44 y44Var = y44.a;
        gv2 gv2Var = this.b;
        StyleCreatorActivity styleCreatorActivity = this.d;
        String str = this.c;
        switch (i) {
            case 0:
                PanelCustom panelCustom = (PanelCustom) obj;
                panelCustom.getClass();
                panelCustom.getCustomStyleData().H0(str);
                panelCustom.getCustomStyleData().d(styleCreatorActivity, ((ai0) gv2Var).g0().d());
                panelCustom.setSliderDirection(panelCustom.getCustomStyleData().i1(styleCreatorActivity));
                break;
            case 1:
                PanelCustom panelCustom2 = (PanelCustom) obj;
                panelCustom2.getClass();
                boolean zD = um1.d(panelCustom2.getCustomStyleData().K(), ((ai0) gv2Var).v(R.string.value_custom_style_slider_type_track));
                panelCustom2.getCustomStyleData().O0(str);
                int iOrdinal = panelCustom2.getCustomStyleData().j1(styleCreatorActivity).ordinal();
                if (iOrdinal == 0) {
                    panelCustom2.getCustomStyleData().X0(6);
                    panelCustom2.getCustomStyleData().y0(styleCreatorActivity);
                    panelCustom2.T(true);
                } else if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4) {
                    panelCustom2.getCustomStyleData().X0(0);
                    if (zD) {
                        panelCustom2.getCustomStyleData().x0(styleCreatorActivity);
                        panelCustom2.T(true);
                    }
                } else {
                    ki4.a();
                }
                panelCustom2.k0();
                panelCustom2.j0();
                panelCustom2.m0();
                break;
            default:
                PanelCustom panelCustom3 = (PanelCustom) obj;
                panelCustom3.getClass();
                panelCustom3.getCustomStyleData().D0(styleCreatorActivity, str);
                panelCustom3.getCustomStyleData().d(styleCreatorActivity, ((ws3) ((nh0) gv2Var).d0.getValue()).d());
                panelCustom3.setPanelPositionSide(panelCustom3.getCustomStyleData().f0(styleCreatorActivity));
                panelCustom3.setSliderLengthDp(panelCustom3.getCustomStyleData().G());
                break;
        }
        return y44Var;
    }

    public /* synthetic */ ph0(String str, StyleCreatorActivity styleCreatorActivity, gv2 gv2Var, int i) {
        this.a = i;
        this.c = str;
        this.d = styleCreatorActivity;
        this.b = gv2Var;
    }
}
