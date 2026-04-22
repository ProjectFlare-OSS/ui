package defpackage;

import android.view.ViewGroup;
import com.tombayley.volumepanel.service.ui.panels.PanelVivo;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ep2 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ PanelVivo b;

    public /* synthetic */ ep2(PanelVivo panelVivo, int i) {
        this.a = i;
        this.b = panelVivo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        PanelVivo panelVivo = this.b;
        switch (i) {
            case 0:
                int i2 = PanelVivo.b0;
                panelVivo.M();
                return;
            default:
                ViewGroup viewGroup = panelVivo.W;
                if (viewGroup != null) {
                    viewGroup.setOnTouchListener(new fp2(panelVivo, panelVivo.getContext()));
                    return;
                } else {
                    um1.w("expandBtnArea");
                    throw null;
                }
        }
    }
}
