package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w02 implements tt1 {
    public final v02 b;

    public w02(v02 v02Var) {
        this.b = v02Var;
    }

    @Override // defpackage.tt1
    public final long B(tt1 tt1Var, long j) {
        return E(tt1Var, j);
    }

    @Override // defpackage.tt1
    public final long E(tt1 tt1Var, long j) {
        boolean z = tt1Var instanceof w02;
        v02 v02Var = this.b;
        if (!z) {
            v02 v02VarS = y25.s(v02Var);
            yf2 yf2Var = v02VarS.o;
            long jB = hh2.b(E(v02VarS.r, j), (4294967295L & ((long) Float.floatToRawIntBits((int) (v02VarS.p & 4294967295L)))) | (Float.floatToRawIntBits((int) (r5 >> 32)) << 32));
            if (!yf2Var.z0().o) {
                mk1.b("LayoutCoordinate operations are only valid when isAttached is true");
            }
            yf2Var.J0();
            yf2 yf2Var2 = yf2Var.q;
            if (yf2Var2 != null) {
                yf2Var = yf2Var2;
            }
            return hh2.c(jB, yf2Var.E(tt1Var, 0L));
        }
        v02 v02Var2 = ((w02) tt1Var).b;
        yf2 yf2Var3 = v02Var2.o;
        yf2Var3.J0();
        v02 v02VarX0 = v02Var.o.v0(yf2Var3).x0();
        if (v02VarX0 != null) {
            long jD = z34.D(z34.K(v02Var2.r0(v02VarX0, false), q74.S(j)), v02Var.r0(v02VarX0, false));
            return (((long) Float.floatToRawIntBits((int) (jD >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jD & 4294967295L))) & 4294967295L);
        }
        v02 v02VarS2 = y25.s(v02Var2);
        long jK = z34.K(z34.K(v02Var2.r0(v02VarS2, false), v02VarS2.p), q74.S(j));
        v02 v02VarS3 = y25.s(v02Var);
        long jD2 = z34.D(jK, z34.K(v02Var.r0(v02VarS3, false), v02VarS3.p));
        long jFloatToRawIntBits = Float.floatToRawIntBits((int) (jD2 >> 32));
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits((int) (jD2 & 4294967295L))) & 4294967295L;
        yf2 yf2Var4 = v02VarS3.o.q;
        yf2Var4.getClass();
        yf2 yf2Var5 = v02VarS2.o.q;
        yf2Var5.getClass();
        return yf2Var4.E(yf2Var5, jFloatToRawIntBits2 | (jFloatToRawIntBits << 32));
    }

    @Override // defpackage.tt1
    public final f23 H(tt1 tt1Var, boolean z) {
        return this.b.o.H(tt1Var, z);
    }

    @Override // defpackage.tt1
    public final long a(long j) {
        return this.b.o.a(hh2.c(j, b()));
    }

    public final long b() {
        v02 v02Var = this.b;
        v02 v02VarS = y25.s(v02Var);
        return hh2.b(E(v02VarS.r, 0L), v02Var.o.E(v02VarS.o, 0L));
    }

    @Override // defpackage.tt1
    public final boolean g() {
        return this.b.o.z0().o;
    }

    @Override // defpackage.tt1
    public final long k() {
        v02 v02Var = this.b;
        return (((long) v02Var.b) << 32) | (((long) v02Var.c) & 4294967295L);
    }

    @Override // defpackage.tt1
    public final long o(long j) {
        return this.b.o.o(hh2.c(0L, b()));
    }

    @Override // defpackage.tt1
    public final tt1 s() {
        v02 v02VarX0;
        if (!g()) {
            mk1.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        yf2 yf2Var = ((yf2) this.b.o.o.F.e).q;
        if (yf2Var == null || (v02VarX0 = yf2Var.x0()) == null) {
            return null;
        }
        return v02VarX0.r;
    }
}
