package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d0 extends f0 {
    @Override // defpackage.f0
    public final Object t(Object obj, Throwable th) {
        dm dmVar = (dm) obj;
        my1 my1VarApply = dmVar.apply(th);
        if (my1VarApply != null) {
            return my1VarApply;
        }
        ki4.q(ll0.C("AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", dmVar));
        return null;
    }

    @Override // defpackage.f0
    public final void u(Object obj) {
        o((my1) obj);
    }
}
