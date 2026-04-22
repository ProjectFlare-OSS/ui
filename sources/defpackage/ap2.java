package defpackage;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import com.tombayley.volumepanel.service.ui.shortcuts.PanelShortcuts;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ap2 implements LayoutTransition.TransitionListener {
    public boolean a;
    public final /* synthetic */ bp2 b;

    public ap2(bp2 bp2Var) {
        this.b = bp2Var;
    }

    @Override // android.animation.LayoutTransition.TransitionListener
    public final void endTransition(LayoutTransition layoutTransition, ViewGroup viewGroup, View view, int i) {
        if (this.a) {
            return;
        }
        bp2 bp2Var = this.b;
        if (bp2Var.e || i != 4) {
            return;
        }
        bp2Var.q(true);
        PanelShortcuts panelShortcuts = bp2Var.getPanelShortcuts();
        int i2 = PanelShortcuts.Y0;
        panelShortcuts.x0(1, true);
        bp2Var.getPanelShortcuts().getLayoutParams().height = -2;
        bp2Var.J(false, true);
    }

    @Override // android.animation.LayoutTransition.TransitionListener
    public final void startTransition(LayoutTransition layoutTransition, ViewGroup viewGroup, View view, int i) {
        this.a = false;
    }
}
