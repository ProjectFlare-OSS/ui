package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
final class vq0 extends aa2 {
    public final q81 a;

    public vq0(q81 q81Var) {
        this.a = q81Var;
    }

    @Override // defpackage.aa2
    public final w92 d() {
        uq0 uq0Var = new uq0();
        uq0Var.p = this.a;
        return uq0Var;
    }

    @Override // defpackage.aa2
    public final void e(w92 w92Var) {
        ((uq0) w92Var).p = this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vq0) {
            return this.a == ((vq0) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
