package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ko3 extends jr3 {
    public Object c;

    public ko3(Object obj, long j) {
        super(j);
        this.c = obj;
    }

    @Override // defpackage.jr3
    public final void a(jr3 jr3Var) {
        jr3Var.getClass();
        this.c = ((ko3) jr3Var).c;
    }

    @Override // defpackage.jr3
    public final jr3 b(long j) {
        return new ko3(this.c, fo3.j().g());
    }
}
