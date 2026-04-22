package ads_mobile_sdk;

import defpackage.a74;
import defpackage.bx4;
import defpackage.cw4;
import defpackage.js4;
import defpackage.ki4;
import defpackage.s82;
import defpackage.vk4;
import defpackage.xw;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b90 {
    public vt2 A;
    public os1 A0;
    public xt2 B;
    public cw4 B0;
    public zt2 C;
    public bu2 D;
    public du2 E;
    public eu2 F;
    public fu2 G;
    public hu2 H;
    public iu2 I;
    public pu2 J;
    public gt2 K;
    public ou2 L;
    public jt2 M;
    public ju2 N;
    public ku2 O;
    public mu2 P;
    public pt2 Q;
    public lu2 R;
    public nu2 S;
    public qu2 T;
    public lt2 U;
    public au2 V;
    public cu2 W;
    public qt2 X;
    public yt2 Y;
    public wt2 Z;
    public final b80 a;
    public gu2 a0;
    public cw4 b;
    public qo2 b0;
    public cw4 c;
    public e41 c0;
    public e41 d;
    public p81 d0;
    public cw4 e;
    public z81 e0;
    public e41 f;
    public t81 f0;
    public e41 g;
    public v81 g0;
    public e41 h;
    public y81 h0;
    public ct1 i;
    public d91 i0;
    public hr j;
    public cw4 j0;
    public it2 k;
    public mv2 k0;
    public u90 l;
    public uo2 l0;
    public e41 m;
    public cw4 m0;
    public e41 n;
    public cw4 n0;
    public kt2 o;
    public mi2 o0;
    public nt2 p;
    public o81 p0;
    public mt2 q;
    public s81 q0;
    public a91 r;
    public w81 r0;
    public ht2 s;
    public u81 s0;
    public t6 t;
    public cw4 t0;
    public ot2 u;
    public cw4 u0;
    public rt2 v;
    public u90 v0;
    public ft2 w;
    public cw4 w0;
    public st2 x;
    public e41 x0;
    public tt2 y;
    public e41 y0;
    public ut2 z;
    public cw4 z0;

    public b90(b80 b80Var, rh2 rh2Var, defpackage.rr rrVar, qd2 qd2Var, e91 e91Var, d01 d01Var, Boolean bool, ke2 ke2Var, Boolean bool2, d6 d6Var, Integer num, defpackage.xd2 xd2Var, Boolean bool3, js4 js4Var) {
        this.a = b80Var;
        a(rh2Var, rrVar, bool, bool2, d6Var, num, xd2Var);
        a();
        a(d01Var, ke2Var);
        a(qd2Var);
        a(e91Var, bool3, js4Var);
    }

    public final void a(qd2 qd2Var) {
        b80 b80Var = this.a;
        this.f0 = new t81(new jf0(new cx2(b80Var.P2, b80Var.E2, this.b, this.e0)));
        b80 b80Var2 = this.a;
        this.g0 = new v81(b80Var2.J1);
        this.h0 = new y81(b80Var2.l3);
        this.i0 = new d91(b80Var2.m3);
        e41 e41Var = we1.b;
        bx4 bx4Var = new bx4(6);
        bx4Var.a("configLoaderRefreshSignalRequestedListener", this.a.W2);
        bx4Var.a("InspectorAdLifecycleMonitorRequestListener", this.d0);
        bx4Var.a("adUnitStatsTrackerSignalsRequestedListener", this.f0);
        bx4Var.a("customTabsConnectionInitializationTask", this.g0);
        bx4Var.a("nativeSingletonPreloaderAsInternalAdRequestEventListener", this.h0);
        bx4Var.a("webViewProfileOptimizerAdRequestListener", this.i0);
        jf0 jf0Var = new jf0(new n51(this.a.q, new we1(bx4Var.a)));
        this.j0 = jf0Var;
        qo2 qo2Var = this.b0;
        b80 b80Var3 = this.a;
        this.k0 = new mv2(qo2Var, b80Var3.t, b80Var3.q, b80Var3.p, this.g, jf0Var);
        this.l0 = new uo2(b80Var3.g0);
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(5);
        uo2 uo2Var = this.l0;
        if (uo2Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("setCookie", uo2Var);
        cw4 cw4Var = this.a.v3;
        if (cw4Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("invokeGetTopicsApiWithRecordObservation", cw4Var);
        cw4 cw4Var2 = this.a.w3;
        if (cw4Var2 == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("setInspectorGesture", cw4Var2);
        cw4 cw4Var3 = this.a.x3;
        if (cw4Var3 == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("setInspectorServerData", cw4Var3);
        cw4 cw4Var4 = this.a.y3;
        if (cw4Var4 == null) {
            ki4.q("provider");
            return;
        }
        this.m0 = new jf0(new m(s82.l(linkedHashMapC, "setTestMode", cw4Var4, linkedHashMapC)));
        u90 u90Var = new u90(this.f);
        b80 b80Var4 = this.a;
        jf0 jf0Var2 = new jf0(new dh2(b80Var4.p, b80Var4.e0, b80Var4.A, b80Var4.n3, u90Var, b80Var4.r0, b80Var4.k0, b80Var4.F, b80Var4.e));
        b80 b80Var5 = this.a;
        this.n0 = new jf0(new bv1(b80Var5.k0, this.e, this.k0, this.g, this.j0, this.m0, jf0Var2, b80Var5.z3, b80Var5.p, b80Var5.r0, b80Var5.A, b80Var5.Z1));
        b80 b80Var6 = this.a;
        cw4 cw4Var5 = b80Var6.p;
        cw4 cw4Var6 = b80Var6.v2;
        cw4 cw4Var7 = b80Var6.g;
        this.o0 = new mi2(cw4Var5, cw4Var6, cw4Var7, b80Var6.q, b80Var6.D, b80Var6.I0, b80Var6.u0, b80Var6.B, b80Var6.A);
        this.p0 = new o81(this.c0);
        this.q0 = new s81(new jf0(new e7(this.b, this.g, b80Var6.P2, cw4Var7)));
        b80 b80Var7 = this.a;
        this.r0 = new w81(b80Var7.B3);
        this.s0 = new u81(b80Var7.J1);
        LinkedHashMap linkedHashMapC2 = defpackage.dk0.c(4);
        o81 o81Var = this.p0;
        if (o81Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC2.put("InspectorAdLifecycleMonitorLoadListener", o81Var);
        s81 s81Var = this.q0;
        if (s81Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC2.put("adUnitStatsTrackerAdLoadListener", s81Var);
        w81 w81Var = this.r0;
        if (w81Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC2.put("debugSignalsAdLoadListener", w81Var);
        u81 u81Var = this.s0;
        if (u81Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC2.put("customTabsConnectionInitializationTaskInternalAdLoadListener", u81Var);
        jf0 jf0Var3 = new jf0(new y41(this.a.q, new we1(linkedHashMapC2)));
        this.t0 = jf0Var3;
        b80 b80Var8 = this.a;
        this.u0 = new jf0(new pg2(b80Var8.q, b80Var8.g, this.o0, b80Var8.A3, jf0Var3, this.d, this.c));
        this.v0 = new u90(e41.a(qd2Var));
    }

    public final void a() {
        t6 t6Var = this.t;
        b80 b80Var = this.a;
        cw4 cw4Var = b80Var.p;
        this.u = new ot2(t6Var, cw4Var);
        this.v = new rt2(b80Var.H2, cw4Var);
        this.w = new ft2(b80Var.A1, cw4Var);
        this.x = new st2(b80Var.I2, cw4Var);
        this.y = new tt2(b80Var.k2, cw4Var);
        this.z = new ut2(b80Var.m2, cw4Var);
        this.A = new vt2(new wp(this.m, b80Var.x0, this.g, b80Var.i1), cw4Var);
        this.B = new xt2(b80Var.J2, cw4Var);
        cw4 cw4VarA = rv2.a(new mh0(cw4Var));
        b80 b80Var2 = this.a;
        cw4 cw4Var2 = b80Var2.p;
        this.C = new zt2(cw4VarA, cw4Var2);
        this.D = new bu2(b80Var2.K2, cw4Var2);
        this.E = new du2(cw4Var2, new zg1(b80Var2.e0));
        this.F = new eu2(b80Var2.L2, cw4Var2);
        this.G = new fu2(b80Var2.C1, cw4Var2);
        this.H = new hu2(b80Var2.M2, cw4Var2);
        this.I = new iu2(b80Var2.N2, cw4Var2);
        this.J = new pu2(b80Var2.G1, cw4Var2);
        cw4 cw4VarA2 = rv2.a(new sy2(b80Var2.q1));
        b80 b80Var3 = this.a;
        cw4 cw4Var3 = b80Var3.p;
        this.K = new gt2(cw4VarA2, cw4Var3);
        this.L = new ou2(b80Var3.O2, cw4Var3);
        this.M = new jt2(b80Var3.y1, cw4Var3);
        this.N = new ju2(new jf0(new be2(b80Var3.E2, b80Var3.P2, this.g, b80Var3.e0)), this.a.p);
    }

    public final void a(d01 d01Var, ke2 ke2Var) {
        jf0 jf0Var = new jf0(new jh2(this.b));
        b80 b80Var = this.a;
        cw4 cw4Var = b80Var.p;
        this.O = new ku2(jf0Var, cw4Var);
        this.P = new mu2(b80Var.E1, cw4Var);
        this.Q = new pt2(b80Var.Q2, cw4Var);
        e41 e41Var = vk4.a;
        e41 e41Var2 = b80Var.e;
        this.R = new lu2(new rl2(cw4Var, this.l, e41Var, new jl2(cw4Var, e41Var2, b80Var.g, b80Var.x0, b80Var.z, b80Var.v0, b80Var.q, b80Var.A, b80Var.B), this.m, this.g), cw4Var);
        this.S = new nu2(b80Var.R2, cw4Var);
        this.T = new qu2(b80Var.S2, cw4Var);
        this.U = new lt2(b80Var.i2, cw4Var);
        this.V = new au2(b80Var.T2, cw4Var);
        this.W = new cu2(new i31(b80Var.W0), cw4Var);
        this.X = new qt2(b80Var.U2, cw4Var);
        this.Y = new yt2(new ef0(e41Var2), cw4Var);
        this.Z = new wt2(b80Var.V2, cw4Var);
        this.a0 = new gu2(new jf0(new n22(e41.a(ke2Var))), this.a.p);
        int i = qo2.c;
        po2 po2Var = new po2(39);
        po2Var.a(this.i);
        po2Var.a(this.j);
        po2Var.a(this.k);
        po2Var.a(this.o);
        po2Var.a(this.p);
        po2Var.a(this.q);
        po2Var.a(this.u);
        po2Var.a(this.v);
        po2Var.a(this.w);
        po2Var.a(this.x);
        po2Var.a(this.y);
        po2Var.a(this.z);
        po2Var.a(this.A);
        po2Var.a(this.B);
        po2Var.a(this.C);
        po2Var.a(this.D);
        po2Var.a(this.E);
        po2Var.a(this.F);
        po2Var.a(this.G);
        po2Var.a(this.H);
        po2Var.a(this.I);
        po2Var.a(this.J);
        po2Var.a(this.K);
        po2Var.a(this.L);
        po2Var.a(this.M);
        po2Var.a(this.N);
        po2Var.a(this.O);
        po2Var.a(this.P);
        po2Var.a(this.Q);
        po2Var.a(this.R);
        po2Var.a(this.S);
        po2Var.a(this.T);
        po2Var.a(this.U);
        po2Var.a(this.V);
        po2Var.a(this.W);
        po2Var.a(this.X);
        po2Var.a(this.Y);
        po2Var.a(this.Z);
        po2Var.a(this.a0);
        this.b0 = po2Var.a();
        e41 e41VarA = e41.a(d01Var);
        this.c0 = e41VarA;
        this.d0 = new p81(e41VarA);
        this.e0 = new z81(this.a.g);
    }

    public final void a(rh2 rh2Var, defpackage.rr rrVar, Boolean bool, Boolean bool2, d6 d6Var, Integer num, defpackage.xd2 xd2Var) {
        this.b = new jf0(new x81(this.a.r0));
        this.c = new jf0(new b91(this.a.E2));
        this.d = e41.a(d6Var);
        b80 b80Var = this.a;
        this.e = rv2.a(new nu1(b80Var.k0, b80Var.g0, b80Var.D, b80Var.w, b80Var.p, b80Var.g));
        this.f = e41.a(xd2Var);
        this.g = e41.a(rrVar);
        e41 e41VarA = e41.a(num);
        this.h = e41VarA;
        b80 b80Var2 = this.a;
        ad0 ad0Var = b80Var2.q;
        e41 e41Var = this.f;
        cw4 cw4Var = b80Var2.p;
        this.i = new ct1(new mn1(ad0Var, e41Var, cw4Var, b80Var2.o1, this.g, b80Var2.M, e41VarA), cw4Var);
        this.j = new hr(b80Var2.f2, cw4Var);
        this.k = new it2(b80Var2.c2, cw4Var);
        this.l = new u90(e41Var);
        this.m = e41.a(rh2Var);
        this.n = e41.a(bool);
        e41 e41VarA2 = e41.a(bool2);
        b80 b80Var3 = this.a;
        jf0 jf0Var = new jf0(new i4(b80Var3.g, this.g, this.l, b80Var3.Q0, b80Var3.e, this.m, this.n, b80Var3.p, b80Var3.G2, e41VarA2));
        b80 b80Var4 = this.a;
        cw4 cw4Var2 = b80Var4.p;
        this.o = new kt2(jf0Var, cw4Var2);
        this.p = new nt2(new k6(b80Var4.N), cw4Var2);
        u90 u90Var = this.l;
        e41 e41Var2 = this.m;
        this.q = new mt2(new b6(u90Var, e41Var2, b80Var4.e, cw4Var2), cw4Var2);
        this.r = new a91(e41Var2);
        this.s = new ht2(this.g);
        int i = qo2.c;
        List listH = defpackage.dk0.h(1);
        List listH2 = defpackage.dk0.h(1);
        a91 a91Var = this.r;
        boolean z = po2.c;
        if (!z && a91Var == null) {
            xw.i("Codegen error? Null provider");
            return;
        }
        listH.add(a91Var);
        ht2 ht2Var = this.s;
        if (!z && ht2Var == null) {
            xw.i("Codegen error? Null provider");
            return;
        }
        listH2.add(ht2Var);
        if (!z && defpackage.dk0.d(listH)) {
            xw.i("Codegen error?  Duplicates in the provider list");
        } else if (z || !defpackage.dk0.d(listH2)) {
            this.t = new t6(new qo2(listH, listH2));
        } else {
            xw.i("Codegen error?  Duplicates in the provider list");
        }
    }

    public final void a(e91 e91Var, Boolean bool, js4 js4Var) {
        this.w0 = new jf0(new c91(this.v0, new u90(e41.a(e91Var))));
        this.x0 = e41.a(bool);
        e41 e41VarA = e41.a(js4Var);
        this.y0 = e41VarA;
        b80 b80Var = this.a;
        this.z0 = new jf0(new ck(b80Var.C3, this.w0, this.g, this.f, a74.d, this.n, this.e0, this.c, this.b, this.x0, e41VarA, b80Var.D3, this.c0, this.d));
        b80 b80Var2 = this.a;
        os1 os1Var = new os1(b80Var2.C2);
        this.A0 = os1Var;
        jf0 jf0Var = new jf0(new vk1(this.z0, new jf0(new zs1(b80Var2.G3, this.w0, this.g, this.f, this.e0, this.c, this.b, this.m, this.h, this.n, this.c0, this.x0, this.y0, os1Var, this.d)), this.a.H3, this.w0, this.g, this.f, this.e0, this.c, this.b, this.m, this.h, this.n, this.c0, this.x0, this.y0, this.A0, this.d));
        b80 b80Var3 = this.a;
        this.B0 = new jf0(new h51(this.b, this.c, this.d, this.n0, new k22(b80Var3.q, b80Var3.K, b80Var3.z3, b80Var3.g, this.u0, jf0Var), this.w0, this.j0, b80Var3.p, this.t0));
    }
}
