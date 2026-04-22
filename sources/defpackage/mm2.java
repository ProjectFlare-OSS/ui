package defpackage;

import com.tombayley.volumepanel.service.ui.panels.PanelColorOs6;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mm2 extends wl3 {
    public final /* synthetic */ int b;
    public final /* synthetic */ dp2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mm2(dp2 dp2Var, int i) {
        super(0);
        this.b = i;
        this.c = dp2Var;
    }

    @Override // defpackage.wl3, defpackage.c24
    public void a(d24 d24Var) {
        switch (this.b) {
            case 1:
                d24Var.getClass();
                dp2 dp2Var = this.c;
                if (!dp2Var.e) {
                    eo2 panelManager = dp2Var.getPanelManager();
                    if (panelManager != null) {
                        panelManager.l(dp2Var.getMeasuredWidth());
                    }
                } else {
                    eo2 panelManager2 = dp2Var.getPanelManager();
                    if (panelManager2 != null) {
                        panelManager2.l(-2);
                    }
                }
                break;
            default:
                super.a(d24Var);
                break;
        }
    }

    @Override // defpackage.c24
    public final void c(d24 d24Var) {
        int i = this.b;
        dp2 dp2Var = this.c;
        d24Var.getClass();
        switch (i) {
            case 0:
                PanelColorOs6 panelColorOs6 = (PanelColorOs6) dp2Var;
                int i2 = PanelColorOs6.o0;
                if (!panelColorOs6.e) {
                    eo2 panelManager = panelColorOs6.getPanelManager();
                    if (panelManager != null) {
                        panelManager.l(-2);
                    }
                } else {
                    eo2 panelManager2 = panelColorOs6.getPanelManager();
                    if (panelManager2 != null) {
                        panelManager2.l(panelColorOs6.getMeasuredWidth());
                    }
                }
                break;
            default:
                if (!dp2Var.e) {
                    eo2 panelManager3 = dp2Var.getPanelManager();
                    if (panelManager3 != null) {
                        panelManager3.l(-2);
                    }
                } else {
                    eo2 panelManager4 = dp2Var.getPanelManager();
                    if (panelManager4 != null) {
                        panelManager4.l(dp2Var.getMeasuredWidth());
                    }
                }
                break;
        }
    }
}
