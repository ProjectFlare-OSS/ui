package defpackage;

import android.widget.LinearLayout;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cj4 implements nz4 {
    @Override // defpackage.nz4
    public final void a(n80 n80Var) {
        n80Var.getClass();
        LinearLayout linearLayout = new LinearLayout(n80Var);
        n80Var.setContentView(linearLayout);
        a(n80Var, linearLayout);
    }

    public abstract void a(n80 n80Var, LinearLayout linearLayout);
}
