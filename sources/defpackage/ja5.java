package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ja5 extends ma5 {
    public final transient int e;
    public final transient int f;
    public final /* synthetic */ ma5 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja5(ma5 ma5Var, int i, int i2) {
        super(1);
        this.g = ma5Var;
        this.e = i;
        this.f = i2;
    }

    @Override // defpackage.t25
    public final int b() {
        return this.g.d() + this.e + this.f;
    }

    @Override // defpackage.t25
    public final int d() {
        return this.g.d() + this.e;
    }

    @Override // java.util.List
    public final Object get(int i) {
        nl1.Q(i, this.f);
        return this.g.get(i + this.e);
    }

    @Override // defpackage.t25
    public final Object[] k() {
        return this.g.k();
    }

    @Override // defpackage.ma5, java.util.List
    /* JADX INFO: renamed from: p */
    public final ma5 subList(int i, int i2) {
        nl1.S(i, i2, this.f);
        int i3 = this.e;
        return this.g.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f;
    }
}
