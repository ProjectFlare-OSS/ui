package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v02 extends t02 implements p52 {
    public final yf2 o;
    public LinkedHashMap q;
    public s02 s;
    public final dc2 t;
    public long p = 0;
    public final w02 r = new w02(this);

    public v02(yf2 yf2Var) {
        this.o = yf2Var;
        dc2 dc2Var = wg2.a;
        this.t = new dc2();
    }

    public static final void o0(v02 v02Var, s02 s02Var) {
        LinkedHashMap linkedHashMap;
        if (s02Var != null) {
            v02Var.S((((long) s02Var.b()) & 4294967295L) | (((long) s02Var.d()) << 32));
        } else {
            v02Var.S(0L);
        }
        if (!um1.d(v02Var.s, s02Var) && s02Var != null && ((((linkedHashMap = v02Var.q) != null && !linkedHashMap.isEmpty()) || !s02Var.a().isEmpty()) && !um1.d(s02Var.a(), v02Var.q))) {
            z02 z02Var = v02Var.o.o.G.q;
            z02Var.getClass();
            z02Var.r.f();
            LinkedHashMap linkedHashMap2 = v02Var.q;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                v02Var.q = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(s02Var.a());
        }
        v02Var.s = s02Var;
    }

    @Override // defpackage.rs2
    public final void R(long j, float f, q81 q81Var) {
        q0(j);
        if (this.j) {
            return;
        }
        p0();
    }

    @Override // defpackage.t02
    public final t02 Z() {
        yf2 yf2Var = this.o.p;
        if (yf2Var != null) {
            return yf2Var.x0();
        }
        return null;
    }

    @Override // defpackage.t02
    public final tt1 a0() {
        return this.r;
    }

    @Override // defpackage.t02
    public final boolean b0() {
        return this.s != null;
    }

    @Override // defpackage.t02
    public final ut1 c0() {
        return this.o.o.z;
    }

    @Override // defpackage.un0
    public final float d() {
        return this.o.d();
    }

    @Override // defpackage.t02
    public final du1 d0() {
        return this.o.o;
    }

    @Override // defpackage.t02
    public final s02 e0() {
        s02 s02Var = this.s;
        if (s02Var != null) {
            return s02Var;
        }
        throw nm4.g("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // defpackage.t02
    public final t02 f0() {
        yf2 yf2Var = this.o.q;
        if (yf2Var != null) {
            return yf2Var.x0();
        }
        return null;
    }

    @Override // defpackage.t02
    public final long g0() {
        return this.p;
    }

    @Override // defpackage.t02
    public final boolean j0() {
        return true;
    }

    @Override // defpackage.t02
    public final void n0() {
        R(this.p, 0.0f, null);
    }

    public void p0() {
        e0().e();
    }

    @Override // defpackage.p52
    public final Object q() {
        return this.o.q();
    }

    public final void q0(long j) {
        if (!z34.r(this.p, j)) {
            this.p = j;
            yf2 yf2Var = this.o;
            z02 z02Var = yf2Var.o.G.q;
            if (z02Var != null) {
                z02Var.X();
            }
            t02.i0(yf2Var);
        }
        if (this.k) {
            return;
        }
        X(e0());
    }

    public final long r0(v02 v02Var, boolean z) {
        long jK = 0;
        while (!this.equals(v02Var)) {
            jK = z34.K(jK, this.p);
            yf2 yf2Var = this.o.q;
            yf2Var.getClass();
            this = yf2Var.x0();
            this.getClass();
        }
        return jK;
    }

    @Override // defpackage.un0
    public final float u() {
        return this.o.u();
    }
}
