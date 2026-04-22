package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h35 extends k35 {
    public final transient int e;
    public final transient int f;
    public final /* synthetic */ k35 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h35(k35 k35Var, int i, int i2) {
        super(0);
        this.g = k35Var;
        this.e = i;
        this.f = i2;
    }

    @Override // defpackage.t25
    public final Object[] c() {
        return this.g.c();
    }

    @Override // defpackage.t25
    public final int d() {
        return this.g.d() + this.e;
    }

    @Override // defpackage.t25
    public final int e() {
        return this.g.d() + this.e + this.f;
    }

    @Override // java.util.List
    public final Object get(int i) {
        w22.C(i, this.f);
        return this.g.get(i + this.e);
    }

    @Override // defpackage.k35, java.util.List
    /* JADX INFO: renamed from: q */
    public final k35 subList(int i, int i2) {
        w22.E(i, i2, this.f);
        int i3 = this.e;
        return this.g.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f;
    }
}
