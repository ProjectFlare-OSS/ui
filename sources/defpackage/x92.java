package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public interface x92 {
    boolean a(q81 q81Var);

    Object b(Object obj, e91 e91Var);

    default x92 c(x92 x92Var) {
        return x92Var == u92.a ? this : new e70(this, x92Var);
    }
}
