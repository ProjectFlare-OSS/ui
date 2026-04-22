package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jt0 extends it0 {
    public final long[] d;

    /* JADX WARN: Illegal instructions before constructor call */
    public jt0(kt0 kt0Var) {
        long[] jArr = new long[10];
        long[] jArr2 = new long[10];
        long[] jArr3 = new long[10];
        long[] jArr4 = new long[10];
        super(jArr, jArr2, jArr4);
        this.d = jArr3;
        s15 s15Var = kt0Var.a;
        mk5.k0(jArr, (long[]) s15Var.c, (long[]) s15Var.b);
        mk5.j0(jArr2, (long[]) s15Var.c, (long[]) s15Var.b);
        System.arraycopy((long[]) s15Var.d, 0, jArr3, 0, 10);
        mk5.W(jArr4, kt0Var.b, mt0.b);
    }

    @Override // defpackage.it0
    public final void b(long[] jArr, long[] jArr2) {
        mk5.W(jArr, jArr2, this.d);
    }
}
