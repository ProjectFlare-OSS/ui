package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ce0 implements kf0 {
    public final ye0 a;

    public ce0(ye0 ye0Var) {
        this.a = ye0Var;
    }

    @Override // defpackage.kf0
    public final ye0 j() {
        return this.a;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.a + ')';
    }
}
