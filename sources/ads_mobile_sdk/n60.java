package ads_mobile_sdk;

import android.view.View;
import defpackage.bx4;
import defpackage.cw4;
import defpackage.d55;
import defpackage.et4;
import defpackage.io4;
import defpackage.ki4;
import defpackage.n52;
import defpackage.s82;
import defpackage.ts4;
import defpackage.vk4;
import defpackage.vk5;
import defpackage.xw;
import defpackage.z15;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n60 implements et4 {
    public e41 A;
    public py A0;
    public e41 B;
    public ry B0;
    public cw4 C;
    public ty C0;
    public cw4 D;
    public uy D0;
    public cw4 E;
    public my E0;
    public e41 F;
    public sy F0;
    public cw4 G;
    public qy G0;
    public cw4 H;
    public cg2 H0;
    public cw4 I;
    public jy I0;
    public cw4 J;
    public cw4 J0;
    public cw4 K;
    public cw4 K0;
    public cw4 L;
    public cw4 L0;
    public cw4 M;
    public cw4 M0;
    public cw4 N;
    public xy N0;
    public cw4 O;
    public cw4 O0;
    public cw4 P;
    public cw4 P0;
    public cw4 Q;
    public we1 Q0;
    public ay R;
    public cw4 R0;
    public ey S;
    public bz S0;
    public dy T;
    public wy T0;
    public cy U;
    public yy U0;
    public cw4 V;
    public cz V0;
    public cw4 W;
    public az W0;
    public cw4 X;
    public zy X0;
    public fy Y;
    public ij0 Y0;
    public iy Z;
    public cw4 Z0;
    public final b80 a;
    public hy a0;
    public e41 b;
    public ky b0;
    public cw4 c;
    public gy c0;
    public e41 d;
    public ly d0;
    public e41 e;
    public vy e0;
    public u90 f;
    public ny f0;
    public u90 g;
    public oy g0;
    public u90 h;
    public cw4 h0;
    public cw4 i;
    public g02 i0;
    public e41 j;
    public e41 j0;
    public u90 k;
    public u53 k0;
    public cw4 l;
    public v53 l0;
    public e41 m;
    public z53 m0;
    public u90 n;
    public b63 n0;
    public ad0 o;
    public ad0 o0;
    public wi1 p;
    public c63 p0;
    public e41 q;
    public d63 q0;
    public cw4 r;
    public e63 r0;
    public cw4 s;
    public f63 s0;
    public cw4 t;
    public w53 t0;
    public xi1 u;
    public x53 u0;
    public li2 v;
    public y53 v0;
    public u90 w;
    public g63 w0;
    public e41 x;
    public a63 x0;
    public e41 y;
    public i53 y0;
    public cw4 z;
    public bw1 z0;

    public n60(b80 b80Var, defpackage.rr rrVar, rh2 rh2Var, Integer num, h1 h1Var, qs qsVar, co2 co2Var, qd2 qd2Var, e91 e91Var, eg2 eg2Var, o6 o6Var, t32 t32Var, View view, z15 z15Var, bs0 bs0Var, ss0 ss0Var, n40 n40Var) {
        this.a = b80Var;
        a(h1Var, qsVar, qd2Var, e91Var, eg2Var, o6Var, view, z15Var, bs0Var, ss0Var);
        a(rrVar, rh2Var, num, co2Var, t32Var);
        g();
        a(n40Var);
        h();
        i();
    }

    public final void a(defpackage.rr rrVar, rh2 rh2Var, Integer num, co2 co2Var, t32 t32Var) {
        this.u = new xi1(new jf0(new th1(this.t)));
        b80 b80Var = this.a;
        this.v = new li2(this.d, this.e, new mi2(b80Var.p, b80Var.v2, b80Var.g, b80Var.q, b80Var.D, b80Var.I0, b80Var.u0, b80Var.B, b80Var.A));
        this.w = new u90(this.b);
        this.x = e41.a(co2Var);
        this.y = e41.a(num);
        this.z = new jf0(n52.e);
        this.A = e41.a(t32Var);
        e41 e41VarA = e41.a(rh2Var);
        this.B = e41VarA;
        this.C = new jf0(new ns(e41VarA));
        int i = qo2.c;
        List listH = defpackage.dk0.h(1);
        List listH2 = defpackage.dk0.h(0);
        cw4 cw4Var = this.C;
        boolean z = po2.c;
        if (!z && cw4Var == null) {
            xw.i("Codegen error? Null provider");
            return;
        }
        listH.add(cw4Var);
        if (!z && defpackage.dk0.d(listH)) {
            xw.i("Codegen error?  Duplicates in the provider list");
            return;
        }
        if (!z && defpackage.dk0.d(listH2)) {
            xw.i("Codegen error?  Duplicates in the provider list");
            return;
        }
        qo2 qo2Var = new qo2(listH, listH2);
        b80 b80Var2 = this.a;
        this.D = new jf0(new g43(b80Var2.B, b80Var2.A3, b80Var2.N, this.v, this.w, this.x, this.d, this.i, this.y, b80Var2.g, this.z, b80Var2.e4, this.A, this.o, b80Var2.E2, qo2Var, b80Var2.p));
        b80 b80Var3 = this.a;
        this.E = new jf0(new qd0(b80Var3.q, b80Var3.p, this.i, b80Var3.B));
        e41 e41VarA2 = e41.a(rrVar);
        this.F = e41VarA2;
        this.G = new jf0(new g7(this.a.P2, e41VarA2));
        e41 e41Var = this.d;
        b80 b80Var4 = this.a;
        this.H = new jf0(new z32(e41Var, b80Var4.f4, b80Var4.p));
        b80 b80Var5 = this.a;
        jf0 jf0Var = new jf0(new ry1(b80Var5.I, this.d, b80Var5.p, b80Var5.s));
        this.I = jf0Var;
        b80 b80Var6 = this.a;
        jf0 jf0Var2 = new jf0(new ey1(b80Var6.s, b80Var6.t, this.d, b80Var6.I, this.m, jf0Var, b80Var6.p));
        this.J = jf0Var2;
        this.K = new jf0(new xa3(this.j, jf0Var2));
        b80 b80Var7 = this.a;
        this.L = new jf0(new am2(b80Var7.v, this.d, b80Var7.M, b80Var7.D, this.B, b80Var7.p));
        e41 e41Var2 = we1.b;
        bx4 bx4Var = new bx4(8);
        bx4Var.a("MraidAdEventListener", this.u);
        bx4Var.a("TrackingPingMonitorAsAdEventListener", this.D);
        bx4Var.a("DelegatingAdEventListener", this.E);
        bx4Var.a("AdStatsTrackerListener", this.G);
        bx4Var.a("PlayPrewarmListener", this.H);
        bx4Var.a("WebViewLifecycleMonitor", this.K);
        bx4Var.a("SafeBrowsingLifecycleMonitor", this.L);
        bx4Var.a("OmidMonitorAsAdEventListener", this.J);
        ad0.a(this.o, new jf0(new f2(this.a.q, new we1(bx4Var.a), this.d)));
        this.M = new jf0(new e61(this.b, this.c, this.d, this.e, this.i, this.k, this.o, this.E, this.a.t1, this.L, this.A, this.q));
        this.N = new jf0(new kj2(this.a.q, we1.b));
    }

    @Override // defpackage.cy4
    public final qy1 e() {
        throw null;
    }

    @Override // defpackage.cy4
    public final io4 f() {
        return (io4) this.O.get();
    }

    public final void g() {
        this.O = new jf0(new b03(this.a.q, this.d, this.o, this.N, new jf0(new g13(this.a.q, we1.b)), vk4.a));
        b80 b80Var = this.a;
        this.P = new jf0(new ic0(b80Var.e, b80Var.q, b80Var.q2, b80Var.p, this.F, this.d, this.i));
        jf0 jf0Var = new jf0(new fe(this.o));
        this.Q = jf0Var;
        this.R = new ay(jf0Var);
        this.S = new ey();
        b80 b80Var2 = this.a;
        this.T = new dy(b80Var2.X3);
        this.U = new cy(b80Var2.Y2);
        jf0 jf0Var2 = new jf0(defpackage.ll0.d);
        this.V = jf0Var2;
        li2 li2Var = this.v;
        b80 b80Var3 = this.a;
        jf0 jf0Var3 = new jf0(new ii(li2Var, jf0Var2, b80Var3.g0, b80Var3.r0, b80Var3.p, b80Var3.A));
        this.W = jf0Var3;
        b80 b80Var4 = this.a;
        jf0 jf0Var4 = new jf0(new zp(b80Var4.N, this.o, jf0Var3, b80Var4.e4, this.d));
        this.X = jf0Var4;
        this.Y = new fy(jf0Var4);
        b80 b80Var5 = this.a;
        this.Z = new iy(b80Var5.g4);
        this.a0 = new hy(b80Var5.U3);
        this.b0 = new ky(b80Var5.g3);
        this.c0 = new gy(b80Var5.W3);
        this.d0 = new ly(b80Var5.V3);
        this.e0 = new vy(new jf0(new zd1(b80Var5.q0, this.d)));
        b80 b80Var6 = this.a;
        cw4 cw4Var = b80Var6.d4;
        cw4 cw4Var2 = b80Var6.t;
        qj1 qj1Var = new qj1(cw4Var, cw4Var2);
        cw4 cw4Var3 = b80Var6.H;
        ad0 ad0Var = b80Var6.q;
        cw4 cw4Var4 = b80Var6.D;
        cw4 cw4Var5 = b80Var6.z;
        this.f0 = new ny(new jf0(new ni1(qj1Var, this.t, b80Var6.h4, new xj1(cw4Var3, cw4Var, cw4Var2, ad0Var, cw4Var4, cw4Var5, b80Var6.B, this.i), new zj1(this.s), cw4Var5, this.L)));
    }

    public final void h() {
        e41 e41Var = this.d;
        b80 b80Var = this.a;
        jf0 jf0Var = new jf0(new l42(e41Var, b80Var.g, this.e, b80Var.q, b80Var.B));
        ad0 ad0Var = this.o0;
        b80 b80Var2 = this.a;
        ad0.a(ad0Var, new jf0(new p02(b80Var2.e, b80Var2.p, b80Var2.M, b80Var2.N, this.o, b80Var2.z, this.i0, this.y0, this.t, this.W, this.B, b80Var2.I1, b80Var2.e4, this.d, this.L, this.z0, jf0Var)));
        this.A0 = new py(this.o0);
        b80 b80Var3 = this.a;
        this.B0 = new ry(b80Var3.b0);
        this.C0 = new ty(b80Var3.T3);
        this.D0 = new uy(b80Var3.S3);
        this.E0 = new my(b80Var3.Z);
        this.F0 = new sy(b80Var3.c3);
        this.G0 = new qy(b80Var3.e3);
        this.H0 = new cg2(new jf0(new ff2(this.q)));
        e41 e41Var2 = we1.b;
        bx4 bx4Var = new bx4(21);
        bx4Var.a("/appEvent", this.R);
        bx4Var.a("/canOpenURLs", this.S);
        bx4Var.a("/canOpenIntents", this.T);
        bx4Var.a("/canOpenApp", this.U);
        bx4Var.a("/click", this.Y);
        bx4Var.a("/contentHeight", this.Z);
        bx4Var.a("/delayPageLoaded", this.a0);
        bx4Var.a("/httpTrack", this.b0);
        bx4Var.a("/instrument", this.c0);
        bx4Var.a("/getLocationInfo", this.d0);
        bx4Var.a("/logScionEvent", this.e0);
        bx4Var.a("/mraid", this.f0);
        bx4Var.a("/mraidLoaded", this.g0);
        bx4Var.a("/open", this.A0);
        bx4Var.a("/result", this.B0);
        bx4Var.a("/video", this.C0);
        bx4Var.a("/videoMeta", this.D0);
        bx4Var.a("/log", this.E0);
        bx4Var.a("/setPAIDPersonalizationEnabled", this.F0);
        bx4Var.a("/resetPAID", this.G0);
        bx4Var.a("/refresh", this.H0);
        this.I0 = new jy(new we1(bx4Var.a));
        e41 e41Var3 = this.F;
        b80 b80Var4 = this.a;
        this.J0 = new jf0(new li0(e41Var3, b80Var4.q0, this.d, b80Var4.q));
        this.K0 = new jf0(new ej(this.a.t, this.q));
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(2);
        cw4 cw4Var = this.J0;
        if (cw4Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("FirebaseAnalyticsAdEventListener", cw4Var);
        cw4 cw4Var2 = this.K0;
        if (cw4Var2 == null) {
            ki4.q("provider");
            return;
        }
        this.L0 = new jf0(new g8(this.a.t, s82.l(linkedHashMapC, "BannerAdVisibilityChangedEventListener", cw4Var2, linkedHashMapC)));
        this.M0 = new jf0(new z7(this.o));
        LinkedHashMap linkedHashMapC2 = defpackage.dk0.c(2);
        cw4 cw4Var3 = this.L0;
        if (cw4Var3 == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC2.put("AdVisibilityChangedEventEmitter", cw4Var3);
        cw4 cw4Var4 = this.M0;
        if (cw4Var4 == null) {
            ki4.q("provider");
            return;
        }
        jf0 jf0Var2 = new jf0(new w7(this.a.t, s82.l(linkedHashMapC2, "AdViewabilityMonitor", cw4Var4, linkedHashMapC2)));
        b80 b80Var5 = this.a;
        this.N0 = new xy(new jf0(new b8(b80Var5.t, jf0Var2, b80Var5.A2, this.b, b80Var5.g, b80Var5.p, this.B)));
        u90 u90Var = this.k;
        b80 b80Var6 = this.a;
        this.O0 = new jf0(new cb3(u90Var, b80Var6.t, b80Var6.p));
        this.P0 = new jf0(new nc3(this.a.t, this.k));
        LinkedHashMap linkedHashMapC3 = defpackage.dk0.c(2);
        cw4 cw4Var5 = this.O0;
        if (cw4Var5 == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC3.put("WebViewPauseResumeListener", cw4Var5);
        cw4 cw4Var6 = this.P0;
        if (cw4Var6 != null) {
            this.Q0 = s82.l(linkedHashMapC3, "WebViewVisibilityChangedAfmaEventListener", cw4Var6, linkedHashMapC3);
        } else {
            ki4.q("provider");
        }
    }

    public final void i() {
        this.R0 = new jf0(new sc3(this.a.t, this.Q0));
        e41 e41Var = we1.b;
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(2);
        cw4 cw4Var = this.R0;
        if (cw4Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("WebViewVisibilityChangedEventEmitter", cw4Var);
        cw4 cw4Var2 = this.l;
        if (cw4Var2 == null) {
            ki4.q("provider");
            return;
        }
        jf0 jf0Var = new jf0(new hc3(this.a.t, s82.l(linkedHashMapC, "MraidViewabilityEventListener", cw4Var2, linkedHashMapC)));
        b80 b80Var = this.a;
        this.S0 = new bz(new jf0(new kc3(b80Var.t, jf0Var, b80Var.A2, this.k, b80Var.g, b80Var.p, this.B)));
        this.T0 = new wy(this.o);
        b80 b80Var2 = this.a;
        this.U0 = new yy(b80Var2.i4);
        this.V0 = new cz(new jf0(new yc3(b80Var2.q0, b80Var2.q, b80Var2.M, b80Var2.p, this.d, b80Var2.D)));
        this.W0 = new az(this.V);
        this.X0 = new zy(this.L);
        this.Y0 = new ij0(this.q);
        bx4 bx4Var = new bx4(9);
        bx4Var.a("GmsgHandlerInstaller", this.I0);
        bx4Var.a("AdViewabilityMonitorInitializer", this.N0);
        bx4Var.a("WebViewViewabilityMonitorInitializer", this.S0);
        bx4Var.a("AdEventEmitter", this.T0);
        bx4Var.a("MraidRequestHandler", this.U0);
        bx4Var.a("WebviewFirebaseAnalyticsEventHandler", this.V0);
        bx4Var.a("WebViewInputEventStore", this.W0);
        bx4Var.a("SafeBrowsingClickListener", this.X0);
        bx4Var.a("RefreshListenerWebViewBinder", this.Y0);
        this.Z0 = new jf0(new ex(new we1(bx4Var.a)));
    }

    public final void a(h1 h1Var, qs qsVar, qd2 qd2Var, e91 e91Var, eg2 eg2Var, o6 o6Var, View view, z15 z15Var, bs0 bs0Var, ss0 ss0Var) {
        this.b = e41.a(view);
        this.c = new jf0(defpackage.cf1.i);
        this.d = e41.a(h1Var);
        this.e = e41.a(qsVar);
        this.f = new u90(e41.a(qd2Var));
        this.g = new u90(e41.a(e91Var));
        this.h = new u90(e41.a(eg2Var));
        this.i = new jf0(new os(this.f, this.g, this.h, new u90(e41.a(o6Var))));
        e41 e41VarA = e41.a(bs0Var);
        this.j = e41VarA;
        u90 u90Var = new u90(e41VarA);
        this.k = u90Var;
        b80 b80Var = this.a;
        this.l = new jf0(new ek1(b80Var.d4, u90Var, b80Var.t));
        e41 e41VarA2 = e41.a(ss0Var);
        this.m = e41VarA2;
        this.n = new u90(e41VarA2);
        ad0 ad0Var = new ad0();
        this.o = ad0Var;
        this.p = new wi1(ad0Var);
        e41 e41VarA3 = e41.a(z15Var);
        this.q = e41VarA3;
        this.r = new jf0(new ij(e41VarA3));
        e41 e41Var = we1.b;
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(2);
        wi1 wi1Var = this.p;
        if (wi1Var != null) {
            linkedHashMapC.put("AdEventListener", wi1Var);
            cw4 cw4Var = this.r;
            if (cw4Var != null) {
                jf0 jf0Var = new jf0(new ji1(this.a.q, s82.l(linkedHashMapC, "BannerMraidEventListener", cw4Var, linkedHashMapC)));
                this.s = jf0Var;
                b80 b80Var2 = this.a;
                this.t = new jf0(new mj1(b80Var2.d4, b80Var2.t, b80Var2.q, this.l, this.n, b80Var2.z, jf0Var));
                return;
            }
            ki4.q("provider");
            return;
        }
        ki4.q("provider");
    }

    @Override // defpackage.cy4
    public final ts4 a() {
        return (a61) this.M.get();
    }

    public final void a(n40 n40Var) {
        b80 b80Var = this.a;
        this.g0 = new oy(new jf0(new ui1(b80Var.e, b80Var.z, b80Var.d4, b80Var.v, b80Var.t, b80Var.H)));
        jf0 jf0Var = new jf0(n52.f);
        this.h0 = jf0Var;
        b80 b80Var2 = this.a;
        this.i0 = new g02(b80Var2.e, b80Var2.t, b80Var2.s, b80Var2.q, b80Var2.p, b80Var2.A, b80Var2.v, this.n, this.B, this.d, b80Var2.z, this.o, this.J, b80Var2.M, jf0Var);
        this.j0 = e41.a(n40Var);
        this.k0 = new u53(this.Q);
        this.l0 = new v53(this.X);
        b80 b80Var3 = this.a;
        this.m0 = new z53(b80Var3.U3);
        this.n0 = new b63(b80Var3.g3);
        ad0 ad0Var = new ad0();
        this.o0 = ad0Var;
        this.p0 = new c63(ad0Var);
        this.q0 = new d63(b80Var3.b0);
        this.r0 = new e63(b80Var3.T3);
        this.s0 = new f63(b80Var3.S3);
        this.t0 = new w53(b80Var3.U0);
        this.u0 = new x53(b80Var3.S0);
        this.v0 = new y53();
        this.w0 = new g63(new jf0(new s0(this.h0)));
        e41 e41Var = we1.b;
        bx4 bx4Var = new bx4(12);
        bx4Var.a("/appEvent", this.k0);
        bx4Var.a("/click", this.l0);
        bx4Var.a("/delayPageLoaded", this.m0);
        bx4Var.a("/httpTrack", this.n0);
        bx4Var.a("/open", this.p0);
        bx4Var.a("/result", this.q0);
        bx4Var.a("/video", this.r0);
        bx4Var.a("/videoMeta", this.s0);
        bx4Var.a("/close", this.t0);
        bx4Var.a("/customClose", this.u0);
        bx4Var.a("/delayPageClosed", this.v0);
        bx4Var.a("/backButton", this.w0);
        this.x0 = new a63(new we1(bx4Var.a));
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(3);
        a63 a63Var = this.x0;
        if (a63Var != null) {
            linkedHashMapC.put("GmsgHandlerInstaller", a63Var);
            linkedHashMapC.put("SetFollowUrls", d55.g);
            linkedHashMapC.put("SetExpanded", vk5.d);
            h63 h63Var = new h63(new we1(linkedHashMapC));
            b80 b80Var4 = this.a;
            e41 e41Var2 = b80Var4.e;
            cw4 cw4Var = b80Var4.t;
            cw4 cw4Var2 = b80Var4.s;
            ad0 ad0Var2 = b80Var4.q;
            cw4 cw4Var3 = b80Var4.p;
            ad0 ad0Var3 = b80Var4.A;
            cw4 cw4Var4 = b80Var4.v;
            e41 e41Var3 = this.B;
            e41 e41Var4 = this.d;
            this.y0 = new i53(e41Var2, cw4Var, cw4Var2, ad0Var2, cw4Var3, ad0Var3, cw4Var4, e41Var3, e41Var4, b80Var4.z, this.o, this.J, b80Var4.M, this.j0, this.i, b80Var4.X, h63Var, this.h0, b80Var4.B);
            this.z0 = new bw1(e41Var4, this.e, b80Var4.q1, b80Var4.v2, cw4Var3);
            return;
        }
        ki4.q("provider");
    }
}
