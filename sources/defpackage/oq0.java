package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oq0 implements ye0 {
    public final /* synthetic */ ye0 a;
    public final Throwable b;

    public oq0(ye0 ye0Var, Throwable th) {
        this.a = ye0Var;
        this.b = th;
    }

    @Override // defpackage.ye0
    public final Object fold(Object obj, e91 e91Var) {
        return this.a.fold(obj, e91Var);
    }

    @Override // defpackage.ye0
    public final we0 get(xe0 xe0Var) {
        return this.a.get(xe0Var);
    }

    @Override // defpackage.ye0
    public final ye0 minusKey(xe0 xe0Var) {
        return this.a.minusKey(xe0Var);
    }

    @Override // defpackage.ye0
    public final ye0 plus(ye0 ye0Var) {
        return this.a.plus(ye0Var);
    }
}
