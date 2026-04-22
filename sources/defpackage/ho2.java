package defpackage;

import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import com.tombayley.volumepanel.service.ui.panels.PanelOneUi;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ho2 extends wl3 {
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ PanelOneUi d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ho2(boolean z, PanelOneUi panelOneUi, int i) {
        super(0);
        this.b = i;
        this.c = z;
        this.d = panelOneUi;
    }

    @Override // defpackage.wl3, defpackage.c24
    public final void a(d24 d24Var) {
        eo2 panelManager;
        eo2 panelManager2;
        int i = this.b;
        boolean z = this.c;
        PanelOneUi panelOneUi = this.d;
        d24Var.getClass();
        switch (i) {
            case 0:
                if (z && (panelManager = panelOneUi.getPanelManager()) != null) {
                    panelManager.l(-2);
                    break;
                }
                break;
            default:
                if (z && (panelManager2 = panelOneUi.getPanelManager()) != null) {
                    panelManager2.l(panelOneUi.getMeasuredWidth());
                    break;
                }
                break;
        }
    }

    @Override // defpackage.c24
    public final void c(d24 d24Var) {
        eo2 panelManager;
        int i = this.b;
        PanelOneUi panelOneUi = this.d;
        d24Var.getClass();
        switch (i) {
            case 0:
                if (panelOneUi.e0) {
                    return;
                }
                panelOneUi.e0 = true;
                CardView cardView = panelOneUi.a0;
                if (cardView == null) {
                    um1.w("expandedPanelCard");
                    throw null;
                }
                cardView.setVisibility(0);
                if (!this.c || (panelManager = panelOneUi.getPanelManager()) == null) {
                    return;
                }
                panelManager.l(panelOneUi.getMeasuredWidth());
                return;
            default:
                FrameLayout frameLayout = panelOneUi.W;
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                    return;
                } else {
                    um1.w("expandedPanelCardContainer");
                    throw null;
                }
        }
    }
}
