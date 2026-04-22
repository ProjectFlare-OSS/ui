package defpackage;

import com.tombayley.volumepanel.service.ui.panels.PanelMIUI;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class in2 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ PanelMIUI b;

    public /* synthetic */ in2(PanelMIUI panelMIUI, int i) {
        this.a = i;
        this.b = panelMIUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        PanelMIUI panelMIUI = this.b;
        switch (i) {
            case 0:
                int i2 = PanelMIUI.t0;
                panelMIUI.M();
                return;
            case 1:
                gc4 gc4Var = panelMIUI.a0;
                if (gc4Var != null) {
                    gc4Var.o.setVisibility(4);
                    return;
                } else {
                    um1.w("toolsBinding");
                    throw null;
                }
            case 2:
                gc4 gc4Var2 = panelMIUI.a0;
                if (gc4Var2 != null) {
                    gc4Var2.b.setVisibility(0);
                    return;
                } else {
                    um1.w("toolsBinding");
                    throw null;
                }
            case 3:
                gc4 gc4Var3 = panelMIUI.a0;
                if (gc4Var3 != null) {
                    gc4Var3.o.setVisibility(0);
                    return;
                } else {
                    um1.w("toolsBinding");
                    throw null;
                }
            default:
                gc4 gc4Var4 = panelMIUI.a0;
                if (gc4Var4 != null) {
                    gc4Var4.b.setVisibility(4);
                    return;
                } else {
                    um1.w("toolsBinding");
                    throw null;
                }
        }
    }
}
