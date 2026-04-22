package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ho3 extends jr3 {
    public int c;

    public ho3(int i, long j) {
        super(j);
        this.c = i;
    }

    @Override // defpackage.jr3
    public final void a(jr3 jr3Var) {
        jr3Var.getClass();
        this.c = ((ho3) jr3Var).c;
    }

    @Override // defpackage.jr3
    public final jr3 b(long j) {
        return new ho3(this.c, j);
    }
}
