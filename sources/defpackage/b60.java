package defpackage;

import com.tombayley.volumepanel.service.ui.panels.PanelColorOs6;
import com.tombayley.volumepanel.service.ui.panels.PanelCustom;
import com.tombayley.volumepanel.service.ui.panels.PanelFire;
import com.tombayley.volumepanel.service.ui.panels.PanelIOS;
import com.tombayley.volumepanel.service.ui.panels.PanelIosOverlay;
import com.tombayley.volumepanel.service.ui.panels.PanelMIUI;
import com.tombayley.volumepanel.service.ui.panels.PanelOneUi3Expanded;
import com.tombayley.volumepanel.service.ui.panels.PanelWave;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperCustom;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b60 implements q81 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ b60(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        int i = this.a;
        y44 y44Var = y44.a;
        boolean z = this.b;
        switch (i) {
            case 0:
                vo2 vo2Var = (vo2) obj;
                vo2Var.getClass();
                ((PanelColorOs6) vo2Var).setTapOutsideToCollapse(z);
                break;
            case 1:
                PanelCustom panelCustom = (PanelCustom) obj;
                panelCustom.getClass();
                panelCustom.getCustomStyleData().A0(z);
                panelCustom.a0(panelCustom.Z());
                break;
            case 2:
                PanelCustom panelCustom2 = (PanelCustom) obj;
                panelCustom2.getClass();
                panelCustom2.getCustomStyleData().J0(Boolean.valueOf(z));
                panelCustom2.setSliderJumpToTouchValue(z);
                break;
            case 3:
                PanelCustom panelCustom3 = (PanelCustom) obj;
                panelCustom3.getClass();
                panelCustom3.getCustomStyleData().I0(Boolean.valueOf(z));
                for (mi1 mi1Var : panelCustom3.getWrappers()) {
                    mi1Var.getClass();
                    ((WrapperCustom) mi1Var).l();
                }
                break;
            case 4:
                PanelCustom panelCustom4 = (PanelCustom) obj;
                panelCustom4.getClass();
                panelCustom4.getCustomStyleData().Y0(z);
                panelCustom4.c0();
                break;
            case 5:
                vo2 vo2Var2 = (vo2) obj;
                vo2Var2.getClass();
                ((PanelFire) vo2Var2).setParticles(z);
                break;
            case 6:
                vo2 vo2Var3 = (vo2) obj;
                vo2Var3.getClass();
                ((PanelIosOverlay) vo2Var3).setSwipeToChangeSlider(z);
                break;
            case 7:
                vo2 vo2Var4 = (vo2) obj;
                vo2Var4.getClass();
                ((PanelIOS) vo2Var4).setDimBackgroundWhileSliding(z);
                break;
            case 8:
                vo2 vo2Var5 = (vo2) obj;
                vo2Var5.getClass();
                ((PanelMIUI) vo2Var5).setUseOriginalStyle(z);
                break;
            case 9:
                vo2 vo2Var6 = (vo2) obj;
                vo2Var6.getClass();
                if (vo2Var6 instanceof PanelOneUi3Expanded) {
                    ((PanelOneUi3Expanded) vo2Var6).setBlurEnabled(z);
                }
                break;
            case 10:
                vo2 vo2Var7 = (vo2) obj;
                vo2Var7.getClass();
                if (vo2Var7 instanceof PanelOneUi3Expanded) {
                    ((PanelOneUi3Expanded) vo2Var7).setBlurEnabled(z);
                }
                break;
            case 11:
                vo2 vo2Var8 = (vo2) obj;
                vo2Var8.getClass();
                vo2Var8.setAutoDarkMode(z);
                break;
            case 12:
                vo2 vo2Var9 = (vo2) obj;
                vo2Var9.getClass();
                vo2Var9.setSliderJumpToTouchValue(z);
                break;
            default:
                vo2 vo2Var10 = (vo2) obj;
                vo2Var10.getClass();
                ((PanelWave) vo2Var10).setParticles(z);
                break;
        }
        return y44Var;
    }
}
