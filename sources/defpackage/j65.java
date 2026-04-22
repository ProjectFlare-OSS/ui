package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j65 extends k65 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ k65 e;

    public j65(k65 k65Var, int i, int i2) {
        this.e = k65Var;
        this.c = i;
        this.d = i2;
    }

    @Override // defpackage.e65
    public final int b() {
        return this.e.c() + this.c + this.d;
    }

    @Override // defpackage.e65
    public final int c() {
        return this.e.c() + this.c;
    }

    @Override // defpackage.e65
    public final boolean e() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        w22.A(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // defpackage.e65
    public final Object[] k() {
        return this.e.k();
    }

    @Override // defpackage.k65, java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final k65 subList(int i, int i2) {
        w22.D(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
