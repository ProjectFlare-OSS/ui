package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qg2 implements er1 {
    public final er1 a;
    public final og3 b;

    public qg2(er1 er1Var) {
        er1Var.getClass();
        this.a = er1Var;
        this.b = new og3(er1Var.d());
    }

    @Override // defpackage.er1
    public final Object a(v6 v6Var) {
        v6Var.getClass();
        if (v6Var.k()) {
            return v6Var.n(this.a);
        }
        return null;
    }

    @Override // defpackage.er1
    public final void b(m00 m00Var, Object obj) {
        if (obj != null) {
            m00Var.k(this.a, obj);
        } else {
            m00Var.h();
        }
    }

    @Override // defpackage.er1
    public final ng3 d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && qg2.class == obj.getClass() && um1.d(this.a, ((qg2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
