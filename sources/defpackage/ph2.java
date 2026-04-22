package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ph2 extends c73 {
    public final e72 b;
    public final long c;

    public ph2(e72 e72Var, long j) {
        this.b = e72Var;
        this.c = j;
    }

    @Override // defpackage.c73
    public final long d() {
        return this.c;
    }

    @Override // defpackage.c73
    public final e72 e() {
        return this.b;
    }

    @Override // defpackage.c73
    public final px h() {
        throw new IllegalStateException("Cannot read raw response body of a converted body.");
    }
}
