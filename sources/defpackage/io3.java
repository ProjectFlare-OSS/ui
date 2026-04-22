package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class io3 extends jr3 {
    public long c;

    public io3(long j, long j2) {
        super(j);
        this.c = j2;
    }

    @Override // defpackage.jr3
    public final void a(jr3 jr3Var) {
        jr3Var.getClass();
        this.c = ((io3) jr3Var).c;
    }

    @Override // defpackage.jr3
    public final jr3 b(long j) {
        return new io3(j, this.c);
    }
}
