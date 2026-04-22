package ads_mobile_sdk;

import defpackage.bx4;
import defpackage.cw4;
import defpackage.ki4;
import defpackage.s82;
import defpackage.vk4;
import defpackage.xw;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class x80 {
    public du2 A;
    public eu2 B;
    public fu2 C;
    public hu2 D;
    public iu2 E;
    public pu2 F;
    public gt2 G;
    public ou2 H;
    public jt2 I;
    public ju2 J;
    public ku2 K;
    public mu2 L;
    public pt2 M;
    public lu2 N;
    public nu2 O;
    public qu2 P;
    public lt2 Q;
    public au2 R;
    public cu2 S;
    public qt2 T;
    public yt2 U;
    public wt2 V;
    public gu2 W;
    public qo2 X;
    public e41 Y;
    public p81 Z;
    public final b80 a;
    public z81 a0;
    public cw4 b;
    public t81 b0;
    public cw4 c;
    public v81 c0;
    public e41 d;
    public y81 d0;
    public cw4 e;
    public d91 e0;
    public hr f;
    public cw4 f0;
    public it2 g;
    public mv2 g0;
    public e41 h;
    public uo2 h0;
    public e41 i;
    public cw4 i0;
    public e41 j;
    public cw4 j0;
    public e41 k;
    public mi2 k0;
    public kt2 l;
    public o81 l0;
    public nt2 m;
    public s81 m0;
    public mt2 n;
    public w81 n0;
    public a91 o;
    public u81 o0;
    public ht2 p;
    public cw4 p0;
    public ot2 q;
    public cw4 q0;
    public rt2 r;
    public u90 r0;
    public ft2 s;
    public cw4 s0;
    public st2 t;
    public cw4 t0;
    public tt2 u;
    public cw4 u0;
    public ut2 v;
    public vt2 w;
    public xt2 x;
    public zt2 y;
    public bu2 z;

    public x80(b80 b80Var, rh2 rh2Var, defpackage.rr rrVar, qd2 qd2Var, e91 e91Var, d01 d01Var, Boolean bool, ke2 ke2Var, Boolean bool2, d6 d6Var) {
        this.a = b80Var;
        a(rh2Var, rrVar, bool, bool2, d6Var);
        a();
        a(d01Var, ke2Var);
        a(qd2Var, e91Var);
        b();
    }

    public final void a(qd2 qd2Var, e91 e91Var) {
        this.e0 = new d91(this.a.m3);
        e41 e41Var = we1.b;
        bx4 bx4Var = new bx4(6);
        bx4Var.a("configLoaderRefreshSignalRequestedListener", this.a.W2);
        bx4Var.a("InspectorAdLifecycleMonitorRequestListener", this.Z);
        bx4Var.a("adUnitStatsTrackerSignalsRequestedListener", this.b0);
        bx4Var.a("customTabsConnectionInitializationTask", this.c0);
        bx4Var.a("nativeSingletonPreloaderAsInternalAdRequestEventListener", this.d0);
        bx4Var.a("webViewProfileOptimizerAdRequestListener", this.e0);
        jf0 jf0Var = new jf0(new n51(this.a.q, new we1(bx4Var.a)));
        this.f0 = jf0Var;
        qo2 qo2Var = this.X;
        b80 b80Var = this.a;
        this.g0 = new mv2(qo2Var, b80Var.t, b80Var.q, b80Var.p, this.h, jf0Var);
        this.h0 = new uo2(b80Var.g0);
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(5);
        uo2 uo2Var = this.h0;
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
        this.i0 = new jf0(new m(s82.l(linkedHashMapC, "setTestMode", cw4Var4, linkedHashMapC)));
        e41 e41Var2 = vk4.a;
        b80 b80Var2 = this.a;
        jf0 jf0Var2 = new jf0(new dh2(b80Var2.p, b80Var2.e0, b80Var2.A, b80Var2.n3, e41Var2, b80Var2.r0, b80Var2.k0, b80Var2.F, b80Var2.e));
        b80 b80Var3 = this.a;
        this.j0 = new jf0(new bv1(b80Var3.k0, this.e, this.g0, this.h, this.f0, this.i0, jf0Var2, b80Var3.z3, b80Var3.p, b80Var3.r0, b80Var3.A, b80Var3.Z1));
        b80 b80Var4 = this.a;
        cw4 cw4Var5 = b80Var4.p;
        cw4 cw4Var6 = b80Var4.v2;
        cw4 cw4Var7 = b80Var4.g;
        this.k0 = new mi2(cw4Var5, cw4Var6, cw4Var7, b80Var4.q, b80Var4.D, b80Var4.I0, b80Var4.u0, b80Var4.B, b80Var4.A);
        this.l0 = new o81(this.Y);
        this.m0 = new s81(new jf0(new e7(this.b, this.h, b80Var4.P2, cw4Var7)));
        b80 b80Var5 = this.a;
        this.n0 = new w81(b80Var5.B3);
        this.o0 = new u81(b80Var5.J1);
        LinkedHashMap linkedHashMapC2 = defpackage.dk0.c(4);
        o81 o81Var = this.l0;
        if (o81Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC2.put("InspectorAdLifecycleMonitorLoadListener", o81Var);
        s81 s81Var = this.m0;
        if (s81Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC2.put("adUnitStatsTrackerAdLoadListener", s81Var);
        w81 w81Var = this.n0;
        if (w81Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC2.put("debugSignalsAdLoadListener", w81Var);
        u81 u81Var = this.o0;
        if (u81Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC2.put("customTabsConnectionInitializationTaskInternalAdLoadListener", u81Var);
        jf0 jf0Var3 = new jf0(new y41(this.a.q, new we1(linkedHashMapC2)));
        this.p0 = jf0Var3;
        b80 b80Var6 = this.a;
        this.q0 = new jf0(new pg2(b80Var6.q, b80Var6.g, this.k0, b80Var6.A3, jf0Var3, this.d, this.c));
        this.r0 = new u90(e41.a(qd2Var));
        jf0 jf0Var4 = new jf0(new c91(this.r0, new u90(e41.a(e91Var))));
        this.s0 = jf0Var4;
        b80 b80Var7 = this.a;
        this.t0 = new jf0(new na1(b80Var7.E3, jf0Var4, this.h, this.a0, this.c, this.b, this.j, this.k, this.Y, b80Var7.F3, this.d));
    }

    public final void b() {
        b80 b80Var = this.a;
        this.u0 = new jf0(new h51(this.b, this.c, this.d, this.j0, new k22(b80Var.q, b80Var.K, b80Var.z3, b80Var.g, this.q0, this.t0), this.s0, this.f0, b80Var.p, this.p0));
    }

    public final void a() {
        b80 b80Var = this.a;
        cw4 cw4Var = b80Var.k2;
        cw4 cw4Var2 = b80Var.p;
        this.u = new tt2(cw4Var, cw4Var2);
        this.v = new ut2(b80Var.m2, cw4Var2);
        this.w = new vt2(new wp(this.j, b80Var.x0, this.h, b80Var.i1), cw4Var2);
        this.x = new xt2(b80Var.J2, cw4Var2);
        cw4 cw4VarA = rv2.a(new mh0(cw4Var2));
        b80 b80Var2 = this.a;
        cw4 cw4Var3 = b80Var2.p;
        this.y = new zt2(cw4VarA, cw4Var3);
        this.z = new bu2(b80Var2.K2, cw4Var3);
        this.A = new du2(cw4Var3, new zg1(b80Var2.e0));
        this.B = new eu2(b80Var2.L2, cw4Var3);
        this.C = new fu2(b80Var2.C1, cw4Var3);
        this.D = new hu2(b80Var2.M2, cw4Var3);
        this.E = new iu2(b80Var2.N2, cw4Var3);
        this.F = new pu2(b80Var2.G1, cw4Var3);
        cw4 cw4VarA2 = rv2.a(new sy2(b80Var2.q1));
        b80 b80Var3 = this.a;
        cw4 cw4Var4 = b80Var3.p;
        this.G = new gt2(cw4VarA2, cw4Var4);
        this.H = new ou2(b80Var3.O2, cw4Var4);
        this.I = new jt2(b80Var3.y1, cw4Var4);
        this.J = new ju2(new jf0(new be2(b80Var3.E2, b80Var3.P2, this.h, b80Var3.e0)), this.a.p);
        jf0 jf0Var = new jf0(new jh2(this.b));
        b80 b80Var4 = this.a;
        cw4 cw4Var5 = b80Var4.p;
        this.K = new ku2(jf0Var, cw4Var5);
        this.L = new mu2(b80Var4.E1, cw4Var5);
        this.M = new pt2(b80Var4.Q2, cw4Var5);
    }

    public final void a(d01 d01Var, ke2 ke2Var) {
        e41 e41Var = vk4.a;
        b80 b80Var = this.a;
        cw4 cw4Var = b80Var.p;
        e41 e41Var2 = b80Var.e;
        this.N = new lu2(new rl2(cw4Var, this.i, e41Var, new jl2(cw4Var, e41Var2, b80Var.g, b80Var.x0, b80Var.z, b80Var.v0, b80Var.q, b80Var.A, b80Var.B), this.j, this.h), cw4Var);
        this.O = new nu2(b80Var.R2, cw4Var);
        this.P = new qu2(b80Var.S2, cw4Var);
        this.Q = new lt2(b80Var.i2, cw4Var);
        this.R = new au2(b80Var.T2, cw4Var);
        this.S = new cu2(new i31(b80Var.W0), cw4Var);
        this.T = new qt2(b80Var.U2, cw4Var);
        this.U = new yt2(new ef0(e41Var2), cw4Var);
        this.V = new wt2(b80Var.V2, cw4Var);
        this.W = new gu2(new jf0(new n22(e41.a(ke2Var))), this.a.p);
        int i = qo2.c;
        po2 po2Var = new po2(38);
        po2Var.a(this.f);
        po2Var.a(this.g);
        po2Var.a(this.l);
        po2Var.a(this.m);
        po2Var.a(this.n);
        po2Var.a(this.q);
        po2Var.a(this.r);
        po2Var.a(this.s);
        po2Var.a(this.t);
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
        this.X = po2Var.a();
        e41 e41VarA = e41.a(d01Var);
        this.Y = e41VarA;
        this.Z = new p81(e41VarA);
        b80 b80Var2 = this.a;
        z81 z81Var = new z81(b80Var2.g);
        this.a0 = z81Var;
        this.b0 = new t81(new jf0(new cx2(b80Var2.P2, b80Var2.E2, this.b, z81Var)));
        b80 b80Var3 = this.a;
        this.c0 = new v81(b80Var3.J1);
        this.d0 = new y81(b80Var3.l3);
    }

    public final void a(rh2 rh2Var, defpackage.rr rrVar, Boolean bool, Boolean bool2, d6 d6Var) {
        this.b = new jf0(new x81(this.a.r0));
        this.c = new jf0(new b91(this.a.E2));
        this.d = e41.a(d6Var);
        b80 b80Var = this.a;
        this.e = rv2.a(new nu1(b80Var.k0, b80Var.g0, b80Var.D, b80Var.w, b80Var.p, b80Var.g));
        b80 b80Var2 = this.a;
        cw4 cw4Var = b80Var2.f2;
        cw4 cw4Var2 = b80Var2.p;
        this.f = new hr(cw4Var, cw4Var2);
        this.g = new it2(b80Var2.c2, cw4Var2);
        this.h = e41.a(rrVar);
        this.i = vk4.a;
        this.j = e41.a(rh2Var);
        this.k = e41.a(bool);
        e41 e41VarA = e41.a(bool2);
        b80 b80Var3 = this.a;
        jf0 jf0Var = new jf0(new i4(b80Var3.g, this.h, this.i, b80Var3.Q0, b80Var3.e, this.j, this.k, b80Var3.p, b80Var3.G2, e41VarA));
        b80 b80Var4 = this.a;
        cw4 cw4Var3 = b80Var4.p;
        this.l = new kt2(jf0Var, cw4Var3);
        this.m = new nt2(new k6(b80Var4.N), cw4Var3);
        e41 e41Var = this.i;
        e41 e41Var2 = this.j;
        this.n = new mt2(new b6(e41Var, e41Var2, b80Var4.e, cw4Var3), cw4Var3);
        this.o = new a91(e41Var2);
        this.p = new ht2(this.h);
        int i = qo2.c;
        List listH = defpackage.dk0.h(1);
        List listH2 = defpackage.dk0.h(1);
        a91 a91Var = this.o;
        boolean z = po2.c;
        if (!z && a91Var == null) {
            xw.i("Codegen error? Null provider");
            return;
        }
        listH.add(a91Var);
        ht2 ht2Var = this.p;
        if (!z && ht2Var == null) {
            xw.i("Codegen error? Null provider");
            return;
        }
        listH2.add(ht2Var);
        if (!z && defpackage.dk0.d(listH)) {
            xw.i("Codegen error?  Duplicates in the provider list");
            return;
        }
        if (!z && defpackage.dk0.d(listH2)) {
            xw.i("Codegen error?  Duplicates in the provider list");
            return;
        }
        t6 t6Var = new t6(new qo2(listH, listH2));
        b80 b80Var5 = this.a;
        cw4 cw4Var4 = b80Var5.p;
        this.q = new ot2(t6Var, cw4Var4);
        this.r = new rt2(b80Var5.H2, cw4Var4);
        this.s = new ft2(b80Var5.A1, cw4Var4);
        this.t = new st2(b80Var5.I2, cw4Var4);
    }
}
