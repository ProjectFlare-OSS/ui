package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class go3 extends jr3 {
    public float c;

    public go3(long j, float f) {
        super(j);
        this.c = f;
    }

    @Override // defpackage.jr3
    public final void a(jr3 jr3Var) {
        jr3Var.getClass();
        this.c = ((go3) jr3Var).c;
    }

    @Override // defpackage.jr3
    public final jr3 b(long j) {
        return new go3(j, this.c);
    }
}
