package defpackage;

import com.tombayley.volumepanel.service.ui.panels.PanelOneUi;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fo2 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ PanelOneUi b;

    public /* synthetic */ fo2(PanelOneUi panelOneUi, int i) {
        this.a = i;
        this.b = panelOneUi;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        PanelOneUi panelOneUi = this.b;
        switch (i) {
            case 0:
                PanelOneUi.setPanelExpanded$lambda$0(panelOneUi);
                break;
            default:
                int i2 = PanelOneUi.f0;
                panelOneUi.R();
                break;
        }
    }
}
