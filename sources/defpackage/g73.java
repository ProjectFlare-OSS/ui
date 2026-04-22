package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g73 extends yq {
    public g73(ee0 ee0Var) {
        super(ee0Var);
        if (ee0Var == null || ee0Var.getContext() == zv0.a) {
            return;
        }
        xw.l("Coroutines with restricted suspension must have EmptyCoroutineContext");
        throw null;
    }

    @Override // defpackage.ee0
    public final ye0 getContext() {
        return zv0.a;
    }
}
