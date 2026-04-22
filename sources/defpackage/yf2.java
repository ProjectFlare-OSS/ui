package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.view.ViewParent;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yf2 extends t02 implements p52, tt1, ul2 {
    public static final t73 M;
    public static final rt1 N;
    public static final z51 O;
    public static final u11 P;
    public float A;
    public kc2 B;
    public rt1 C;
    public boolean E;
    public boolean F;
    public mc1 G;
    public xz H;
    public vd I;
    public boolean K;
    public tl2 L;
    public final du1 o;
    public yf2 p;
    public yf2 q;
    public boolean r;
    public boolean s;
    public q81 t;
    public un0 u;
    public ut1 v;
    public s02 x;
    public dc2 y;
    public float w = 0.8f;
    public long z = 0;
    public k23 D = wx4.b;
    public final vf2 J = new vf2(this, 1);

    static {
        t73 t73Var = new t73();
        t73Var.c = 1.0f;
        t73Var.d = 1.0f;
        t73Var.e = 1.0f;
        long j = pc1.a;
        t73Var.g = j;
        t73Var.h = j;
        t73Var.i = 8.0f;
        t73Var.j = w14.a;
        t73Var.k = wx4.b;
        t73Var.m = 9205357640488583168L;
        t73Var.n = new vn0(1.0f, 1.0f);
        t73Var.o = ut1.a;
        t73Var.p = 3;
        M = t73Var;
        N = new rt1();
        O = new z51(11);
        P = new u11(12);
    }

    public yf2(du1 du1Var) {
        this.o = du1Var;
        this.u = du1Var.y;
        this.v = du1Var.z;
    }

    public final w92 A0(int i) {
        boolean zE = zf2.e(i);
        w92 w92VarZ0 = z0();
        if (!zE && (w92VarZ0 = w92VarZ0.f) == null) {
            return null;
        }
        for (w92 w92VarB0 = B0(zE); w92VarB0 != null && (w92VarB0.e & i) != 0; w92VarB0 = w92VarB0.g) {
            if ((w92VarB0.d & i) != 0) {
                return w92VarB0;
            }
            if (w92VarB0 == w92VarZ0) {
                return null;
            }
        }
        return null;
    }

    @Override // defpackage.tt1
    public final long B(tt1 tt1Var, long j) {
        return E(tt1Var, j);
    }

    public final w92 B0(boolean z) {
        w92 w92VarZ0;
        eo eoVar = this.o.F;
        if (((yf2) eoVar.e) == this) {
            return (w92) eoVar.g;
        }
        yf2 yf2Var = this.q;
        if (!z) {
            if (yf2Var != null) {
                return yf2Var.z0();
            }
            return null;
        }
        if (yf2Var == null || (w92VarZ0 = yf2Var.z0()) == null) {
            return null;
        }
        return w92VarZ0.g;
    }

    public final void C0(w92 w92Var, uf2 uf2Var, long j, hf1 hf1Var, int i, boolean z) {
        if (w92Var == null) {
            F0(uf2Var, j, hf1Var, i, z);
            return;
        }
        int i2 = hf1Var.c;
        ec2 ec2Var = hf1Var.a;
        hf1Var.b(i2 + 1, ec2Var.b);
        hf1Var.c++;
        ec2Var.a(w92Var);
        hf1Var.b.a(rd.a(-1.0f, z, false));
        C0(y25.g(w92Var, uf2Var.d()), uf2Var, j, hf1Var, i, z);
        hf1Var.c = i2;
    }

    public final void D0(w92 w92Var, uf2 uf2Var, long j, hf1 hf1Var, int i, boolean z, float f) {
        if (w92Var == null) {
            F0(uf2Var, j, hf1Var, i, z);
            return;
        }
        int i2 = hf1Var.c;
        ec2 ec2Var = hf1Var.a;
        hf1Var.b(i2 + 1, ec2Var.b);
        hf1Var.c++;
        ec2Var.a(w92Var);
        hf1Var.b.a(rd.a(f, z, false));
        O0(y25.g(w92Var, uf2Var.d()), uf2Var, j, hf1Var, i, z, f, true);
        hf1Var.c = i2;
    }

    @Override // defpackage.tt1
    public final long E(tt1 tt1Var, long j) {
        yf2 yf2Var;
        boolean z = tt1Var instanceof w02;
        if (z) {
            w02 w02Var = (w02) tt1Var;
            w02Var.b.o.J0();
            return w02Var.E(this, j ^ (-9223372034707292160L)) ^ (-9223372034707292160L);
        }
        w02 w02Var2 = z ? (w02) tt1Var : null;
        if (w02Var2 == null || (yf2Var = w02Var2.b.o) == null) {
            tt1Var.getClass();
            yf2Var = (yf2) tt1Var;
        }
        yf2Var.J0();
        yf2 yf2VarV0 = v0(yf2Var);
        while (yf2Var != yf2VarV0) {
            tl2 tl2Var = yf2Var.L;
            if (tl2Var != null) {
                oc1 oc1Var = (oc1) tl2Var;
                float[] fArrB = oc1Var.b();
                if (!oc1Var.s) {
                    j = sg0.J(fArrB, j);
                }
            }
            j = q74.K(j, yf2Var.z);
            yf2Var = yf2Var.q;
            yf2Var.getClass();
        }
        return p0(yf2VarV0, j);
    }

    public final void E0(uf2 uf2Var, long j, hf1 hf1Var, int i, boolean z) {
        boolean z2;
        boolean z3;
        w92 w92VarA0 = A0(uf2Var.d());
        if (!X0(j)) {
            if (i == 1) {
                float fR0 = r0(j, y0());
                if ((Float.floatToRawIntBits(fR0) & Integer.MAX_VALUE) < 2139095040) {
                    if (hf1Var.c != hf1Var.a.b - 1) {
                        if (nl1.m(hf1Var.a(), rd.a(fR0, false, false)) <= 0) {
                            return;
                        }
                    }
                    D0(w92VarA0, uf2Var, j, hf1Var, i, false, fR0);
                    return;
                }
                return;
            }
            return;
        }
        if (w92VarA0 == null) {
            F0(uf2Var, j, hf1Var, i, z);
            return;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        if (fIntBitsToFloat >= 0.0f && fIntBitsToFloat2 >= 0.0f && fIntBitsToFloat < P() && fIntBitsToFloat2 < O()) {
            C0(w92VarA0, uf2Var, j, hf1Var, i, z);
            return;
        }
        float fR02 = i == 1 ? r0(j, y0()) : Float.POSITIVE_INFINITY;
        if ((Float.floatToRawIntBits(fR02) & Integer.MAX_VALUE) < 2139095040) {
            if (hf1Var.c != hf1Var.a.b - 1) {
                z2 = z;
                if (nl1.m(hf1Var.a(), rd.a(fR02, z2, false)) > 0) {
                }
                O0(w92VarA0, uf2Var, j, hf1Var, i, z2, fR02, z3);
            }
            z2 = z;
            z3 = true;
            O0(w92VarA0, uf2Var, j, hf1Var, i, z2, fR02, z3);
        }
        z2 = z;
        z3 = false;
        O0(w92VarA0, uf2Var, j, hf1Var, i, z2, fR02, z3);
    }

    public void F0(uf2 uf2Var, long j, hf1 hf1Var, int i, boolean z) {
        yf2 yf2Var = this.p;
        if (yf2Var != null) {
            yf2Var.E0(uf2Var, yf2Var.w0(j), hf1Var, i, z);
        }
    }

    public final void G0() {
        tl2 tl2Var = this.L;
        if (tl2Var != null) {
            ((oc1) tl2Var).c();
            return;
        }
        yf2 yf2Var = this.q;
        if (yf2Var != null) {
            yf2Var.G0();
        }
    }

    @Override // defpackage.tt1
    public final f23 H(tt1 tt1Var, boolean z) {
        yf2 yf2Var;
        if (!z0().o) {
            mk1.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!tt1Var.g()) {
            mk1.b("LayoutCoordinates " + tt1Var + " is not attached!");
        }
        w02 w02Var = tt1Var instanceof w02 ? (w02) tt1Var : null;
        if (w02Var == null || (yf2Var = w02Var.b.o) == null) {
            yf2Var = (yf2) tt1Var;
        }
        yf2Var.J0();
        yf2 yf2VarV0 = v0(yf2Var);
        kc2 kc2Var = this.B;
        if (kc2Var == null) {
            kc2Var = new kc2();
            this.B = kc2Var;
        }
        kc2Var.a = 0.0f;
        kc2Var.b = 0.0f;
        kc2Var.c = (int) (tt1Var.k() >> 32);
        kc2Var.d = (int) (tt1Var.k() & 4294967295L);
        while (yf2Var != yf2VarV0) {
            yf2Var.R0(kc2Var, z, false);
            if (kc2Var.b()) {
                return f23.e;
            }
            yf2Var = yf2Var.q;
            yf2Var.getClass();
        }
        o0(yf2VarV0, kc2Var, z);
        return new f23(kc2Var.a, kc2Var.b, kc2Var.c, kc2Var.d);
    }

    public final boolean H0() {
        if (this.L != null && this.w <= 0.0f) {
            return true;
        }
        yf2 yf2Var = this.q;
        if (yf2Var != null) {
            return yf2Var.H0();
        }
        return false;
    }

    public final long I0(long j) {
        if (!z0().o) {
            mk1.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        J0();
        while (this != null) {
            du1 du1Var = this.o;
            if (this == ((yf2) du1Var.F.e) && !du1Var.d) {
                long jB = rx.M(du1Var).getRectManager().b(du1Var);
                if (!z34.r(jB, 9223372034707292159L)) {
                    return q74.K(j, jB);
                }
            }
            tl2 tl2Var = this.L;
            if (tl2Var != null) {
                oc1 oc1Var = (oc1) tl2Var;
                float[] fArrB = oc1Var.b();
                if (!oc1Var.s) {
                    j = sg0.J(fArrB, j);
                }
            }
            j = q74.K(j, this.z);
            this = this.q;
        }
        return j;
    }

    public final void J0() {
        this.o.G.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [w92] */
    /* JADX WARN: Type inference failed for: r8v7, types: [w92] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [wc2] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [wc2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void K0() {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf2.K0():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [w92] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [w92] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [wc2] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [wc2] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final void L0() {
        boolean zE = zf2.e(4194304);
        w92 w92VarZ0 = z0();
        if (!zE && (w92VarZ0 = w92VarZ0.f) == null) {
            return;
        }
        for (w92 w92VarB0 = B0(zE); w92VarB0 != null && (w92VarB0.e & 4194304) != 0; w92VarB0 = w92VarB0.g) {
            if ((w92VarB0.d & 4194304) != 0) {
                ?? G = w92VarB0;
                ?? wc2Var = 0;
                while (G != 0) {
                    if (G instanceof st1) {
                        ((st1) G).b(this);
                    } else if ((G.d & 4194304) != 0 && (G instanceof hn0)) {
                        int i = 0;
                        w92 w92Var = null;
                        G = G;
                        wc2Var = wc2Var;
                        while (w92Var != null) {
                            if ((w92Var.d & 4194304) != 0) {
                                i++;
                                wc2Var = wc2Var;
                                if (i == 1) {
                                    G = w92Var;
                                } else {
                                    if (wc2Var == 0) {
                                        wc2Var = new wc2(new w92[16]);
                                    }
                                    if (G != 0) {
                                        wc2Var.b(G);
                                        G = 0;
                                    }
                                    wc2Var.b(w92Var);
                                }
                            }
                            w92Var = w92Var.g;
                            G = G;
                            wc2Var = wc2Var;
                        }
                        if (i == 1) {
                        }
                    }
                    G = jg0.g(wc2Var);
                }
            }
            if (w92VarB0 == w92VarZ0) {
                return;
            }
        }
    }

    public final void M0() {
        this.r = true;
        this.J.invoke();
        S0();
        if (z34.r(this.z, 0L)) {
            return;
        }
        this.o.G();
    }

    public final void N0() {
        boolean zE = zf2.e(1048576);
        w92 w92VarB0 = B0(zE);
        if (w92VarB0 == null || (w92VarB0.b.e & 1048576) == 0) {
            return;
        }
        w92 w92VarZ0 = z0();
        if (!zE && (w92VarZ0 = w92VarZ0.f) == null) {
            return;
        }
        for (w92 w92VarB02 = B0(zE); w92VarB02 != null && (w92VarB02.e & 1048576) != 0; w92VarB02 = w92VarB02.g) {
            if ((w92VarB02.d & 1048576) != 0) {
                w92 w92VarG = w92VarB02;
                wc2 wc2Var = null;
                while (w92VarG != null) {
                    if ((w92VarG.d & 1048576) != 0 && (w92VarG instanceof hn0)) {
                        int i = 0;
                        for (w92 w92Var = null; w92Var != null; w92Var = w92Var.g) {
                            if ((w92Var.d & 1048576) != 0) {
                                i++;
                                if (i == 1) {
                                    w92VarG = w92Var;
                                } else {
                                    if (wc2Var == null) {
                                        wc2Var = new wc2(new w92[16]);
                                    }
                                    if (w92VarG != null) {
                                        wc2Var.b(w92VarG);
                                        w92VarG = null;
                                    }
                                    wc2Var.b(w92Var);
                                }
                            }
                        }
                        if (i == 1) {
                        }
                    }
                    w92VarG = jg0.g(wc2Var);
                }
            }
            if (w92VarB02 == w92VarZ0) {
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0180 A[PHI: r3
      0x0180: PHI (r3v9 ??) = (r3v1 ??), (r3v1 ??), (r3v11 ??) binds: [B:50:0x0150, B:52:0x0154, B:66:0x017a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [w92] */
    /* JADX WARN: Type inference failed for: r2v13, types: [w92] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [wc2] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v9, types: [wc2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void O0(defpackage.w92 r18, defpackage.uf2 r19, long r20, defpackage.hf1 r22, int r23, boolean r24, float r25, boolean r26) {
        /*
            Method dump skipped, instruction units count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf2.O0(w92, uf2, long, hf1, int, boolean, float, boolean):void");
    }

    public abstract void P0(xz xzVar, mc1 mc1Var);

    public final void Q0(long j, float f, q81 q81Var) {
        V0(q81Var, false);
        boolean zR = z34.r(this.z, j);
        du1 du1Var = this.o;
        if (!zR) {
            rx.M(du1Var).J(-4.0f);
            this.z = j;
            du1Var.G.p.W();
            tl2 tl2Var = this.L;
            if (tl2Var != null) {
                ((oc1) tl2Var).d(j);
            } else {
                yf2 yf2Var = this.q;
                if (yf2Var != null) {
                    yf2Var.G0();
                }
            }
            du1Var.G();
            t02.i0(this);
            ed edVar = du1Var.p;
            if (edVar != null) {
                edVar.w(du1Var);
            }
        }
        this.A = f;
        if (this == ((yf2) du1Var.F.e)) {
            rx.M(du1Var).getRectManager().f(du1Var, false);
        }
        if (this.k) {
            return;
        }
        X(e0());
    }

    public final void R0(kc2 kc2Var, boolean z, boolean z2) {
        tl2 tl2Var = this.L;
        if (tl2Var != null) {
            if (this.s) {
                if (z2) {
                    long jY0 = y0();
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jY0 >> 32)) / 2.0f;
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jY0 & 4294967295L)) / 2.0f;
                    long j = this.d;
                    kc2Var.a(-fIntBitsToFloat, -fIntBitsToFloat2, ((int) (j >> 32)) + fIntBitsToFloat, ((int) (j & 4294967295L)) + fIntBitsToFloat2);
                } else if (z) {
                    long j2 = this.d;
                    kc2Var.a(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L));
                }
                if (kc2Var.b()) {
                    return;
                }
            }
            oc1 oc1Var = (oc1) tl2Var;
            float[] fArrB = oc1Var.b();
            if (!oc1Var.s) {
                if (fArrB == null) {
                    kc2Var.a = 0.0f;
                    kc2Var.b = 0.0f;
                    kc2Var.c = 0.0f;
                    kc2Var.d = 0.0f;
                } else {
                    sg0.K(fArrB, kc2Var);
                }
            }
        }
        long j3 = this.z;
        float f = (int) (j3 >> 32);
        kc2Var.a += f;
        kc2Var.c += f;
        float f2 = (int) (j3 & 4294967295L);
        kc2Var.b += f2;
        kc2Var.d += f2;
    }

    public final void S0() {
        if (this.L != null) {
            V0(null, false);
            this.o.M(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [w92] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [w92] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [wc2] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [wc2] */
    public final void T0(s02 s02Var) {
        yf2 yf2Var;
        long j;
        long j2;
        long j3;
        int i;
        s02 s02Var2 = this.x;
        if (s02Var != s02Var2) {
            this.x = s02Var;
            du1 du1Var = this.o;
            if (s02Var2 == null || s02Var.d() != s02Var2.d() || s02Var.b() != s02Var2.b()) {
                int iD = s02Var.d();
                int iB = s02Var.b();
                tl2 tl2Var = this.L;
                if (tl2Var != null) {
                    ((oc1) tl2Var).e((((long) iD) << 32) | (((long) iB) & 4294967295L));
                } else if (du1Var.D() && (yf2Var = this.q) != null) {
                    yf2Var.G0();
                }
                S((((long) iB) & 4294967295L) | (((long) iD) << 32));
                if (this.t != null) {
                    W0(false);
                }
                boolean zE = zf2.e(4);
                w92 w92VarZ0 = z0();
                if (zE || (w92VarZ0 = w92VarZ0.f) != null) {
                    for (w92 w92VarB0 = B0(zE); w92VarB0 != null && (w92VarB0.e & 4) != 0; w92VarB0 = w92VarB0.g) {
                        if ((w92VarB0.d & 4) != 0) {
                            ?? G = w92VarB0;
                            ?? wc2Var = 0;
                            while (G != 0) {
                                if (G instanceof zq0) {
                                    ((zq0) G).o();
                                } else if ((G.d & 4) != 0 && (G instanceof hn0)) {
                                    int i2 = 0;
                                    w92 w92Var = null;
                                    G = G;
                                    wc2Var = wc2Var;
                                    while (w92Var != null) {
                                        if ((w92Var.d & 4) != 0) {
                                            i2++;
                                            wc2Var = wc2Var;
                                            if (i2 == 1) {
                                                G = w92Var;
                                            } else {
                                                if (wc2Var == 0) {
                                                    wc2Var = new wc2(new w92[16]);
                                                }
                                                if (G != 0) {
                                                    wc2Var.b(G);
                                                    G = 0;
                                                }
                                                wc2Var.b(w92Var);
                                            }
                                        }
                                        w92Var = w92Var.g;
                                        G = G;
                                        wc2Var = wc2Var;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                G = jg0.g(wc2Var);
                            }
                        }
                        if (w92VarB0 == w92VarZ0) {
                            break;
                        }
                    }
                }
                ed edVar = du1Var.p;
                if (edVar != null) {
                    edVar.w(du1Var);
                }
            }
            dc2 dc2Var = this.y;
            if ((dc2Var == null || dc2Var.e == 0) && s02Var.a().isEmpty()) {
                return;
            }
            dc2 dc2Var2 = this.y;
            Map mapA = s02Var.a();
            if (dc2Var2 != null && dc2Var2.e == mapA.size()) {
                Object[] objArr = dc2Var2.b;
                int[] iArr = dc2Var2.c;
                long[] jArr = dc2Var2.a;
                int length = jArr.length - 2;
                if (length < 0) {
                    return;
                }
                int i3 = 0;
                long j4 = 255;
                loop1: while (true) {
                    long j5 = jArr[i3];
                    j = -9187201950435737472L;
                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = 8;
                        int i5 = 8 - ((~(i3 - length)) >>> 31);
                        int i6 = 0;
                        while (i6 < i5) {
                            if ((j5 & j4) < 128) {
                                int i7 = (i3 << 3) + i6;
                                Object obj = objArr[i7];
                                j3 = j4;
                                int i8 = iArr[i7];
                                i = i4;
                                Integer num = (Integer) mapA.get((vf1) obj);
                                if (num == null || num.intValue() != i8) {
                                    break loop1;
                                }
                            } else {
                                j3 = j4;
                                i = i4;
                            }
                            j5 >>= i;
                            i6++;
                            i4 = i;
                            j4 = j3;
                        }
                        j2 = j4;
                        if (i5 != i4) {
                            return;
                        }
                    } else {
                        j2 = j4;
                    }
                    if (i3 == length) {
                        return;
                    }
                    i3++;
                    j4 = j2;
                }
            } else {
                j = -9187201950435737472L;
                j3 = 255;
            }
            du1Var.G.p.w.f();
            dc2 dc2Var3 = this.y;
            if (dc2Var3 == null) {
                dc2 dc2Var4 = wg2.a;
                dc2Var3 = new dc2();
                this.y = dc2Var3;
            }
            dc2Var3.e = 0;
            long[] jArr2 = dc2Var3.a;
            if (jArr2 != fd3.a) {
                bm.e0(jArr2, j);
                long[] jArr3 = dc2Var3.a;
                int i9 = dc2Var3.d;
                int i10 = i9 >> 3;
                long j6 = j3 << ((i9 & 7) << 3);
                jArr3[i10] = (jArr3[i10] & (~j6)) | j6;
            }
            bm.d0(dc2Var3.b, 0, dc2Var3.d);
            dc2Var3.f = fd3.a(dc2Var3.d) - dc2Var3.e;
            for (Map.Entry entry : s02Var.a().entrySet()) {
                dc2Var3.f(((Number) entry.getValue()).intValue(), entry.getKey());
            }
        }
    }

    public final f23 U0() {
        if (z0().o) {
            tt1 tt1VarT = ll0.t(this);
            kc2 kc2Var = this.B;
            if (kc2Var == null) {
                kc2Var = new kc2();
                this.B = kc2Var;
            }
            long jQ0 = q0(y0());
            int i = (int) (jQ0 >> 32);
            kc2Var.a = -Float.intBitsToFloat(i);
            int i2 = (int) (jQ0 & 4294967295L);
            kc2Var.b = -Float.intBitsToFloat(i2);
            kc2Var.c = Float.intBitsToFloat(i) + P();
            kc2Var.d = Float.intBitsToFloat(i2) + O();
            while (this != tt1VarT) {
                this.R0(kc2Var, false, true);
                if (!kc2Var.b()) {
                    this = this.q;
                    this.getClass();
                }
            }
            return new f23(kc2Var.a, kc2Var.b, kc2Var.c, kc2Var.d);
        }
        return f23.e;
    }

    public final void V0(q81 q81Var, boolean z) {
        ed edVar;
        wc2 wc2Var;
        Reference referencePoll;
        vd vdVar;
        wc2 wc2Var2;
        Reference referencePoll2;
        Object obj;
        int i = 0;
        du1 du1Var = this.o;
        boolean z2 = (!z && this.t == q81Var && um1.d(this.u, du1Var.y) && this.v == du1Var.z) ? false : true;
        this.u = du1Var.y;
        this.v = du1Var.z;
        boolean zC = du1Var.C();
        vf2 vf2Var = this.J;
        if (!zC || q81Var == null) {
            this.t = null;
            tl2 tl2Var = this.L;
            if (tl2Var != null) {
                oc1 oc1Var = (oc1) tl2Var;
                if (!w22.q(oc1Var.b())) {
                    du1Var.G();
                }
                oc1Var.d = null;
                oc1Var.e = null;
                oc1Var.g = true;
                oc1Var.f(false);
                lc1 lc1Var = oc1Var.b;
                if (lc1Var != null) {
                    lc1Var.a(oc1Var.a);
                    ed edVar2 = oc1Var.c;
                    ps3 ps3Var = edVar2.s0;
                    do {
                        ReferenceQueue referenceQueue = (ReferenceQueue) ps3Var.c;
                        wc2Var = (wc2) ps3Var.b;
                        referencePoll = referenceQueue.poll();
                        if (referencePoll != null) {
                            wc2Var.k(referencePoll);
                        }
                    } while (referencePoll != null);
                    wc2Var.b(new WeakReference(oc1Var, (ReferenceQueue) ps3Var.c));
                    edVar2.B.j(oc1Var);
                }
                du1Var.I = true;
                vf2Var.invoke();
                if (z0().o && du1Var.D() && (edVar = du1Var.p) != null) {
                    edVar.w(du1Var);
                }
            }
            this.L = null;
            this.K = false;
            return;
        }
        this.t = q81Var;
        if (this.L != null) {
            if (z2) {
                W0(true);
                return;
            }
            return;
        }
        ed edVarM = rx.M(du1Var);
        vd vdVar2 = this.I;
        if (vdVar2 == null) {
            vd vdVar3 = new vd(2, this, new vf2(this, i));
            this.I = vdVar3;
            vdVar = vdVar3;
        } else {
            vdVar = vdVar2;
        }
        ps3 ps3Var2 = edVarM.s0;
        do {
            ReferenceQueue referenceQueue2 = (ReferenceQueue) ps3Var2.c;
            wc2Var2 = (wc2) ps3Var2.b;
            referencePoll2 = referenceQueue2.poll();
            if (referencePoll2 != null) {
                wc2Var2.k(referencePoll2);
            }
        } while (referencePoll2 != null);
        while (true) {
            int i2 = wc2Var2.c;
            if (i2 == 0) {
                obj = null;
                break;
            } else {
                obj = ((Reference) wc2Var2.l(i2 - 1)).get();
                if (obj != null) {
                    break;
                }
            }
        }
        tl2 oc1Var2 = (tl2) obj;
        if (oc1Var2 != null) {
            oc1 oc1Var3 = (oc1) oc1Var2;
            lc1 lc1Var2 = oc1Var3.b;
            if (lc1Var2 == null) {
                throw nm4.g("currently reuse is only supported when we manage the layer lifecycle");
            }
            if (!oc1Var3.a.s) {
                mk1.a("layer should have been released before reuse");
            }
            oc1Var3.a = lc1Var2.b();
            oc1Var3.g = false;
            oc1Var3.d = vdVar;
            oc1Var3.e = vf2Var;
            oc1Var3.q = false;
            oc1Var3.r = false;
            oc1Var3.s = true;
            sg0.Y(oc1Var3.h);
            float[] fArr = oc1Var3.i;
            if (fArr != null) {
                sg0.Y(fArr);
            }
            oc1Var3.o = w14.a;
            oc1Var3.t = false;
            oc1Var3.f = 9223372034707292159L;
            oc1Var3.p = null;
            oc1Var3.n = 0;
        } else {
            oc1Var2 = new oc1(edVarM.getGraphicsContext().b(), edVarM.getGraphicsContext(), edVarM, vdVar, vf2Var);
        }
        oc1 oc1Var4 = (oc1) oc1Var2;
        oc1Var4.e(this.d);
        oc1Var4.d(this.z);
        this.L = oc1Var2;
        W0(true);
        du1Var.I = true;
        vf2Var.invoke();
    }

    public final void W0(boolean z) {
        rt1 rt1Var;
        int i;
        boolean z2;
        ed edVar;
        o81 o81Var;
        o81 o81Var2;
        tl2 tl2Var = this.L;
        q81 q81Var = this.t;
        if (tl2Var == null) {
            if (q81Var == null) {
                return;
            }
            mk1.b("null layer with a non-null layerBlock");
            return;
        }
        if (q81Var == null) {
            throw nm4.g("updateLayerParameters requires a non-null layerBlock");
        }
        t73 t73Var = M;
        if (t73Var.c != 1.0f) {
            t73Var.b |= 1;
            t73Var.c = 1.0f;
        }
        if (t73Var.d != 1.0f) {
            t73Var.b |= 2;
            t73Var.d = 1.0f;
        }
        if (t73Var.e != 1.0f) {
            t73Var.b |= 4;
            t73Var.e = 1.0f;
        }
        if (t73Var.f != 0.0f) {
            t73Var.b |= 32;
            t73Var.f = 0.0f;
        }
        long j = pc1.a;
        if (!s50.c(t73Var.g, j)) {
            t73Var.b |= 64;
            t73Var.g = j;
        }
        if (!s50.c(t73Var.h, j)) {
            t73Var.b |= UserMetadata.MAX_ROLLOUT_ASSIGNMENTS;
            t73Var.h = j;
        }
        if (t73Var.i != 8.0f) {
            t73Var.b |= 2048;
            t73Var.i = 8.0f;
        }
        long j2 = w14.a;
        if (t73Var.j != j2) {
            t73Var.b |= 4096;
            t73Var.j = j2;
        }
        k23 k23Var = wx4.b;
        if (!um1.d(t73Var.k, k23Var)) {
            t73Var.b |= UserMetadata.MAX_INTERNAL_KEY_SIZE;
            t73Var.k = k23Var;
        }
        if (t73Var.l) {
            t73Var.b |= 16384;
            t73Var.l = false;
        }
        if (t73Var.p != 3) {
            t73Var.b |= 524288;
            t73Var.p = 3;
        }
        t73Var.m = 9205357640488583168L;
        t73Var.q = null;
        t73Var.b = 0;
        du1 du1Var = this.o;
        t73Var.n = du1Var.y;
        t73Var.o = du1Var.z;
        t73Var.m = wx4.O(this.d);
        rx.M(du1Var).getSnapshotObserver().a.f(this, yc.w, new wc(5, q81Var, this));
        rt1 rt1Var2 = this.C;
        if (rt1Var2 == null) {
            rt1Var2 = new rt1();
            this.C = rt1Var2;
        }
        rt1 rt1Var3 = N;
        rt1Var3.getClass();
        rt1Var3.a = rt1Var2.a;
        rt1Var3.b = rt1Var2.b;
        rt1Var3.c = rt1Var2.c;
        rt1Var3.d = rt1Var2.d;
        float f = t73Var.c;
        rt1Var2.a = f;
        rt1Var2.b = t73Var.d;
        rt1Var2.c = t73Var.i;
        long j3 = t73Var.j;
        rt1Var2.d = j3;
        oc1 oc1Var = (oc1) tl2Var;
        ed edVar2 = oc1Var.c;
        int i2 = t73Var.b | oc1Var.n;
        oc1Var.l = t73Var.o;
        oc1Var.k = t73Var.n;
        int i3 = i2 & 4096;
        if (i3 != 0) {
            oc1Var.o = j3;
        }
        if ((i2 & 1) != 0) {
            nc1 nc1Var = oc1Var.a.a;
            if (nc1Var.b() != f) {
                nc1Var.y(f);
            }
        }
        if ((i2 & 2) != 0) {
            mc1 mc1Var = oc1Var.a;
            float f2 = t73Var.d;
            nc1 nc1Var2 = mc1Var.a;
            if (nc1Var2.L() != f2) {
                nc1Var2.k(f2);
            }
        }
        if ((i2 & 4) != 0) {
            mc1 mc1Var2 = oc1Var.a;
            float f3 = t73Var.e;
            nc1 nc1Var3 = mc1Var2.a;
            if (nc1Var3.a() != f3) {
                nc1Var3.r(f3);
            }
        }
        if ((i2 & 8) != 0) {
            nc1 nc1Var4 = oc1Var.a.a;
            if (nc1Var4.A() != 0.0f) {
                nc1Var4.B();
            }
        }
        if ((i2 & 16) != 0) {
            nc1 nc1Var5 = oc1Var.a.a;
            if (nc1Var5.s() != 0.0f) {
                nc1Var5.t();
            }
        }
        if ((i2 & 32) != 0) {
            mc1 mc1Var3 = oc1Var.a;
            float f4 = t73Var.f;
            nc1 nc1Var6 = mc1Var3.a;
            if (nc1Var6.K() != f4) {
                nc1Var6.c(f4);
                mc1Var3.g = true;
                mc1Var3.a();
            }
            if (t73Var.f > 0.0f && !oc1Var.t && (o81Var2 = oc1Var.e) != null) {
                o81Var2.invoke();
            }
        }
        if ((i2 & 64) != 0) {
            mc1 mc1Var4 = oc1Var.a;
            long j4 = t73Var.g;
            nc1 nc1Var7 = mc1Var4.a;
            rt1Var = rt1Var3;
            if (!s50.c(j4, nc1Var7.p())) {
                nc1Var7.w(j4);
            }
        } else {
            rt1Var = rt1Var3;
        }
        if ((i2 & UserMetadata.MAX_ROLLOUT_ASSIGNMENTS) != 0) {
            mc1 mc1Var5 = oc1Var.a;
            long j5 = t73Var.h;
            nc1 nc1Var8 = mc1Var5.a;
            if (!s50.c(j5, nc1Var8.v())) {
                nc1Var8.H(j5);
            }
        }
        if ((i2 & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
            nc1 nc1Var9 = oc1Var.a.a;
            if (nc1Var9.n() != 0.0f) {
                nc1Var9.G();
            }
        }
        if ((i2 & 256) != 0) {
            nc1 nc1Var10 = oc1Var.a.a;
            if (nc1Var10.D() != 0.0f) {
                nc1Var10.q();
            }
        }
        if ((i2 & 512) != 0) {
            nc1 nc1Var11 = oc1Var.a.a;
            if (nc1Var11.l() != 0.0f) {
                nc1Var11.u();
            }
        }
        if ((i2 & 2048) != 0) {
            mc1 mc1Var6 = oc1Var.a;
            float f5 = t73Var.i;
            nc1 nc1Var12 = mc1Var6.a;
            if (nc1Var12.z() != f5) {
                nc1Var12.J(f5);
            }
        }
        if (i3 != 0) {
            long j6 = oc1Var.o;
            boolean z3 = j6 == w14.a;
            mc1 mc1Var7 = oc1Var.a;
            if (!z3) {
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (oc1Var.o & 4294967295L)) * ((int) (oc1Var.f & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j6 >> 32)) * ((int) (oc1Var.f >> 32)))) << 32);
                if (!hh2.a(mc1Var7.v, jFloatToRawIntBits)) {
                    mc1Var7.v = jFloatToRawIntBits;
                    mc1Var7.a.o(jFloatToRawIntBits);
                }
            } else if (!hh2.a(mc1Var7.v, 9205357640488583168L)) {
                mc1Var7.v = 9205357640488583168L;
                mc1Var7.a.o(9205357640488583168L);
            }
        }
        if ((i2 & 16384) != 0) {
            mc1 mc1Var8 = oc1Var.a;
            boolean z4 = t73Var.l;
            if (mc1Var8.w != z4) {
                mc1Var8.w = z4;
                mc1Var8.g = true;
                mc1Var8.a();
            }
        }
        if ((131072 & i2) != 0) {
            nc1 nc1Var13 = oc1Var.a.a;
        }
        if ((262144 & i2) != 0) {
            nc1 nc1Var14 = oc1Var.a.a;
            nc1Var14.j();
            if (!um1.d(null, null)) {
                nc1Var14.x();
            }
        }
        if ((i2 & 524288) != 0) {
            mc1 mc1Var9 = oc1Var.a;
            int i4 = t73Var.p;
            nc1 nc1Var15 = mc1Var9.a;
            if (nc1Var15.M() != i4) {
                nc1Var15.e(i4);
            }
        }
        if ((32768 & i2) != 0) {
            nc1 nc1Var16 = oc1Var.a.a;
            if (nc1Var16.i() != 0) {
                nc1Var16.F(0);
            }
        }
        if ((i2 & 7963) != 0) {
            oc1Var.q = true;
            oc1Var.r = true;
        }
        if (um1.d(oc1Var.p, t73Var.q)) {
            i = i2;
            z2 = false;
        } else {
            jg0 jg0Var = t73Var.q;
            oc1Var.p = jg0Var;
            if (jg0Var == null) {
                i = i2;
            } else {
                mc1 mc1Var10 = oc1Var.a;
                if (jg0Var instanceof ll2) {
                    f23 f23Var = ((ll2) jg0Var).f;
                    float f6 = f23Var.a;
                    float f7 = f23Var.b;
                    i = i2;
                    mc1Var10.e((((long) Float.floatToRawIntBits(f7)) & 4294967295L) | (((long) Float.floatToRawIntBits(f6)) << 32), (((long) Float.floatToRawIntBits(f23Var.c - f6)) << 32) | (((long) Float.floatToRawIntBits(f23Var.d - f7)) & 4294967295L), 0.0f);
                } else {
                    i = i2;
                    if (jg0Var instanceof kl2) {
                        bf bfVar = ((kl2) jg0Var).f;
                        mc1Var10.k = null;
                        mc1Var10.i = 9205357640488583168L;
                        mc1Var10.h = 0L;
                        mc1Var10.j = 0.0f;
                        mc1Var10.g = true;
                        mc1Var10.n = false;
                        mc1Var10.l = bfVar;
                        mc1Var10.a();
                    } else {
                        if (!(jg0Var instanceof ml2)) {
                            ki4.a();
                            return;
                        }
                        ml2 ml2Var = (ml2) jg0Var;
                        bf bfVar2 = ml2Var.g;
                        if (bfVar2 != null) {
                            mc1Var10.k = null;
                            mc1Var10.i = 9205357640488583168L;
                            mc1Var10.h = 0L;
                            mc1Var10.j = 0.0f;
                            mc1Var10.g = true;
                            mc1Var10.n = false;
                            mc1Var10.l = bfVar2;
                            mc1Var10.a();
                        } else {
                            e93 e93Var = ml2Var.f;
                            mc1Var10.e((((long) Float.floatToRawIntBits(e93Var.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(e93Var.a)) << 32), (((long) Float.floatToRawIntBits(e93Var.b())) << 32) | (((long) Float.floatToRawIntBits(e93Var.a())) & 4294967295L), Float.intBitsToFloat((int) (e93Var.h >> 32)));
                        }
                    }
                }
                if ((jg0Var instanceof kl2) && Build.VERSION.SDK_INT < 33 && (o81Var = oc1Var.e) != null) {
                    o81Var.invoke();
                }
            }
            z2 = true;
        }
        oc1Var.n = t73Var.b;
        if (i != 0 || z2) {
            if (Build.VERSION.SDK_INT >= 26) {
                ViewParent parent = edVar2.getParent();
                if (parent != null) {
                    parent.onDescendantInvalidated(edVar2, edVar2);
                }
            } else {
                edVar2.invalidate();
            }
            if (edVar2.j) {
                edVar2.J(0.0f);
            }
        }
        boolean z5 = this.s;
        boolean z6 = t73Var.l;
        this.s = z6;
        this.w = t73Var.e;
        rt1 rt1Var4 = rt1Var;
        boolean z7 = rt1Var4.a == rt1Var2.a && rt1Var4.b == rt1Var2.b && rt1Var4.c == rt1Var2.c && rt1Var4.d == rt1Var2.d;
        if (z && ((!z7 || z5 != z6) && (edVar = du1Var.p) != null)) {
            edVar.w(du1Var);
        }
        if (z7) {
            return;
        }
        gu1 gu1Var = du1Var.G;
        if (gu1Var.l > 0) {
            if (gu1Var.k || gu1Var.j) {
                du1Var.M(false);
            }
            gu1Var.p.W();
        }
        du1Var.G();
        ed edVarM = rx.M(du1Var);
        h23 rectManager = edVarM.getRectManager();
        if (this == ((yf2) du1Var.F.e)) {
            rectManager.f(du1Var, false);
        } else {
            rectManager.getClass();
            if (du1Var.D()) {
                long jG = h23.g(du1Var);
                if (z34.r(jG, 9223372034707292159L)) {
                    rectManager.d(du1Var);
                } else {
                    du1Var.g = jG;
                    du1Var.h = false;
                    wc2 wc2VarU = du1Var.u();
                    Object[] objArr = wc2VarU.a;
                    int i5 = wc2VarU.c;
                    for (int i6 = 0; i6 < i5; i6++) {
                        rectManager.f((du1) objArr[i6], false);
                    }
                    rectManager.e(du1Var);
                }
            }
        }
        if (du1Var.M > 0) {
            l92 l92Var = edVarM.R.e;
            l92Var.getClass();
            if (du1Var.M > 0) {
                ((wc2) l92Var.b).b(du1Var);
                du1Var.L = true;
            }
            edVarM.D(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x017c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean X0(long r24) {
        /*
            Method dump skipped, instruction units count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf2.X0(long):boolean");
    }

    @Override // defpackage.t02
    public final t02 Z() {
        return this.p;
    }

    @Override // defpackage.tt1
    public final long a(long j) {
        long jI0 = I0(j);
        ed edVarM = rx.M(this.o);
        edVarM.A();
        return sg0.J(edVarM.U, jI0);
    }

    @Override // defpackage.t02
    public final tt1 a0() {
        return this;
    }

    @Override // defpackage.t02
    public final boolean b0() {
        return this.x != null;
    }

    @Override // defpackage.t02
    public final ut1 c0() {
        return this.o.z;
    }

    @Override // defpackage.un0
    public final float d() {
        return this.o.y.d();
    }

    @Override // defpackage.t02
    public final du1 d0() {
        return this.o;
    }

    @Override // defpackage.t02
    public final s02 e0() {
        s02 s02Var = this.x;
        if (s02Var != null) {
            return s02Var;
        }
        xw.p("Asking for measurement result of unmeasured layout modifier");
        return null;
    }

    @Override // defpackage.ul2
    public final boolean f() {
        return (this.L == null || this.r || !this.o.C()) ? false : true;
    }

    @Override // defpackage.t02
    public final t02 f0() {
        return this.q;
    }

    @Override // defpackage.tt1
    public final boolean g() {
        return z0().o;
    }

    @Override // defpackage.t02
    public final long g0() {
        return this.z;
    }

    @Override // defpackage.tt1
    public final long k() {
        return this.d;
    }

    @Override // defpackage.t02
    public final void n0() {
        R(this.z, this.A, this.t);
    }

    @Override // defpackage.tt1
    public final long o(long j) {
        if (!z0().o) {
            mk1.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return rx.M(this.o).t(I0(j));
    }

    public final void o0(yf2 yf2Var, kc2 kc2Var, boolean z) {
        if (yf2Var == this) {
            return;
        }
        yf2 yf2Var2 = this.q;
        if (yf2Var2 != null) {
            yf2Var2.o0(yf2Var, kc2Var, z);
        }
        long j = this.z;
        float f = (int) (j >> 32);
        kc2Var.a -= f;
        kc2Var.c -= f;
        float f2 = (int) (j & 4294967295L);
        kc2Var.b -= f2;
        kc2Var.d -= f2;
        tl2 tl2Var = this.L;
        if (tl2Var != null) {
            oc1 oc1Var = (oc1) tl2Var;
            float[] fArrA = oc1Var.a();
            if (!oc1Var.s) {
                if (fArrA == null) {
                    kc2Var.a = 0.0f;
                    kc2Var.b = 0.0f;
                    kc2Var.c = 0.0f;
                    kc2Var.d = 0.0f;
                } else {
                    sg0.K(fArrA, kc2Var);
                }
            }
            if (this.s && z) {
                long j2 = this.d;
                kc2Var.a(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L));
            }
        }
    }

    public final long p0(yf2 yf2Var, long j) {
        if (yf2Var == this) {
            return j;
        }
        yf2 yf2Var2 = this.q;
        return (yf2Var2 == null || um1.d(yf2Var, yf2Var2)) ? w0(j) : w0(yf2Var2.p0(yf2Var, j));
    }

    @Override // defpackage.p52
    public final Object q() {
        du1 du1Var = this.o;
        if (du1Var.F.f(64)) {
            z0();
            for (w92 w92Var = (dx3) du1Var.F.f; w92Var != null; w92Var = w92Var.f) {
                if ((w92Var.d & 64) != 0) {
                    w92 w92VarG = w92Var;
                    wc2 wc2Var = null;
                    while (w92VarG != null) {
                        if (w92VarG instanceof fq) {
                            ((fq) w92VarG).p.getClass();
                            throw new ClassCastException();
                        }
                        if ((w92VarG.d & 64) != 0 && (w92VarG instanceof hn0)) {
                            int i = 0;
                            for (w92 w92Var2 = null; w92Var2 != null; w92Var2 = w92Var2.g) {
                                if ((w92Var2.d & 64) != 0) {
                                    i++;
                                    if (i == 1) {
                                        w92VarG = w92Var2;
                                    } else {
                                        if (wc2Var == null) {
                                            wc2Var = new wc2(new w92[16]);
                                        }
                                        if (w92VarG != null) {
                                            wc2Var.b(w92VarG);
                                            w92VarG = null;
                                        }
                                        wc2Var.b(w92Var2);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        w92VarG = jg0.g(wc2Var);
                    }
                }
            }
        }
        return null;
    }

    public final long q0(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - P();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - O();
        return (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat / 2.0f))) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat2 / 2.0f))) & 4294967295L);
    }

    public final float r0(long j, long j2) {
        if (P() >= Float.intBitsToFloat((int) (j2 >> 32)) && O() >= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
            return Float.POSITIVE_INFINITY;
        }
        long jQ0 = q0(j2);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jQ0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jQ0 & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        float fMax = Math.max(0.0f, fIntBitsToFloat3 < 0.0f ? -fIntBitsToFloat3 : fIntBitsToFloat3 - P());
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat4 < 0.0f ? -fIntBitsToFloat4 : fIntBitsToFloat4 - O()))) & 4294967295L);
        if (fIntBitsToFloat > 0.0f || fIntBitsToFloat2 > 0.0f) {
            int i = (int) (jFloatToRawIntBits >> 32);
            if (Float.intBitsToFloat(i) <= fIntBitsToFloat) {
                int i2 = (int) (jFloatToRawIntBits & 4294967295L);
                if (Float.intBitsToFloat(i2) <= fIntBitsToFloat2) {
                    float fIntBitsToFloat5 = Float.intBitsToFloat(i);
                    float fIntBitsToFloat6 = Float.intBitsToFloat(i2);
                    return (fIntBitsToFloat6 * fIntBitsToFloat6) + (fIntBitsToFloat5 * fIntBitsToFloat5);
                }
            }
        }
        return Float.POSITIVE_INFINITY;
    }

    @Override // defpackage.tt1
    public final tt1 s() {
        boolean z = z0().o;
        du1 du1Var = this.o;
        if (!z) {
            StringBuilder sb = new StringBuilder("LayoutCoordinate operations are only valid when isAttached is true");
            for (du1 du1VarQ = du1Var; du1VarQ != null; du1VarQ = du1VarQ.q()) {
                sb.append("\n|");
                sb.append(du1VarQ);
                sb.append(" isAttached=");
                sb.append(du1VarQ.C());
                sb.append(" modifier=");
                sb.append(du1VarQ.J);
                sb.append(" tail=");
                sb.append(z0());
            }
            mk1.b(sb.toString());
        }
        J0();
        return ((yf2) du1Var.F.e).q;
    }

    public final void s0(xz xzVar, mc1 mc1Var) {
        boolean z;
        Canvas canvas;
        Object obj;
        Canvas canvas2;
        float f;
        float f2;
        tl2 tl2Var = this.L;
        if (tl2Var == null) {
            long j = this.z;
            float f3 = (int) (j >> 32);
            float f4 = (int) (j & 4294967295L);
            xzVar.h(f3, f4);
            t0(xzVar, mc1Var);
            xzVar.h(-f3, -f4);
            return;
        }
        oc1 oc1Var = (oc1) tl2Var;
        zz zzVar = oc1Var.m;
        oc1Var.g();
        boolean z2 = false;
        oc1Var.t = oc1Var.a.a.K() > 0.0f;
        s15 s15Var = zzVar.c;
        s15 s15Var2 = zzVar.c;
        s15Var.z(xzVar);
        s15Var.c = mc1Var;
        mc1 mc1Var2 = oc1Var.a;
        xz xzVarP = s15Var2.p();
        mc1 mc1Var3 = (mc1) s15Var2.c;
        nc1 nc1Var = mc1Var2.a;
        if (mc1Var2.s) {
            return;
        }
        mc1Var2.a();
        if (!nc1Var.m()) {
            try {
                mc1Var2.a.E(mc1Var2.b, mc1Var2.c, mc1Var2, mc1Var2.e);
            } catch (Throwable unused) {
            }
        }
        boolean z3 = nc1Var.K() > 0.0f;
        if (z3) {
            xzVarP.k();
        }
        Canvas canvasA = lc.a(xzVarP);
        boolean zIsHardwareAccelerated = canvasA.isHardwareAccelerated();
        if (zIsHardwareAccelerated) {
            z = z3;
            canvas = canvasA;
            obj = null;
        } else {
            long j2 = mc1Var2.t;
            float f5 = (int) (j2 >> 32);
            float f6 = (int) (j2 & 4294967295L);
            z = z3;
            long j3 = mc1Var2.u;
            float f7 = ((int) (j3 >> 32)) + f5;
            float f8 = f6 + ((int) (j3 & 4294967295L));
            float fA = nc1Var.a();
            nc1Var.j();
            int iM = nc1Var.M();
            if (fA < 1.0f || iM != 3 || nc1Var.i() == 1) {
                ve veVarA = mc1Var2.p;
                if (veVarA == null) {
                    veVarA = mk5.a();
                    mc1Var2.p = veVarA;
                }
                veVarA.o(fA);
                veVarA.p(iM);
                obj = null;
                veVarA.r(null);
                Paint paint = (Paint) veVarA.c;
                f = f5;
                f2 = f6;
                canvasA.saveLayer(f, f2, f7, f8, paint);
            } else {
                canvasA.save();
                f = f5;
                f2 = f6;
                obj = null;
            }
            canvas = canvasA;
            canvas.translate(f, f2);
            canvas.concat(nc1Var.I());
        }
        boolean z4 = !zIsHardwareAccelerated && mc1Var2.w;
        if (z4) {
            xzVarP.d();
            jg0 jg0VarD = mc1Var2.d();
            if (jg0VarD instanceof ll2) {
                f23 f23Var = ((ll2) jg0VarD).f;
                xzVarP.g(f23Var.a, f23Var.b, f23Var.c, f23Var.d, 1);
            } else if (jg0VarD instanceof ml2) {
                bf bfVarA = mc1Var2.m;
                if (bfVarA != null) {
                    bfVarA.a.rewind();
                } else {
                    bfVarA = cf.a();
                    mc1Var2.m = bfVarA;
                }
                bf.a(bfVarA, ((ml2) jg0VarD).f);
                xzVarP.f(bfVarA);
            } else {
                if (!(jg0VarD instanceof kl2)) {
                    ki4.a();
                    return;
                }
                xzVarP.f(((kl2) jg0VarD).f);
            }
        }
        if (mc1Var3 != null) {
            oe oeVar = mc1Var3.r;
            if (!oeVar.a) {
                pk1.a("Only add dependencies during a tracking");
            }
            mc2 mc2Var = (mc2) oeVar.d;
            if (mc2Var != null) {
                mc2Var.a(mc1Var2);
            } else if (((mc1) oeVar.b) != null) {
                int i = gd3.a;
                mc2 mc2Var2 = new mc2();
                mc1 mc1Var4 = (mc1) oeVar.b;
                mc1Var4.getClass();
                mc2Var2.a(mc1Var4);
                mc2Var2.a(mc1Var2);
                oeVar.d = mc2Var2;
                oeVar.b = obj;
            } else {
                oeVar.b = mc1Var2;
            }
            mc2 mc2Var3 = (mc2) oeVar.e;
            if (mc2Var3 != null) {
                z2 = !mc2Var3.k(mc1Var2);
            } else if (((mc1) oeVar.c) != mc1Var2) {
                z2 = true;
            } else {
                oeVar.c = obj;
            }
            if (z2) {
                mc1Var2.q++;
            }
        }
        if (((kc) xzVarP).a.isHardwareAccelerated()) {
            canvas2 = canvas;
            nc1Var.h(xzVarP);
        } else {
            zz zzVar2 = mc1Var2.o;
            if (zzVar2 == null) {
                zzVar2 = new zz();
                mc1Var2.o = zzVar2;
            }
            s15 s15Var3 = zzVar2.c;
            un0 un0Var = mc1Var2.b;
            ut1 ut1Var = mc1Var2.c;
            long jO = wx4.O(mc1Var2.u);
            yz yzVar = ((zz) s15Var3.d).b;
            un0 un0Var2 = yzVar.a;
            ut1 ut1Var2 = yzVar.b;
            xz xzVarP2 = s15Var3.p();
            long jR = s15Var3.r();
            canvas2 = canvas;
            mc1 mc1Var5 = (mc1) s15Var3.c;
            s15Var3.A(un0Var);
            s15Var3.C(ut1Var);
            s15Var3.z(xzVarP);
            s15Var3.D(jO);
            s15Var3.c = mc1Var2;
            xzVarP.d();
            try {
                mc1Var2.c(zzVar2);
            } finally {
                xzVarP.i();
                s15Var3.A(un0Var2);
                s15Var3.C(ut1Var2);
                s15Var3.z(xzVarP2);
                s15Var3.D(jR);
                s15Var3.c = mc1Var5;
            }
        }
        if (z4) {
            xzVarP.i();
        }
        if (z) {
            xzVarP.e();
        }
        if (zIsHardwareAccelerated) {
            return;
        }
        canvas2.restore();
    }

    public final void t0(xz xzVar, mc1 mc1Var) {
        yf2 yf2Var;
        xz xzVar2;
        mc1 mc1Var2;
        w92 w92VarA0 = A0(4);
        if (w92VarA0 == null) {
            P0(xzVar, mc1Var);
            return;
        }
        du1 du1Var = this.o;
        du1Var.getClass();
        fu1 sharedDrawScope = rx.M(du1Var).getSharedDrawScope();
        long jO = wx4.O(this.d);
        sharedDrawScope.getClass();
        wc2 wc2Var = null;
        while (w92VarA0 != null) {
            if (w92VarA0 instanceof zq0) {
                yf2Var = this;
                xzVar2 = xzVar;
                mc1Var2 = mc1Var;
                sharedDrawScope.b(xzVar2, jO, yf2Var, (zq0) w92VarA0, mc1Var2);
            } else {
                yf2Var = this;
                xzVar2 = xzVar;
                mc1Var2 = mc1Var;
                if ((w92VarA0.d & 4) != 0 && (w92VarA0 instanceof hn0)) {
                    int i = 0;
                    for (w92 w92Var = null; w92Var != null; w92Var = w92Var.g) {
                        if ((w92Var.d & 4) != 0) {
                            i++;
                            if (i == 1) {
                                w92VarA0 = w92Var;
                            } else {
                                if (wc2Var == null) {
                                    wc2Var = new wc2(new w92[16]);
                                }
                                if (w92VarA0 != null) {
                                    wc2Var.b(w92VarA0);
                                    w92VarA0 = null;
                                }
                                wc2Var.b(w92Var);
                            }
                        }
                    }
                    if (i == 1) {
                    }
                }
                xzVar = xzVar2;
                this = yf2Var;
                mc1Var = mc1Var2;
            }
            w92VarA0 = jg0.g(wc2Var);
            xzVar = xzVar2;
            this = yf2Var;
            mc1Var = mc1Var2;
        }
    }

    @Override // defpackage.un0
    public final float u() {
        return this.o.y.u();
    }

    public abstract void u0();

    public final yf2 v0(yf2 yf2Var) {
        du1 du1VarQ = yf2Var.o;
        du1 du1Var = this.o;
        if (du1VarQ == du1Var) {
            w92 w92VarZ0 = yf2Var.z0();
            w92 w92VarZ02 = z0();
            if (!w92VarZ02.b.o) {
                mk1.b("visitLocalAncestors called on an unattached node");
            }
            for (w92 w92Var = w92VarZ02.b.f; w92Var != null; w92Var = w92Var.f) {
                if ((w92Var.d & 2) != 0 && w92Var == w92VarZ0) {
                    return yf2Var;
                }
            }
            return this;
        }
        while (du1VarQ.q > du1Var.q) {
            du1VarQ = du1VarQ.q();
            du1VarQ.getClass();
        }
        du1 du1VarQ2 = du1Var;
        while (du1VarQ2.q > du1VarQ.q) {
            du1VarQ2 = du1VarQ2.q();
            du1VarQ2.getClass();
        }
        while (du1VarQ != du1VarQ2) {
            du1VarQ = du1VarQ.q();
            du1VarQ2 = du1VarQ2.q();
            if (du1VarQ == null || du1VarQ2 == null) {
                xw.l("layouts are not part of the same hierarchy");
                return null;
            }
        }
        if (du1VarQ2 != du1Var) {
            if (du1VarQ != yf2Var.o) {
                return (rk1) du1VarQ.F.d;
            }
            return yf2Var;
        }
        return this;
    }

    public final long w0(long j) {
        long j2 = this.z;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - ((int) (j2 >> 32));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        tl2 tl2Var = this.L;
        if (tl2Var != null) {
            oc1 oc1Var = (oc1) tl2Var;
            float[] fArrA = oc1Var.a();
            if (fArrA == null) {
                return 9187343241974906880L;
            }
            if (!oc1Var.s) {
                return sg0.J(fArrA, jFloatToRawIntBits);
            }
        }
        return jFloatToRawIntBits;
    }

    public abstract v02 x0();

    public final long y0() {
        return this.u.J(this.o.A.a());
    }

    public abstract w92 z0();
}
