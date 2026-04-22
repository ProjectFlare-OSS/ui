package defpackage;

import android.view.View;
import com.tombayley.volumepanel.service.ui.panels.PanelCustom;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class om2 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ PanelCustom b;

    public /* synthetic */ om2(PanelCustom panelCustom, int i) {
        this.a = i;
        this.b = panelCustom;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.a;
        PanelCustom panelCustom = this.b;
        switch (i) {
            case 0:
                int i2 = PanelCustom.l0;
                panelCustom.z();
                break;
            default:
                int i3 = PanelCustom.l0;
                panelCustom.z();
                break;
        }
    }
}
