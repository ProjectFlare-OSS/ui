package defpackage;

import com.tombayley.switchbutton.SwitchButton;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.ui.panels.PanelColorOs6;
import com.tombayley.volumepanel.service.ui.panels.PanelHorizontalSmartisan;
import com.tombayley.volumepanel.service.ui.panels.PanelHorizontalWindowsPhone;
import com.tombayley.volumepanel.service.ui.panels.PanelMIUI;
import com.tombayley.volumepanel.service.ui.views.CustomShortcutView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nm2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nm2(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final void a(zo3 zo3Var) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                PanelColorOs6 panelColorOs6 = (PanelColorOs6) obj;
                int i2 = PanelColorOs6.o0;
                panelColorOs6.T();
                int i3 = zo3Var.a;
                int i4 = i3 != 0 ? i3 != 1 ? R.drawable.color_os_6_volume_ring : R.drawable.color_os_6_volume_ring_vibrate : R.drawable.color_os_6_volume_ring_silent;
                k24 k24Var = panelColorOs6.a0;
                if (k24Var != null) {
                    ((CustomShortcutView) k24Var.e).setImageResource(i4);
                    return;
                } else {
                    um1.w("toolsBinding");
                    throw null;
                }
            case 1:
                PanelHorizontalSmartisan panelHorizontalSmartisan = (PanelHorizontalSmartisan) obj;
                if (panelHorizontalSmartisan.g0) {
                    return;
                }
                SwitchButton switchButton = panelHorizontalSmartisan.c0;
                if (switchButton != null) {
                    switchButton.setChecked(zo3Var.a == 0);
                    return;
                } else {
                    um1.w("muteSwitch");
                    throw null;
                }
            case 2:
                int i5 = PanelHorizontalWindowsPhone.m0;
                ((PanelHorizontalWindowsPhone) obj).S();
                return;
            case 3:
                PanelMIUI panelMIUI = (PanelMIUI) obj;
                int i6 = zo3Var.a;
                boolean z = i6 == 0;
                panelMIUI.d0 = z;
                panelMIUI.e0 = i6 == 1;
                if (panelMIUI.n) {
                    if (!z) {
                        gc4 gc4Var = panelMIUI.a0;
                        if (gc4Var == null) {
                            um1.w("toolsBinding");
                            throw null;
                        }
                        gc4Var.f.d();
                    }
                    panelMIUI.R();
                    panelMIUI.U();
                    return;
                }
                return;
            default:
                eo2 eo2Var = (eo2) obj;
                eo2Var.q();
                eo2Var.g().e(new qn2(eo2Var, 7));
                return;
        }
    }
}
