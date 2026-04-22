package defpackage;

import android.app.Dialog;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class so0 extends z34 {
    public final /* synthetic */ t61 f;
    public final /* synthetic */ to0 g;

    public so0(to0 to0Var, t61 t61Var) {
        this.g = to0Var;
        this.f = t61Var;
    }

    @Override // defpackage.z34
    public final View G(int i) {
        t61 t61Var = this.f;
        if (t61Var.H()) {
            return t61Var.G(i);
        }
        Dialog dialog = this.g.g0;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    @Override // defpackage.z34
    public final boolean H() {
        return this.f.H() || this.g.k0;
    }
}
