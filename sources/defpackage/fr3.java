package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fr3 extends jr3 {
    public c2 c;
    public int d;
    public int e;

    public fr3(long j, c2 c2Var) {
        super(j);
        this.c = c2Var;
    }

    @Override // defpackage.jr3
    public final void a(jr3 jr3Var) {
        synchronized (sg0.f) {
            jr3Var.getClass();
            this.c = ((fr3) jr3Var).c;
            this.d = ((fr3) jr3Var).d;
            this.e = ((fr3) jr3Var).e;
        }
    }

    @Override // defpackage.jr3
    public final jr3 b(long j) {
        return new fr3(j, this.c);
    }
}
