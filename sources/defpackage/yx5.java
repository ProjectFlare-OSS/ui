package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yx5 implements ay5 {
    public static final Object c = new Object();
    public volatile zx5 a;
    public volatile Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public static yx5 a(zx5 zx5Var) {
        if (zx5Var instanceof yx5) {
            return (yx5) zx5Var;
        }
        yx5 yx5Var = new yx5();
        yx5Var.b = c;
        yx5Var.a = zx5Var;
        return yx5Var;
    }

    @Override // defpackage.ay5
    public final Object g() {
        Object obj = this.b;
        Object obj2 = c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                Object obj3 = this.b;
                if (obj3 != obj2) {
                    return obj3;
                }
                Object objG = this.a.g();
                Object obj4 = this.b;
                if (obj4 != obj2 && obj4 != objG) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + objG + ". This is likely due to a circular dependency.");
                }
                this.b = objG;
                this.a = null;
                return objG;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
