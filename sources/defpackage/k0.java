package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k0 implements we0 {
    private final xe0 key;

    public k0(xe0 xe0Var) {
        this.key = xe0Var;
    }

    @Override // defpackage.ye0
    public /* bridge */ <R> R fold(R r, e91 e91Var) {
        return (R) z34.t(this, r, e91Var);
    }

    @Override // defpackage.ye0
    public /* bridge */ <E extends we0> E get(xe0 xe0Var) {
        return (E) z34.w(this, xe0Var);
    }

    @Override // defpackage.we0
    public xe0 getKey() {
        return this.key;
    }

    @Override // defpackage.ye0
    public /* bridge */ ye0 minusKey(xe0 xe0Var) {
        return z34.E(this, xe0Var);
    }

    @Override // defpackage.ye0
    public /* bridge */ ye0 plus(ye0 ye0Var) {
        return z34.J(this, ye0Var);
    }
}
