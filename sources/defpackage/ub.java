package defpackage;

import com.tombayley.volumepanel.service.ui.panels.PanelAndroid16RGB;
import com.tombayley.volumepanel.service.ui.panels.PanelCustom;
import com.tombayley.volumepanel.service.ui.panels.PanelRGB;
import com.tombayley.volumepanel.service.ui.panels.PanelWave;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ub implements q81 {
    public final /* synthetic */ int a;
    public final /* synthetic */ float b;

    public /* synthetic */ ub(int i, float f) {
        this.a = i;
        this.b = f;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        int i = this.a;
        y44 y44Var = y44.a;
        float f = this.b;
        switch (i) {
            case 0:
                vo2 vo2Var = (vo2) obj;
                vo2Var.getClass();
                ((PanelAndroid16RGB) vo2Var).setRgbBorderThickness(f);
                break;
            case 1:
                PanelCustom panelCustom = (PanelCustom) obj;
                panelCustom.getClass();
                panelCustom.getCustomStyleData().T0(f);
                panelCustom.k0();
                break;
            case 2:
                vo2 vo2Var2 = (vo2) obj;
                vo2Var2.getClass();
                ((PanelRGB) vo2Var2).setRgbBorderThickness(f);
                break;
            case 3:
                vo2 vo2Var3 = (vo2) obj;
                vo2Var3.getClass();
                vo2Var3.setCornerRadiusPx(f);
                break;
            default:
                vo2 vo2Var4 = (vo2) obj;
                vo2Var4.getClass();
                ((PanelWave) vo2Var4).setWaveVelocity(f);
                break;
        }
        return y44Var;
    }
}
