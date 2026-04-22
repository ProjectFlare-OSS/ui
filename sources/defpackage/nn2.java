package defpackage;

import com.tombayley.volumepanel.service.ui.panels.PanelMIUI;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nn2 extends wl3 {
    public final /* synthetic */ int b;
    public final /* synthetic */ PanelMIUI c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nn2(PanelMIUI panelMIUI, int i) {
        super(0);
        this.b = i;
        this.c = panelMIUI;
    }

    @Override // defpackage.c24
    public final void c(d24 d24Var) {
        eo2 panelManager;
        int i = this.b;
        PanelMIUI panelMIUI = this.c;
        d24Var.getClass();
        switch (i) {
            case 0:
                int i2 = PanelMIUI.t0;
                if (!panelMIUI.e) {
                    eo2 panelManager2 = panelMIUI.getPanelManager();
                    if (panelManager2 != null) {
                        panelManager2.l(-2);
                    }
                } else {
                    eo2 panelManager3 = panelMIUI.getPanelManager();
                    if (panelManager3 != null) {
                        panelManager3.l(panelMIUI.getMeasuredWidth());
                    }
                }
                break;
            default:
                int i3 = PanelMIUI.t0;
                if (!panelMIUI.e && (panelManager = panelMIUI.getPanelManager()) != null) {
                    panelManager.k(-2);
                    break;
                }
                break;
        }
    }
}
