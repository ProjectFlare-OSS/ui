package defpackage;

import android.animation.LayoutTransition;
import android.view.ViewGroup;
import com.tombayley.volumepanel.service.ui.panels.PanelHorizontalIOSAlt;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class an2 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ PanelHorizontalIOSAlt b;

    public /* synthetic */ an2(PanelHorizontalIOSAlt panelHorizontalIOSAlt, int i) {
        this.a = i;
        this.b = panelHorizontalIOSAlt;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        PanelHorizontalIOSAlt panelHorizontalIOSAlt = this.b;
        switch (i) {
            case 0:
                int i2 = PanelHorizontalIOSAlt.e0;
                panelHorizontalIOSAlt.getLayoutParams().width = panelHorizontalIOSAlt.d0;
                panelHorizontalIOSAlt.post(new an2(panelHorizontalIOSAlt, 2));
                break;
            case 1:
                int i3 = PanelHorizontalIOSAlt.e0;
                panelHorizontalIOSAlt.Q();
                break;
            default:
                int i4 = PanelHorizontalIOSAlt.e0;
                LayoutTransition layoutTransition = panelHorizontalIOSAlt.getLayoutTransition();
                if (layoutTransition != null) {
                    layoutTransition.enableTransitionType(4);
                }
                ViewGroup panelCardContent = panelHorizontalIOSAlt.getPanelCardContent();
                panelCardContent.getClass();
                LayoutTransition layoutTransition2 = panelCardContent.getLayoutTransition();
                if (layoutTransition2 != null) {
                    layoutTransition2.enableTransitionType(4);
                }
                break;
        }
    }
}
