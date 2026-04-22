package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public interface ar0 extends un0 {
    static /* synthetic */ void I(ar0 ar0Var, rw1 rw1Var, long j, long j2, float f, z34 z34Var, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        long j3 = j;
        ar0Var.j(rw1Var, j3, (i & 4) != 0 ? r(ar0Var.A(), j3) : j2, (i & 8) != 0 ? 1.0f : f, (i & 16) != 0 ? a01.f : z34Var, 3);
    }

    static /* synthetic */ void K(ar0 ar0Var, long j, float f, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = ar0Var.G();
        }
        ar0Var.h(j, f, j2, 3);
    }

    static long r(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (j2 & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    static /* synthetic */ void x(ar0 ar0Var, long j, long j2, long j3, float f, int i) {
        long j4 = (i & 2) != 0 ? 0L : j2;
        ar0Var.L(j, j4, (i & 4) != 0 ? r(ar0Var.A(), j4) : j3, (i & 8) != 0 ? 1.0f : f, a01.f, (i & 64) != 0 ? 3 : 0);
    }

    default long A() {
        return z().r();
    }

    void C(x03 x03Var, float f, long j, int i);

    void D(rw1 rw1Var, long j, long j2, float f);

    default long G() {
        return y25.m(z().r());
    }

    void L(long j, long j2, long j3, float f, z34 z34Var, int i);

    void h(long j, float f, long j2, int i);

    void j(ji3 ji3Var, long j, long j2, float f, z34 z34Var, int i);

    void m(long j, long j2, long j3, float f);

    void w(bf bfVar, ji3 ji3Var, float f, z34 z34Var, int i);

    s15 z();
}
