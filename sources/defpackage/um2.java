package defpackage;

import com.tombayley.volumepanel.service.ui.panels.PanelCustom;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class um2 extends wl3 {
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ dp2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ um2(boolean z, dp2 dp2Var, int i) {
        super(0);
        this.b = i;
        this.c = z;
        this.d = dp2Var;
    }

    @Override // defpackage.wl3, defpackage.c24
    public final void a(d24 d24Var) {
        int i = this.b;
        dp2 dp2Var = this.d;
        boolean z = this.c;
        d24Var.getClass();
        switch (i) {
            case 0:
                PanelCustom panelCustom = (PanelCustom) dp2Var;
                if (!z) {
                    eo2 panelManager = panelCustom.getPanelManager();
                    if (panelManager != null) {
                        panelManager.k(panelCustom.getMeasuredHeight());
                    }
                } else {
                    eo2 panelManager2 = panelCustom.getPanelManager();
                    if (panelManager2 != null) {
                        panelManager2.k(-2);
                    }
                }
                break;
            default:
                zm2 zm2Var = (zm2) dp2Var;
                if (!z) {
                    eo2 panelManager3 = zm2Var.getPanelManager();
                    if (panelManager3 != null) {
                        panelManager3.k(zm2Var.getMeasuredHeight());
                    }
                } else {
                    eo2 panelManager4 = zm2Var.getPanelManager();
                    if (panelManager4 != null) {
                        panelManager4.k(-2);
                    }
                }
                break;
        }
    }

    @Override // defpackage.c24
    public final void c(d24 d24Var) {
        int i = this.b;
        dp2 dp2Var = this.d;
        boolean z = this.c;
        d24Var.getClass();
        switch (i) {
            case 0:
                PanelCustom panelCustom = (PanelCustom) dp2Var;
                if (!z) {
                    eo2 panelManager = panelCustom.getPanelManager();
                    if (panelManager != null) {
                        panelManager.k(-2);
                    }
                } else {
                    eo2 panelManager2 = panelCustom.getPanelManager();
                    if (panelManager2 != null) {
                        panelManager2.k(panelCustom.getMeasuredHeight());
                    }
                }
                break;
            default:
                zm2 zm2Var = (zm2) dp2Var;
                if (!z) {
                    eo2 panelManager3 = zm2Var.getPanelManager();
                    if (panelManager3 != null) {
                        panelManager3.k(-2);
                    }
                } else {
                    eo2 panelManager4 = zm2Var.getPanelManager();
                    if (panelManager4 != null) {
                        panelManager4.k(zm2Var.getMeasuredHeight());
                    }
                }
                break;
        }
    }
}
