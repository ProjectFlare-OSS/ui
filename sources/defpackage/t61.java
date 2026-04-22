package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class t61 extends z34 {
    public final /* synthetic */ w61 f;

    public t61(w61 w61Var) {
        this.f = w61Var;
    }

    @Override // defpackage.z34
    public final View G(int i) {
        w61 w61Var = this.f;
        View view = w61Var.E;
        if (view != null) {
            return view.findViewById(i);
        }
        xw.p(nm4.i("Fragment ", w61Var, " does not have a view"));
        return null;
    }

    @Override // defpackage.z34
    public final boolean H() {
        return this.f.E != null;
    }
}
