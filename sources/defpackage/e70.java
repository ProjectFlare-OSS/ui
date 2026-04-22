package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e70 implements x92 {
    public final x92 a;
    public final x92 b;

    public e70(x92 x92Var, x92 x92Var2) {
        this.a = x92Var;
        this.b = x92Var2;
    }

    @Override // defpackage.x92
    public final boolean a(q81 q81Var) {
        return this.a.a(q81Var) && this.b.a(q81Var);
    }

    @Override // defpackage.x92
    public final Object b(Object obj, e91 e91Var) {
        return this.b.b(this.a.b(obj, e91Var), e91Var);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e70)) {
            return false;
        }
        e70 e70Var = (e70) obj;
        return this.a.equals(e70Var.a) && um1.d(this.b, e70Var.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public final String toString() {
        return s82.t(new StringBuilder("["), (String) b("", d70.j), ']');
    }
}
