package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uq2 implements we0 {
    public static final m51 b = new m51(15);
    public final tq2 a;

    public uq2(tq2 tq2Var) {
        this.a = tq2Var;
    }

    @Override // defpackage.ye0
    public final Object fold(Object obj, e91 e91Var) {
        return e91Var.invoke(obj, this);
    }

    @Override // defpackage.ye0
    public final we0 get(xe0 xe0Var) {
        return z34.w(this, xe0Var);
    }

    @Override // defpackage.we0
    public final xe0 getKey() {
        return b;
    }

    @Override // defpackage.ye0
    public final ye0 minusKey(xe0 xe0Var) {
        return z34.E(this, xe0Var);
    }

    @Override // defpackage.ye0
    public final ye0 plus(ye0 ye0Var) {
        return z34.J(this, ye0Var);
    }
}
