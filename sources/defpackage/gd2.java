package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gd2 extends bf0 implements dn0 {
    public final /* synthetic */ dn0 c;
    public final bf0 d;
    public final String e;

    /* JADX WARN: Multi-variable type inference failed */
    public gd2(bf0 bf0Var, String str) {
        dn0 dn0Var = bf0Var instanceof dn0 ? (dn0) bf0Var : null;
        this.c = dn0Var == null ? tl0.a : dn0Var;
        this.d = bf0Var;
        this.e = str;
    }

    @Override // defpackage.dn0
    public final void E(long j, rz rzVar) {
        this.c.E(j, rzVar);
    }

    @Override // defpackage.bf0
    public final void U(ye0 ye0Var, Runnable runnable) {
        this.d.U(ye0Var, runnable);
    }

    @Override // defpackage.bf0
    public final void V(ye0 ye0Var, Runnable runnable) {
        this.d.V(ye0Var, runnable);
    }

    @Override // defpackage.bf0
    public final boolean W(ye0 ye0Var) {
        return this.d.W(ye0Var);
    }

    @Override // defpackage.bf0
    public final String toString() {
        return this.e;
    }

    @Override // defpackage.dn0
    public final vp0 u(long j, Runnable runnable, ye0 ye0Var) {
        return this.c.u(j, runnable, ye0Var);
    }
}
