package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k01 {
    public final float A;
    public final float B;
    public final long C;
    public final long D;
    public final long E;
    public final long F;
    public final long G;
    public final long H;
    public final long I;
    public final long J;
    public final long K;
    public final long L;
    public final long M;
    public final long N;
    public final long O;
    public final long P;
    public final long Q;
    public final long R;
    public final long S;
    public final long T;
    public final long U;
    public final long V;
    public final long W;
    public final float X;
    public final float Y;
    public final float Z;
    public final float a;
    public final float a0;
    public final float b;
    public final float b0;
    public final int c;
    public final boolean c0;
    public final int d;
    public final long d0;
    public final boolean e;
    public final long e0;
    public final float f;
    public final long f0;
    public final float g;
    public final long g0;
    public final float h;
    public final long h0;
    public final float i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final float o;
    public final float p;
    public final float q;
    public final int r;
    public final float s;
    public final float t;
    public final int u;
    public final float v;
    public final int w;
    public final int x;
    public final float y;
    public final float z;

    static {
        new k01(24, 120, 4, 10, 6, 4, -13762573);
        new k01(60, 300, 8, 18, 10, 8, -13762573);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public k01(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        int i8 = (i7 & 4) != 0 ? 60 : i;
        int i9 = (i7 & 8) != 0 ? 80 : i2;
        int i10 = (i7 & 131072) != 0 ? 5 : i3;
        int i11 = (i7 & 1048576) != 0 ? 14 : i4;
        int i12 = (i7 & 4194304) != 0 ? 8 : i5;
        int i13 = (i7 & 8388608) != 0 ? 6 : i6;
        long jD = wx4.d(1.0f, 0.7f, 0.2f, 0.0f, 24);
        long jD2 = wx4.d(1.0f, 1.0f, 1.0f, 0.0f, 16);
        long jF = rd.f(jD, -15.0f);
        long jF2 = rd.f(jD, 20.0f);
        long jB = s50.b(rd.e(jD, 0.5f), 0.3f);
        long j = s50.e;
        this(100.0f, 200.0f, i8, i9, true, 2.0f, 0.15f, 0.22f, 0.25f, 10, 15, 15, 15, 6, 1000.0f, 0.3f, 7.0E-5f, i10, 0.3f, 0.8f, i11, 0.09f, i12, i13, 80.0f, 3.0f, 30.0f, 6.0f, jD, jD2, jF, jD, jF2, jB, j, j, wx4.c(4278584064L), wx4.d(1.0f, 0.42f, 0.05f, 0.0f, 24), wx4.d(0.7f, 0.15f, 0.0f, 0.0f, 24), wx4.c(4280953386L), wx4.c(4279900698L), wx4.c(4279176975L), wx4.d(0.05f, 0.03f, 0.02f, 0.0f, 24), wx4.d(1.0f, 0.65f, 0.15f, 0.4f, 16), wx4.d(1.0f, 1.0f, 1.0f, 0.95f, 16), wx4.d(1.0f, 0.95f, 0.6f, 0.5f, 16), wx4.d(1.0f, 0.92f, 0.6f, 0.9f, 16), wx4.d(1.0f, 1.0f, 0.85f, 0.0f, 24), wx4.d(1.0f, 0.45f, 0.0f, 0.0f, 24), 0.25f, 0.15f, 0.01f, 0.2f, 0.1f, true);
    }

    public static k01 a(k01 k01Var, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, boolean z, int i, int i2) {
        int i3;
        long j15;
        float f = k01Var.a;
        float f2 = k01Var.b;
        int i4 = k01Var.c;
        int i5 = k01Var.d;
        boolean z2 = k01Var.e;
        float f3 = k01Var.f;
        float f4 = k01Var.g;
        float f5 = k01Var.h;
        float f6 = k01Var.i;
        int i6 = k01Var.j;
        int i7 = k01Var.k;
        int i8 = k01Var.l;
        int i9 = k01Var.m;
        int i10 = k01Var.n;
        float f7 = k01Var.o;
        float f8 = k01Var.p;
        float f9 = k01Var.q;
        int i11 = k01Var.r;
        float f10 = k01Var.s;
        float f11 = k01Var.t;
        int i12 = k01Var.u;
        float f12 = k01Var.v;
        int i13 = k01Var.w;
        int i14 = k01Var.x;
        float f13 = k01Var.y;
        float f14 = k01Var.z;
        float f15 = k01Var.A;
        float f16 = k01Var.B;
        if ((i & 268435456) != 0) {
            i3 = i4;
            j15 = k01Var.C;
        } else {
            i3 = i4;
            j15 = j;
        }
        long j16 = j15;
        long j17 = (i & 536870912) != 0 ? k01Var.D : j2;
        long j18 = (i & 1073741824) != 0 ? k01Var.E : j3;
        long j19 = (i & Integer.MIN_VALUE) != 0 ? k01Var.F : j4;
        long j20 = (i2 & 1) != 0 ? k01Var.G : j5;
        long j21 = (i2 & 2) != 0 ? k01Var.H : j6;
        long j22 = (i2 & 4) != 0 ? k01Var.I : j7;
        long j23 = (i2 & 8) != 0 ? k01Var.J : j8;
        long j24 = k01Var.K;
        long j25 = (i2 & 32) != 0 ? k01Var.L : j9;
        long j26 = (i2 & 64) != 0 ? k01Var.M : j10;
        long j27 = k01Var.N;
        long j28 = k01Var.O;
        long j29 = k01Var.P;
        long j30 = k01Var.Q;
        long j31 = (i2 & 2048) != 0 ? k01Var.R : j11;
        long j32 = k01Var.S;
        long j33 = k01Var.T;
        long j34 = (i2 & 16384) != 0 ? k01Var.U : j12;
        long j35 = (32768 & i2) != 0 ? k01Var.V : j13;
        long j36 = (65536 & i2) != 0 ? k01Var.W : j14;
        float f17 = k01Var.X;
        float f18 = k01Var.Y;
        float f19 = k01Var.Z;
        float f20 = k01Var.a0;
        float f21 = k01Var.b0;
        boolean z3 = (i2 & 4194304) != 0 ? k01Var.c0 : z;
        k01Var.getClass();
        return new k01(f, f2, i3, i5, z2, f3, f4, f5, f6, i6, i7, i8, i9, i10, f7, f8, f9, i11, f10, f11, i12, f12, i13, i14, f13, f14, f15, f16, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, f17, f18, f19, f20, f21, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k01)) {
            return false;
        }
        k01 k01Var = (k01) obj;
        return pq0.a(this.a, k01Var.a) && pq0.a(this.b, k01Var.b) && this.c == k01Var.c && this.d == k01Var.d && this.e == k01Var.e && Float.compare(this.f, k01Var.f) == 0 && Float.compare(this.g, k01Var.g) == 0 && Float.compare(this.h, k01Var.h) == 0 && Float.compare(this.i, k01Var.i) == 0 && this.j == k01Var.j && this.k == k01Var.k && this.l == k01Var.l && this.m == k01Var.m && this.n == k01Var.n && Float.compare(this.o, k01Var.o) == 0 && Float.compare(this.p, k01Var.p) == 0 && Float.compare(this.q, k01Var.q) == 0 && this.r == k01Var.r && Float.compare(this.s, k01Var.s) == 0 && Float.compare(this.t, k01Var.t) == 0 && this.u == k01Var.u && Float.compare(this.v, k01Var.v) == 0 && this.w == k01Var.w && this.x == k01Var.x && Float.compare(this.y, k01Var.y) == 0 && Float.compare(this.z, k01Var.z) == 0 && Float.compare(this.A, k01Var.A) == 0 && Float.compare(this.B, k01Var.B) == 0 && s50.c(this.C, k01Var.C) && s50.c(this.D, k01Var.D) && s50.c(this.E, k01Var.E) && s50.c(this.F, k01Var.F) && s50.c(this.G, k01Var.G) && s50.c(this.H, k01Var.H) && s50.c(this.I, k01Var.I) && s50.c(this.J, k01Var.J) && s50.c(this.K, k01Var.K) && s50.c(this.L, k01Var.L) && s50.c(this.M, k01Var.M) && s50.c(this.N, k01Var.N) && s50.c(this.O, k01Var.O) && s50.c(this.P, k01Var.P) && s50.c(this.Q, k01Var.Q) && s50.c(this.R, k01Var.R) && s50.c(this.S, k01Var.S) && s50.c(this.T, k01Var.T) && s50.c(this.U, k01Var.U) && s50.c(this.V, k01Var.V) && s50.c(this.W, k01Var.W) && Float.compare(this.X, k01Var.X) == 0 && Float.compare(this.Y, k01Var.Y) == 0 && Float.compare(this.Z, k01Var.Z) == 0 && Float.compare(this.a0, k01Var.a0) == 0 && Float.compare(this.b0, k01Var.b0) == 0 && this.c0 == k01Var.c0;
    }

    public final int hashCode() {
        int iJ = s82.j(s82.j(s82.j(s82.j(pk4.e(this.x, pk4.e(this.w, s82.j(pk4.e(this.u, s82.j(s82.j(pk4.e(this.r, s82.j(s82.j(s82.j(pk4.e(this.n, pk4.e(this.m, pk4.e(this.l, pk4.e(this.k, pk4.e(this.j, s82.j(s82.j(s82.j(s82.j(nm4.e(pk4.e(this.d, pk4.e(this.c, s82.j(Float.hashCode(this.a) * 31, this.b, 31), 31), 31), 31, this.e), this.f, 31), this.g, 31), this.h, 31), this.i, 31), 31), 31), 31), 31), 31), this.o, 31), this.p, 31), this.q, 31), 31), this.s, 31), this.t, 31), 31), this.v, 31), 31), 31), this.y, 31), this.z, 31), this.A, 31), this.B, 31);
        int i = s50.g;
        return Boolean.hashCode(this.c0) + s82.j(s82.j(s82.j(s82.j(s82.j(pk4.h(pk4.h(pk4.h(pk4.h(pk4.h(pk4.h(pk4.h(pk4.h(pk4.h(pk4.h(pk4.h(pk4.h(pk4.h(pk4.h(pk4.h(pk4.h(pk4.h(pk4.h(pk4.h(pk4.h(pk4.h(iJ, this.C, 31), this.D, 31), this.E, 31), this.F, 31), this.G, 31), this.H, 31), this.I, 31), this.J, 31), this.K, 31), this.L, 31), this.M, 31), this.N, 31), this.O, 31), this.P, 31), this.Q, 31), this.R, 31), this.S, 31), this.T, 31), this.U, 31), this.V, 31), this.W, 31), this.X, 31), this.Y, 31), this.Z, 31), this.a0, 31), this.b0, 31);
    }

    public final String toString() {
        String strB = pq0.b(this.a);
        String strB2 = pq0.b(this.b);
        String strI = s50.i(this.C);
        String strI2 = s50.i(this.D);
        String strI3 = s50.i(this.E);
        String strI4 = s50.i(this.F);
        String strI5 = s50.i(this.G);
        String strI6 = s50.i(this.H);
        String strI7 = s50.i(this.I);
        String strI8 = s50.i(this.J);
        String strI9 = s50.i(this.K);
        String strI10 = s50.i(this.L);
        String strI11 = s50.i(this.M);
        String strI12 = s50.i(this.N);
        String strI13 = s50.i(this.O);
        String strI14 = s50.i(this.P);
        String strI15 = s50.i(this.Q);
        String strI16 = s50.i(this.R);
        String strI17 = s50.i(this.S);
        String strI18 = s50.i(this.T);
        String strI19 = s50.i(this.U);
        String strI20 = s50.i(this.V);
        String strI21 = s50.i(this.W);
        StringBuilder sbT = pk4.t("FireProgressBarConfig(width=", strB, ", height=", strB2, ", targetFps=");
        sbT.append(this.c);
        sbT.append(", maxParticles=");
        sbT.append(this.d);
        sbT.append(", pauseWhenInvisible=");
        sbT.append(this.e);
        sbT.append(", flameSpawnMultiplier=");
        sbT.append(this.f);
        sbT.append(", emberProbability=");
        sbT.append(this.g);
        sbT.append(", smokeProbability=");
        sbT.append(this.h);
        sbT.append(", sparkProbability=");
        sbT.append(this.i);
        sbT.append(", maxFlameParticles=");
        sbT.append(this.j);
        sbT.append(", maxEmberParticles=");
        sbT.append(this.k);
        sbT.append(", maxSmokeParticles=");
        sbT.append(this.l);
        sbT.append(", maxSmokePuffParticles=");
        sbT.append(this.m);
        sbT.append(", maxSparkParticles=");
        sbT.append(this.n);
        sbT.append(", windFrequency=");
        sbT.append(this.o);
        sbT.append(", windAmplitude=");
        sbT.append(this.p);
        sbT.append(", gravity=");
        sbT.append(this.q);
        sbT.append(", flameTongueCount=");
        sbT.append(this.r);
        sbT.append(", flameBaseAlpha=");
        sbT.append(this.s);
        sbT.append(", flameMaxAlpha=");
        sbT.append(this.t);
        sbT.append(", coalCount=");
        sbT.append(this.u);
        sbT.append(", coalBedHeightRatio=");
        sbT.append(this.v);
        sbT.append(", ashPileCount=");
        sbT.append(this.w);
        sbT.append(", coldCoalCount=");
        sbT.append(this.x);
        sbT.append(", progressIndicatorHeight=");
        sbT.append(this.y);
        sbT.append(", progressLineWidth=");
        sbT.append(this.z);
        sbT.append(", progressMarkerWidth=");
        sbT.append(this.A);
        sbT.append(", progressMarkerStrokeWidth=");
        sbT.append(this.B);
        sbT.append(", baseFireColor=");
        pk4.u(sbT, strI, ", flameColorTop=", strI2, ", flameColorUpper=");
        pk4.u(sbT, strI3, ", flameColorMiddle=", strI4, ", flameColorBottom=");
        pk4.u(sbT, strI5, ", baseHeatGlowColor=", strI6, ", backgroundTop=");
        pk4.u(sbT, strI7, ", backgroundBottom=", strI8, ", coalBedBase=");
        pk4.u(sbT, strI9, ", coalHotCenter=", strI10, ", coalHotEdge=");
        pk4.u(sbT, strI11, ", ashTop=", strI12, ", ashMiddle=");
        pk4.u(sbT, strI13, ", ashBottom=", strI14, ", coldCoal=");
        pk4.u(sbT, strI15, ", progressGlowColor=", strI16, ", progressCoreColor=");
        pk4.u(sbT, strI17, ", progressEdgeColor=", strI18, ", progressMarkerColor=");
        pk4.u(sbT, strI19, ", sparkColor=", strI20, ", emberColor=");
        sbT.append(strI21);
        sbT.append(", smokeBaseGray=");
        sbT.append(this.X);
        sbT.append(", smokeGrayVariation=");
        sbT.append(this.Y);
        sbT.append(", fireActiveThreshold=");
        sbT.append(this.Z);
        sbT.append(", ashVisibleThreshold=");
        sbT.append(this.a0);
        sbT.append(", extinguishedSmokeProbability=");
        sbT.append(this.b0);
        sbT.append(", particlesEnabled=");
        return s82.u(sbT, this.c0, ")");
    }

    public k01(float f, float f2, int i, int i2, boolean z, float f3, float f4, float f5, float f6, int i3, int i4, int i5, int i6, int i7, float f7, float f8, float f9, int i8, float f10, float f11, int i9, float f12, int i10, int i11, float f13, float f14, float f15, float f16, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, float f17, float f18, float f19, float f20, float f21, boolean z2) {
        this.a = f;
        this.b = f2;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = f3;
        this.g = f4;
        this.h = f5;
        this.i = f6;
        this.j = i3;
        this.k = i4;
        this.l = i5;
        this.m = i6;
        this.n = i7;
        this.o = f7;
        this.p = f8;
        this.q = f9;
        this.r = i8;
        this.s = f10;
        this.t = f11;
        this.u = i9;
        this.v = f12;
        this.w = i10;
        this.x = i11;
        this.y = f13;
        this.z = f14;
        this.A = f15;
        this.B = f16;
        this.C = j;
        this.D = j2;
        this.E = j3;
        this.F = j4;
        this.G = j5;
        this.H = j6;
        this.I = j7;
        this.J = j8;
        this.K = j9;
        this.L = j10;
        this.M = j11;
        this.N = j12;
        this.O = j13;
        this.P = j14;
        this.Q = j15;
        this.R = j16;
        this.S = j17;
        this.T = j18;
        this.U = j19;
        this.V = j20;
        this.W = j21;
        this.X = f17;
        this.Y = f18;
        this.Z = f19;
        this.a0 = f20;
        this.b0 = f21;
        this.c0 = z2;
        this.d0 = 1000 / ((long) i);
        this.e0 = rd.e(j, 1.15f);
        this.f0 = j;
        this.g0 = rd.e(j, 0.6f);
        this.h0 = rd.e(j, 0.35f);
    }
}
