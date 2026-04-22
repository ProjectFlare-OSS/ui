package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.ki4;
import defpackage.ol3;
import defpackage.tj4;
import defpackage.vk4;
import defpackage.xw;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sa0 implements tj4 {
    public zt2 A;
    public bu2 B;
    public du2 C;
    public eu2 D;
    public fu2 E;
    public hu2 F;
    public iu2 G;
    public pu2 H;
    public gt2 I;
    public ou2 J;
    public jt2 K;
    public ju2 L;
    public ku2 M;
    public mu2 N;
    public pt2 O;
    public lu2 P;
    public nu2 Q;
    public qu2 R;
    public lt2 S;
    public au2 T;
    public cu2 U;
    public qt2 V;
    public yt2 W;
    public wt2 X;
    public gu2 Y;
    public qo2 Z;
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
    public sr2 f;
    public mv2 f0;
    public rr2 g;
    public cw4 g0;
    public tr2 h;
    public it2 i;
    public e41 j;
    public e41 k;
    public mr2 l;
    public e41 m;
    public kt2 n;
    public nt2 o;
    public mt2 p;
    public a91 q;
    public ht2 r;
    public ot2 s;
    public rt2 t;
    public ft2 u;
    public st2 v;
    public tt2 w;
    public ut2 x;
    public vt2 y;
    public xt2 z;

    public sa0(b80 b80Var, ol3 ol3Var, defpackage.rr rrVar, Boolean bool, Boolean bool2) {
        this.a = b80Var;
        a(ol3Var, rrVar, bool, bool2);
        b();
        c();
        d();
    }

    public final void a(ol3 ol3Var, defpackage.rr rrVar, Boolean bool, Boolean bool2) {
        this.b = new jf0(new x81(this.a.r0));
        this.c = new jf0(new b91(this.a.E2));
        this.d = e41.a(ol3Var);
        e41 e41Var = vk4.a;
        this.e = new jf0(new c91(e41Var, e41Var));
        b80 b80Var = this.a;
        cw4 cw4Var = b80Var.p;
        cw4 cw4Var2 = b80Var.l1;
        e41 e41Var2 = this.d;
        this.f = new sr2(new pr2(cw4Var, cw4Var2, e41Var2), cw4Var);
        this.g = new rr2(new mm2(e41Var2), cw4Var);
        this.h = new tr2(b80Var.f2, cw4Var, e41Var2);
        this.i = new it2(b80Var.c2, cw4Var);
        this.j = e41.a(rrVar);
        this.k = e41Var;
        this.l = new mr2(this.d);
        this.m = e41.a(bool);
        e41 e41VarA = e41.a(bool2);
        b80 b80Var2 = this.a;
        jf0 jf0Var = new jf0(new i4(b80Var2.g, this.j, this.k, b80Var2.Q0, b80Var2.e, this.l, this.m, b80Var2.p, b80Var2.G2, e41VarA));
        b80 b80Var3 = this.a;
        cw4 cw4Var3 = b80Var3.p;
        this.n = new kt2(jf0Var, cw4Var3);
        this.o = new nt2(new k6(b80Var3.N), cw4Var3);
        e41 e41Var3 = this.k;
        mr2 mr2Var = this.l;
        this.p = new mt2(new b6(e41Var3, mr2Var, b80Var3.e, cw4Var3), cw4Var3);
        this.q = new a91(mr2Var);
        this.r = new ht2(this.j);
    }

    public final void b() {
        int i = qo2.c;
        List listH = defpackage.dk0.h(1);
        List listH2 = defpackage.dk0.h(1);
        a91 a91Var = this.q;
        boolean z = po2.c;
        if (!z && a91Var == null) {
            xw.i("Codegen error? Null provider");
            return;
        }
        listH.add(a91Var);
        ht2 ht2Var = this.r;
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
        b80 b80Var = this.a;
        cw4 cw4Var = b80Var.p;
        this.s = new ot2(t6Var, cw4Var);
        this.t = new rt2(b80Var.H2, cw4Var);
        this.u = new ft2(b80Var.A1, cw4Var);
        this.v = new st2(b80Var.I2, cw4Var);
        this.w = new tt2(b80Var.k2, cw4Var);
        this.x = new ut2(b80Var.m2, cw4Var);
        this.y = new vt2(new wp(this.l, b80Var.x0, this.j, b80Var.i1), cw4Var);
        this.z = new xt2(b80Var.J2, cw4Var);
        cw4 cw4VarA = rv2.a(new mh0(cw4Var));
        b80 b80Var2 = this.a;
        cw4 cw4Var2 = b80Var2.p;
        this.A = new zt2(cw4VarA, cw4Var2);
        this.B = new bu2(b80Var2.K2, cw4Var2);
        this.C = new du2(cw4Var2, new zg1(b80Var2.e0));
        this.D = new eu2(b80Var2.L2, cw4Var2);
        this.E = new fu2(b80Var2.C1, cw4Var2);
        this.F = new hu2(b80Var2.M2, cw4Var2);
        this.G = new iu2(b80Var2.N2, cw4Var2);
        this.H = new pu2(b80Var2.G1, cw4Var2);
        cw4 cw4VarA2 = rv2.a(new sy2(b80Var2.q1));
        b80 b80Var3 = this.a;
        cw4 cw4Var3 = b80Var3.p;
        this.I = new gt2(cw4VarA2, cw4Var3);
        this.J = new ou2(b80Var3.O2, cw4Var3);
        this.K = new jt2(b80Var3.y1, cw4Var3);
    }

    public final void c() {
        b80 b80Var = this.a;
        this.L = new ju2(new jf0(new be2(b80Var.E2, b80Var.P2, this.j, b80Var.e0)), this.a.p);
        jf0 jf0Var = new jf0(new jh2(this.b));
        b80 b80Var2 = this.a;
        cw4 cw4Var = b80Var2.p;
        this.M = new ku2(jf0Var, cw4Var);
        this.N = new mu2(b80Var2.E1, cw4Var);
        this.O = new pt2(b80Var2.Q2, cw4Var);
        u90 u90Var = new u90(this.d);
        b80 b80Var3 = this.a;
        cw4 cw4Var2 = b80Var3.p;
        e41 e41Var = b80Var3.e;
        this.P = new lu2(new rl2(cw4Var2, this.k, u90Var, new jl2(cw4Var2, e41Var, b80Var3.g, b80Var3.x0, b80Var3.z, b80Var3.v0, b80Var3.q, b80Var3.A, b80Var3.B), this.l, this.j), cw4Var2);
        this.Q = new nu2(b80Var3.R2, cw4Var2);
        this.R = new qu2(b80Var3.S2, cw4Var2);
        this.S = new lt2(b80Var3.i2, cw4Var2);
        this.T = new au2(b80Var3.T2, cw4Var2);
        this.U = new cu2(new i31(b80Var3.W0), cw4Var2);
        this.V = new qt2(b80Var3.U2, cw4Var2);
        this.W = new yt2(new ef0(e41Var), cw4Var2);
        this.X = new wt2(b80Var3.V2, cw4Var2);
        this.Y = new gu2(new jf0(new n22(new jf0(defpackage.w22.h))), this.a.p);
        int i = qo2.c;
        po2 po2Var = new po2(40);
        po2Var.a(this.f);
        po2Var.a(this.g);
        po2Var.a(this.h);
        po2Var.a(this.i);
        po2Var.a(this.n);
        po2Var.a(this.o);
        po2Var.a(this.p);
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
        po2Var.a(this.X);
        po2Var.a(this.Y);
        this.Z = po2Var.a();
        this.a0 = new z81(this.a.g);
    }

    public final void d() {
        b80 b80Var = this.a;
        this.b0 = new t81(new jf0(new cx2(b80Var.P2, b80Var.E2, this.b, this.a0)));
        b80 b80Var2 = this.a;
        this.c0 = new v81(b80Var2.J1);
        this.d0 = new y81(b80Var2.l3);
        this.e0 = new d91(b80Var2.m3);
        e41 e41Var = we1.b;
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(5);
        rg rgVar = this.a.W2;
        if (rgVar == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("configLoaderRefreshSignalRequestedListener", rgVar);
        t81 t81Var = this.b0;
        if (t81Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("adUnitStatsTrackerSignalsRequestedListener", t81Var);
        v81 v81Var = this.c0;
        if (v81Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("customTabsConnectionInitializationTask", v81Var);
        y81 y81Var = this.d0;
        if (y81Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("nativeSingletonPreloaderAsInternalAdRequestEventListener", y81Var);
        d91 d91Var = this.e0;
        if (d91Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("webViewProfileOptimizerAdRequestListener", d91Var);
        jf0 jf0Var = new jf0(new n51(this.a.q, new we1(linkedHashMapC)));
        qo2 qo2Var = this.Z;
        b80 b80Var3 = this.a;
        cw4 cw4Var = b80Var3.t;
        ad0 ad0Var = b80Var3.q;
        cw4 cw4Var2 = b80Var3.p;
        this.f0 = new mv2(qo2Var, cw4Var, ad0Var, cw4Var2, this.j, jf0Var);
        jf0 jf0Var2 = new jf0(new dh2(cw4Var2, b80Var3.e0, b80Var3.A, b80Var3.n3, vk4.a, b80Var3.r0, b80Var3.k0, b80Var3.F, b80Var3.e));
        b80 b80Var4 = this.a;
        this.g0 = new jf0(new os2(b80Var4.x2, b80Var4.K, this.b, this.c, this.d, b80Var4.B, this.e, b80Var4.F2, this.f0, b80Var4.k0, b80Var4.r0, b80Var4.p, jf0Var2, b80Var4.A));
    }

    @Override // defpackage.tj4
    public final ns2 a() {
        return (ns2) this.g0.get();
    }
}
