package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r43 extends uj1 {
    public final transient sj1 d;
    public final transient s43 e;

    public r43(sj1 sj1Var, s43 s43Var) {
        this.d = sj1Var;
        this.e = s43Var;
    }

    @Override // defpackage.uj1, defpackage.lj1
    public final qj1 a() {
        return this.e;
    }

    @Override // defpackage.lj1
    public final int b(Object[] objArr) {
        return this.e.b(objArr);
    }

    @Override // defpackage.lj1, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.d.get(obj) != null;
    }

    @Override // defpackage.lj1
    public final boolean k() {
        return true;
    }

    @Override // defpackage.lj1
    /* JADX INFO: renamed from: o */
    public final g54 iterator() {
        return this.e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return ((t43) this.d).f;
    }
}
