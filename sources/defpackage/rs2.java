package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rs2 {
    public int b;
    public int c;
    public long d = 0;
    public long e = ss2.a;
    public long f = 0;

    public int O() {
        return (int) (this.d & 4294967295L);
    }

    public int P() {
        return (int) (this.d >> 32);
    }

    public final void Q() {
        this.b = ll0.o((int) (this.d >> 32), dd0.g(this.e), dd0.e(this.e));
        int iO = ll0.o((int) (this.d & 4294967295L), dd0.f(this.e), dd0.d(this.e));
        this.c = iO;
        int i = this.b;
        long j = this.d;
        this.f = (((long) ((i - ((int) (j >> 32))) / 2)) << 32) | (4294967295L & ((long) ((iO - ((int) (j & 4294967295L))) / 2)));
    }

    public abstract void R(long j, float f, q81 q81Var);

    public final void S(long j) {
        if (as4.q(this.d, j)) {
            return;
        }
        this.d = j;
        Q();
    }

    public final void T(long j) {
        if (dd0.a(this.e, j)) {
            return;
        }
        this.e = j;
        Q();
    }
}
