package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public interface v92 extends x92 {
    @Override // defpackage.x92
    default boolean a(q81 q81Var) {
        return ((Boolean) q81Var.invoke(this)).booleanValue();
    }

    @Override // defpackage.x92
    default Object b(Object obj, e91 e91Var) {
        return e91Var.invoke(obj, this);
    }
}
