package defpackage;

import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e10 extends wl3 {
    public boolean b;
    public final ViewGroup c;

    public e10(ViewGroup viewGroup) {
        super(1);
        this.b = false;
        this.c = viewGroup;
    }

    @Override // defpackage.wl3, defpackage.c24
    public final void b(d24 d24Var) {
        yi1.x(this.c, true);
    }

    @Override // defpackage.c24
    public final void c(d24 d24Var) {
        if (!this.b) {
            yi1.x(this.c, false);
        }
        d24Var.z(this);
    }

    @Override // defpackage.wl3, defpackage.c24
    public final void e(d24 d24Var) {
        yi1.x(this.c, false);
    }

    @Override // defpackage.wl3, defpackage.c24
    public final void f(d24 d24Var) {
        yi1.x(this.c, false);
        this.b = true;
    }
}
