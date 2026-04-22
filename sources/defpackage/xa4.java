package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class xa4 implements wa4 {
    public static xa4 a;

    @Override // defpackage.wa4
    public ta4 a(Class cls) {
        return rd.k(cls);
    }

    @Override // defpackage.wa4
    public ta4 b(Class cls, pb2 pb2Var) {
        return a(cls);
    }

    @Override // defpackage.wa4
    public final ta4 c(u30 u30Var, pb2 pb2Var) {
        Class cls = u30Var.a;
        cls.getClass();
        return b(cls, pb2Var);
    }
}
