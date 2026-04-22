package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g81 extends RuntimeException {
    public final h81 a;
    public final Throwable b;

    public g81(h81 h81Var, Throwable th) {
        super(th);
        this.a = h81Var;
        this.b = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.b;
    }
}
