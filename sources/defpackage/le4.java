package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class le4 extends ke4 {
    public fl1 n;

    public le4(ue4 ue4Var, WindowInsets windowInsets) {
        super(ue4Var, windowInsets);
        this.n = null;
    }

    @Override // defpackage.re4
    public ue4 b() {
        return ue4.g(this.c.consumeStableInsets(), null);
    }

    @Override // defpackage.re4
    public ue4 c() {
        return ue4.g(this.c.consumeSystemWindowInsets(), null);
    }

    @Override // defpackage.re4
    public final fl1 i() {
        if (this.n == null) {
            WindowInsets windowInsets = this.c;
            this.n = fl1.c(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.n;
    }

    @Override // defpackage.re4
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // defpackage.re4
    public void s(fl1 fl1Var) {
        this.n = fl1Var;
    }
}
