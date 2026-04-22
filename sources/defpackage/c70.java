package defpackage;

import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c70 extends na {
    public b70 p;

    @Override // defpackage.m1
    public final void j() {
        b70 b70Var = this.p;
        if (b70Var != null) {
            b70Var.c();
        }
    }

    @Override // defpackage.na
    public final void r(int i, Object obj) {
    }

    @Override // defpackage.na
    public final void u() {
        b70 b70Var = this.p;
        if (b70Var != null) {
            try {
                b70Var.c.getClass();
                b70Var.run();
            } catch (RejectedExecutionException e) {
                b70Var.d.n(e);
            }
        }
    }

    @Override // defpackage.na
    public final void x(int i) {
        if (i == 0) {
            throw null;
        }
        this.l = null;
        if (i == 1) {
            this.p = null;
        }
    }
}
