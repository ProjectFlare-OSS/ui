package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public interface wa4 {
    default ta4 a(Class cls) {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    default ta4 b(Class cls, pb2 pb2Var) {
        return a(cls);
    }

    default ta4 c(u30 u30Var, pb2 pb2Var) {
        Class cls = u30Var.a;
        cls.getClass();
        return b(cls, pb2Var);
    }
}
