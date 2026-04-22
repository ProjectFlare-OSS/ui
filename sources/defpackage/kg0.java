package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kg0 extends c73 {
    public final c73 b;
    public final q13 c;
    public final /* synthetic */ lg0 d;

    public kg0(lg0 lg0Var, c73 c73Var, q13 q13Var) {
        this.d = lg0Var;
        this.b = c73Var;
        this.c = q13Var;
    }

    @Override // defpackage.c73, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.close();
        this.d.b.remove(this.c);
    }

    @Override // defpackage.c73
    public final long d() {
        return this.b.d();
    }

    @Override // defpackage.c73
    public final e72 e() {
        return this.b.e();
    }

    @Override // defpackage.c73
    public final px h() {
        return this.b.h();
    }
}
