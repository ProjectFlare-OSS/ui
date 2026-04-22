package defpackage;

import com.tombayley.volumepanel.service.ui.panels.PanelColorOs6;
import com.tombayley.volumepanel.service.ui.panels.PanelCustom;
import com.tombayley.volumepanel.service.ui.panels.PanelEMUI;
import com.tombayley.volumepanel.service.ui.panels.PanelOneUi;
import com.tombayley.volumepanel.service.ui.panels.PanelOneUi3Expanded;
import com.tombayley.volumepanel.service.ui.panels.PanelOxygenOs;
import com.tombayley.volumepanel.service.ui.panels.PanelWave;
import com.tombayley.volumepanel.service.ui.panels.PanelWindows10;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z50 implements q81 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;

    public /* synthetic */ z50(int i, int i2) {
        this.a = i2;
        this.b = i;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        int i = this.a;
        y44 y44Var = y44.a;
        int i2 = this.b;
        switch (i) {
            case 0:
                vo2 vo2Var = (vo2) obj;
                vo2Var.getClass();
                ((PanelColorOs6) vo2Var).setCustomShortcut(i2);
                break;
            case 1:
                PanelCustom panelCustom = (PanelCustom) obj;
                panelCustom.getClass();
                panelCustom.getCustomStyleData().k0(i2);
                panelCustom.setPanelBackgroundColor(i2);
                break;
            case 2:
                PanelCustom panelCustom2 = (PanelCustom) obj;
                panelCustom2.getClass();
                panelCustom2.getCustomStyleData().C0(i2);
                panelCustom2.setPanelOutlineThicknessDp(i2);
                break;
            case 3:
                PanelCustom panelCustom3 = (PanelCustom) obj;
                panelCustom3.getClass();
                panelCustom3.getCustomStyleData().z0(i2);
                panelCustom3.setPanelOutlineAnimDuration(i2);
                break;
            case 4:
                PanelCustom panelCustom4 = (PanelCustom) obj;
                panelCustom4.getClass();
                panelCustom4.getCustomStyleData().F0(i2);
                panelCustom4.c0();
                break;
            case 5:
                PanelCustom panelCustom5 = (PanelCustom) obj;
                panelCustom5.getClass();
                panelCustom5.getCustomStyleData().N0(i2);
                break;
            case 6:
                PanelCustom panelCustom6 = (PanelCustom) obj;
                panelCustom6.getClass();
                panelCustom6.getCustomStyleData().K0(i2);
                panelCustom6.setSliderLengthDp(i2);
                break;
            case 7:
                PanelCustom panelCustom7 = (PanelCustom) obj;
                panelCustom7.getClass();
                panelCustom7.getCustomStyleData().N0(i2);
                panelCustom7.i0();
                break;
            case 8:
                PanelCustom panelCustom8 = (PanelCustom) obj;
                panelCustom8.getClass();
                panelCustom8.getCustomStyleData().f1(i2);
                panelCustom8.setWrapperThicknessDp(i2);
                break;
            case 9:
                vo2 vo2Var2 = (vo2) obj;
                vo2Var2.getClass();
                ((PanelEMUI) vo2Var2).setCustomShortcut(i2);
                break;
            case 10:
                vo2 vo2Var3 = (vo2) obj;
                vo2Var3.getClass();
                if (vo2Var3 instanceof PanelOneUi3Expanded) {
                    ((PanelOneUi3Expanded) vo2Var3).setBlurAmount(i2);
                }
                break;
            case 11:
                vo2 vo2Var4 = (vo2) obj;
                vo2Var4.getClass();
                ((PanelOneUi) vo2Var4).setCustomShortcut(i2);
                break;
            case 12:
                vo2 vo2Var5 = (vo2) obj;
                vo2Var5.getClass();
                ((PanelOxygenOs) vo2Var5).setCustomShortcut(i2);
                break;
            case 13:
                vo2 vo2Var6 = (vo2) obj;
                vo2Var6.getClass();
                ((PanelOxygenOs) vo2Var6).setCustomShortcutTop(i2);
                break;
            case 14:
                vo2 vo2Var7 = (vo2) obj;
                vo2Var7.getClass();
                vo2Var7.setSliderLengthDp(i2);
                break;
            case 15:
                vo2 vo2Var8 = (vo2) obj;
                vo2Var8.getClass();
                vo2Var8.setWrapperThicknessDp(i2);
                break;
            case 16:
                vo2 vo2Var9 = (vo2) obj;
                vo2Var9.getClass();
                vo2Var9.setPanelBackgroundColor(i2);
                break;
            case 17:
                vo2 vo2Var10 = (vo2) obj;
                vo2Var10.getClass();
                ((PanelWave) vo2Var10).setWaveHeight(i2);
                break;
            case 18:
                vo2 vo2Var11 = (vo2) obj;
                vo2Var11.getClass();
                ((PanelWave) vo2Var11).setWaveCount(i2);
                break;
            default:
                vo2 vo2Var12 = (vo2) obj;
                vo2Var12.getClass();
                ((PanelWindows10) vo2Var12).setCustomShortcut(i2);
                break;
        }
        return y44Var;
    }
}
