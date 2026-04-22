package defpackage;

import android.view.ActionProvider;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c82 implements ActionProvider.VisibilityListener {
    public wa1 a;
    public final ActionProvider b;

    public c82(f82 f82Var, ActionProvider actionProvider) {
        this.b = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        wa1 wa1Var = this.a;
        if (wa1Var != null) {
            y72 y72Var = ((b82) wa1Var.b).n;
            y72Var.h = true;
            y72Var.p(true);
        }
    }
}
