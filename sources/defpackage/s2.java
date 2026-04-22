package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class s2 extends u2 {
    @Override // defpackage.u2
    public final Object t(Object obj, Object obj2) {
        dm dmVar = (dm) obj;
        my1 my1VarApply = dmVar.apply(obj2);
        if (my1VarApply != null) {
            return my1VarApply;
        }
        ki4.q(ll0.C("AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", dmVar));
        return null;
    }

    @Override // defpackage.u2
    public final void u(Object obj) {
        o((my1) obj);
    }
}
