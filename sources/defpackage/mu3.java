package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mu3 implements ku3 {
    public static final tk3 c = new tk3(2);
    public volatile ku3 a;
    public Object b;

    @Override // defpackage.ku3
    public final Object get() {
        ku3 ku3Var = this.a;
        tk3 tk3Var = c;
        if (ku3Var != tk3Var) {
            synchronized (this) {
                try {
                    if (this.a != tk3Var) {
                        Object obj = this.a.get();
                        this.b = obj;
                        this.a = tk3Var;
                        return obj;
                    }
                } finally {
                }
            }
        }
        return this.b;
    }

    public final String toString() {
        Object obj = this.a;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == c) {
            obj = "<supplier that returned " + this.b + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
