package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kq0 implements yy2 {
    public static final Object c = new Object();
    public volatile wy0 a;
    public volatile Object b;

    public static yy2 a(wy0 wy0Var) {
        if (wy0Var instanceof kq0) {
            return wy0Var;
        }
        kq0 kq0Var = new kq0();
        kq0Var.b = c;
        kq0Var.a = wy0Var;
        return kq0Var;
    }

    @Override // defpackage.zy2
    public final Object get() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.b;
                if (obj == obj3) {
                    obj = this.a.get();
                    Object obj4 = this.b;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.b = obj;
                    this.a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
