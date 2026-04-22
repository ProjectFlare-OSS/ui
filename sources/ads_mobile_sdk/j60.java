package ads_mobile_sdk;

import android.view.View;
import defpackage.bq4;
import defpackage.bx4;
import defpackage.cw4;
import defpackage.d55;
import defpackage.gl4;
import defpackage.io4;
import defpackage.jv4;
import defpackage.ki4;
import defpackage.n52;
import defpackage.s82;
import defpackage.ts4;
import defpackage.vk4;
import defpackage.vk5;
import defpackage.xw;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j60 implements bq4 {
    public e41 A;
    public g63 A0;
    public cw4 B;
    public a63 B0;
    public cw4 C;
    public we1 C0;
    public cw4 D;
    public py D0;
    public e41 E;
    public ry E0;
    public cw4 F;
    public ty F0;
    public cw4 G;
    public uy G0;
    public cw4 H;
    public my H0;
    public cw4 I;
    public sy I0;
    public cw4 J;
    public qy J0;
    public cw4 K;
    public rj0 K0;
    public cw4 L;
    public pj0 L0;
    public cw4 M;
    public oj0 M0;
    public cw4 N;
    public qj0 N0;
    public cw4 O;
    public sj0 O0;
    public cw4 P;
    public jy P0;
    public cw4 Q;
    public cw4 Q0;
    public cw4 R;
    public cw4 R0;
    public cw4 S;
    public cw4 S0;
    public cw4 T;
    public cw4 T0;
    public ay U;
    public xy U0;
    public ey V;
    public cw4 V0;
    public dy W;
    public cw4 W0;
    public cy X;
    public cw4 X0;
    public cw4 Y;
    public bz Y0;
    public cw4 Z;
    public wy Z0;
    public final b80 a;
    public cw4 a0;
    public yy a1;
    public cw4 b;
    public fy b0;
    public cz b1;
    public e41 c;
    public iy c0;
    public az c1;
    public e41 d;
    public hy d0;
    public zy d1;
    public u90 e;
    public ky e0;
    public cw4 e1;
    public u90 f;
    public gy f0;
    public u90 g;
    public ly g0;
    public cw4 h;
    public vy h0;
    public e41 i;
    public qj1 i0;
    public u90 j;
    public ny j0;
    public cw4 k;
    public oy k0;
    public e41 l;
    public g02 l0;
    public u90 m;
    public e41 m0;
    public ad0 n;
    public u53 n0;
    public wi1 o;
    public v53 o0;
    public cw4 p;
    public z53 p0;
    public cw4 q;
    public b63 q0;
    public cw4 r;
    public ad0 r0;
    public xi1 s;
    public c63 s0;
    public li2 t;
    public d63 t0;
    public e41 u;
    public e63 u0;
    public u90 v;
    public f63 v0;
    public e41 w;
    public w53 w0;
    public e41 x;
    public x53 x0;
    public cw4 y;
    public y53 y0;
    public e41 z;
    public cw4 z0;

    public j60(b80 b80Var, defpackage.rr rrVar, rh2 rh2Var, Integer num, h1 h1Var, qs qsVar, co2 co2Var, qd2 qd2Var, e91 e91Var, eg2 eg2Var, o6 o6Var, t32 t32Var, bs0 bs0Var, View view, ss0 ss0Var, n40 n40Var) {
        this.a = b80Var;
        a(h1Var, qsVar, qd2Var, e91Var, eg2Var, o6Var, bs0Var, ss0Var);
        a(rrVar, rh2Var, num, co2Var, t32Var, view);
        g();
        a(n40Var);
        h();
        i();
    }

    public final void a(defpackage.rr rrVar, rh2 rh2Var, Integer num, co2 co2Var, t32 t32Var, View view) {
        b80 b80Var = this.a;
        this.t = new li2(this.c, this.d, new mi2(b80Var.p, b80Var.v2, b80Var.g, b80Var.q, b80Var.D, b80Var.I0, b80Var.u0, b80Var.B, b80Var.A));
        e41 e41VarA = e41.a(view);
        this.u = e41VarA;
        this.v = new u90(e41VarA);
        this.w = e41.a(co2Var);
        this.x = e41.a(num);
        this.y = new jf0(n52.e);
        this.z = e41.a(t32Var);
        e41 e41VarA2 = e41.a(rh2Var);
        this.A = e41VarA2;
        this.B = new jf0(new ns(e41VarA2));
        int i = qo2.c;
        List listH = defpackage.dk0.h(1);
        List listH2 = defpackage.dk0.h(0);
        cw4 cw4Var = this.B;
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
        this.C = new jf0(new g43(b80Var2.B, b80Var2.A3, b80Var2.N, this.t, this.v, this.w, this.c, this.h, this.x, b80Var2.g, this.y, b80Var2.e4, this.z, this.n, b80Var2.E2, qo2Var, b80Var2.p));
        b80 b80Var3 = this.a;
        this.D = new jf0(new qd0(b80Var3.q, b80Var3.p, this.h, b80Var3.B));
        e41 e41VarA3 = e41.a(rrVar);
        this.E = e41VarA3;
        this.F = new jf0(new g7(this.a.P2, e41VarA3));
        e41 e41Var = this.c;
        b80 b80Var4 = this.a;
        this.G = new jf0(new z32(e41Var, b80Var4.f4, b80Var4.p));
        b80 b80Var5 = this.a;
        jf0 jf0Var = new jf0(new ry1(b80Var5.I, this.c, b80Var5.p, b80Var5.s));
        this.H = jf0Var;
        b80 b80Var6 = this.a;
        jf0 jf0Var2 = new jf0(new ey1(b80Var6.s, b80Var6.t, this.c, b80Var6.I, this.l, jf0Var, b80Var6.p));
        this.I = jf0Var2;
        this.J = new jf0(new xa3(this.i, jf0Var2));
        b80 b80Var7 = this.a;
        this.K = new jf0(new am2(b80Var7.v, this.c, b80Var7.M, b80Var7.D, this.A, b80Var7.p));
        e41 e41Var2 = we1.b;
        bx4 bx4Var = new bx4(8);
        bx4Var.a("MraidAdEventListener", this.s);
        bx4Var.a("TrackingPingMonitorAsAdEventListener", this.C);
        bx4Var.a("DelegatingAdEventListener", this.D);
        bx4Var.a("AdStatsTrackerListener", this.F);
        bx4Var.a("PlayPrewarmListener", this.G);
        bx4Var.a("WebViewLifecycleMonitor", this.J);
        bx4Var.a("SafeBrowsingLifecycleMonitor", this.K);
        bx4Var.a("OmidMonitorAsAdEventListener", this.I);
        ad0.a(this.n, new jf0(new f2(this.a.q, new we1(bx4Var.a), this.c)));
        e41 e41Var3 = this.c;
        b80 b80Var8 = this.a;
        this.L = new jf0(new l42(e41Var3, b80Var8.g, this.d, b80Var8.q, b80Var8.B));
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(1);
        cw4 cw4Var2 = this.L;
        if (cw4Var2 == null) {
            ki4.q("provider");
        } else {
            this.M = new jf0(new n0(this.a.t, s82.l(linkedHashMapC, "PostClickLifecycleMonitor", cw4Var2, linkedHashMapC)));
        }
    }

    @Override // defpackage.bq4
    public final hc0 b() {
        return (hc0) this.S.get();
    }

    @Override // defpackage.bq4
    public final gl4 c() {
        return (gl4) this.e1.get();
    }

    @Override // defpackage.cy4
    public final qy1 e() {
        return (qy1) this.H.get();
    }

    @Override // defpackage.cy4
    public final io4 f() {
        return (io4) this.R.get();
    }

    public final void g() {
        jf0 jf0Var = new jf0(n52.f);
        this.N = jf0Var;
        b80 b80Var = this.a;
        jf0 jf0Var2 = new jf0(new ak0(b80Var.e, b80Var.t, b80Var.s, b80Var.q, b80Var.p, b80Var.A, b80Var.N, b80Var.v, this.n, this.M, this.l, b80Var.B, this.h, this.A, this.c, this.I, b80Var.M, jf0Var));
        this.O = jf0Var2;
        this.P = new jf0(new w51(this.b, this.c, this.d, this.h, this.j, this.n, this.D, jf0Var2, this.a.t1, this.K, this.z));
        ad0 ad0Var = this.a.q;
        e41 e41Var = we1.b;
        this.Q = new jf0(new kj2(ad0Var, e41Var));
        this.R = new jf0(new b03(this.a.q, this.c, this.n, this.Q, new jf0(new g13(this.a.q, e41Var)), vk4.a));
        b80 b80Var2 = this.a;
        this.S = new jf0(new ic0(b80Var2.e, b80Var2.q, b80Var2.q2, b80Var2.p, this.E, this.c, this.h));
        jf0 jf0Var3 = new jf0(new fe(this.n));
        this.T = jf0Var3;
        this.U = new ay(jf0Var3);
        this.V = new ey();
        b80 b80Var3 = this.a;
        this.W = new dy(b80Var3.X3);
        this.X = new cy(b80Var3.Y2);
        jf0 jf0Var4 = new jf0(defpackage.ll0.d);
        this.Y = jf0Var4;
        li2 li2Var = this.t;
        b80 b80Var4 = this.a;
        jf0 jf0Var5 = new jf0(new ii(li2Var, jf0Var4, b80Var4.g0, b80Var4.r0, b80Var4.p, b80Var4.A));
        this.Z = jf0Var5;
        b80 b80Var5 = this.a;
        jf0 jf0Var6 = new jf0(new zp(b80Var5.N, this.n, jf0Var5, b80Var5.e4, this.c));
        this.a0 = jf0Var6;
        this.b0 = new fy(jf0Var6);
        b80 b80Var6 = this.a;
        this.c0 = new iy(b80Var6.g4);
        this.d0 = new hy(b80Var6.U3);
        this.e0 = new ky(b80Var6.g3);
        this.f0 = new gy(b80Var6.W3);
        this.g0 = new ly(b80Var6.V3);
        this.h0 = new vy(new jf0(new zd1(b80Var6.q0, this.c)));
        b80 b80Var7 = this.a;
        this.i0 = new qj1(b80Var7.d4, b80Var7.t);
    }

    public final void h() {
        h63 h63Var = new h63(this.C0);
        b80 b80Var = this.a;
        e41 e41Var = b80Var.e;
        cw4 cw4Var = b80Var.t;
        cw4 cw4Var2 = b80Var.s;
        ad0 ad0Var = b80Var.q;
        cw4 cw4Var3 = b80Var.p;
        ad0 ad0Var2 = b80Var.A;
        cw4 cw4Var4 = b80Var.v;
        e41 e41Var2 = this.A;
        e41 e41Var3 = this.c;
        cw4 cw4Var5 = b80Var.z;
        ad0 ad0Var3 = this.n;
        cw4 cw4Var6 = this.I;
        cw4 cw4Var7 = b80Var.M;
        ad0.a(this.r0, new jf0(new p02(e41Var, cw4Var3, cw4Var7, b80Var.N, ad0Var3, cw4Var5, this.l0, new i53(e41Var, cw4Var, cw4Var2, ad0Var, cw4Var3, ad0Var2, cw4Var4, e41Var2, e41Var3, cw4Var5, ad0Var3, cw4Var6, cw4Var7, this.m0, this.h, b80Var.X, h63Var, this.N, b80Var.B), this.r, this.Z, e41Var2, b80Var.I1, b80Var.e4, e41Var3, this.K, new bw1(e41Var3, this.d, b80Var.q1, b80Var.v2, cw4Var3), this.L)));
        this.D0 = new py(this.r0);
        b80 b80Var2 = this.a;
        this.E0 = new ry(b80Var2.b0);
        this.F0 = new ty(b80Var2.T3);
        this.G0 = new uy(b80Var2.S3);
        this.H0 = new my(b80Var2.Z);
        this.I0 = new sy(b80Var2.c3);
        this.J0 = new qy(b80Var2.e3);
        this.K0 = new rj0(new jf0(new z91(this.O)));
        b80 b80Var3 = this.a;
        this.L0 = new pj0(b80Var3.S0);
        this.M0 = new oj0(b80Var3.U0);
        this.N0 = new qj0();
        this.O0 = new sj0(this.z0);
        e41 e41Var4 = we1.b;
        bx4 bx4Var = new bx4(25);
        bx4Var.a("/appEvent", this.U);
        bx4Var.a("/canOpenURLs", this.V);
        bx4Var.a("/canOpenIntents", this.W);
        bx4Var.a("/canOpenApp", this.X);
        bx4Var.a("/click", this.b0);
        bx4Var.a("/contentHeight", this.c0);
        bx4Var.a("/delayPageLoaded", this.d0);
        bx4Var.a("/httpTrack", this.e0);
        bx4Var.a("/instrument", this.f0);
        bx4Var.a("/getLocationInfo", this.g0);
        bx4Var.a("/logScionEvent", this.h0);
        bx4Var.a("/mraid", this.j0);
        bx4Var.a("/mraidLoaded", this.k0);
        bx4Var.a("/open", this.D0);
        bx4Var.a("/result", this.E0);
        bx4Var.a("/video", this.F0);
        bx4Var.a("/videoMeta", this.G0);
        bx4Var.a("/log", this.H0);
        bx4Var.a("/setPAIDPersonalizationEnabled", this.I0);
        bx4Var.a("/resetPAID", this.J0);
        bx4Var.a("/setInterstitialProperties", this.K0);
        bx4Var.a("/customClose", this.L0);
        bx4Var.a("/close", this.M0);
        bx4Var.a("/delayPageClosed", this.N0);
        bx4Var.a("/backButton", this.O0);
        this.P0 = new jy(new we1(bx4Var.a));
        e41 e41Var5 = this.E;
        b80 b80Var4 = this.a;
        this.Q0 = new jf0(new li0(e41Var5, b80Var4.q0, this.c, b80Var4.q));
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(1);
        cw4 cw4Var8 = this.Q0;
        if (cw4Var8 == null) {
            ki4.q("provider");
            return;
        }
        this.R0 = new jf0(new g8(this.a.t, s82.l(linkedHashMapC, "FirebaseAnalyticsAdEventListener", cw4Var8, linkedHashMapC)));
        this.S0 = new jf0(new z7(this.n));
        LinkedHashMap linkedHashMapC2 = defpackage.dk0.c(2);
        cw4 cw4Var9 = this.R0;
        if (cw4Var9 == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC2.put("AdVisibilityChangedEventEmitter", cw4Var9);
        cw4 cw4Var10 = this.S0;
        if (cw4Var10 == null) {
            ki4.q("provider");
        } else {
            this.T0 = new jf0(new w7(this.a.t, s82.l(linkedHashMapC2, "AdViewabilityMonitor", cw4Var10, linkedHashMapC2)));
        }
    }

    public final void i() {
        b80 b80Var = this.a;
        this.U0 = new xy(new jf0(new b8(b80Var.t, this.T0, b80Var.A2, this.u, b80Var.g, b80Var.p, this.A)));
        u90 u90Var = this.j;
        b80 b80Var2 = this.a;
        this.V0 = new jf0(new cb3(u90Var, b80Var2.t, b80Var2.p));
        this.W0 = new jf0(new nc3(this.a.t, this.j));
        e41 e41Var = we1.b;
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(2);
        cw4 cw4Var = this.V0;
        if (cw4Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("WebViewPauseResumeListener", cw4Var);
        cw4 cw4Var2 = this.W0;
        if (cw4Var2 == null) {
            ki4.q("provider");
            return;
        }
        this.X0 = new jf0(new sc3(this.a.t, s82.l(linkedHashMapC, "WebViewVisibilityChangedAfmaEventListener", cw4Var2, linkedHashMapC)));
        LinkedHashMap linkedHashMapC2 = defpackage.dk0.c(2);
        cw4 cw4Var3 = this.X0;
        if (cw4Var3 == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC2.put("WebViewVisibilityChangedEventEmitter", cw4Var3);
        cw4 cw4Var4 = this.k;
        if (cw4Var4 == null) {
            ki4.q("provider");
            return;
        }
        jf0 jf0Var = new jf0(new hc3(this.a.t, s82.l(linkedHashMapC2, "MraidViewabilityEventListener", cw4Var4, linkedHashMapC2)));
        b80 b80Var3 = this.a;
        this.Y0 = new bz(new jf0(new kc3(b80Var3.t, jf0Var, b80Var3.A2, this.j, b80Var3.g, b80Var3.p, this.A)));
        this.Z0 = new wy(this.n);
        b80 b80Var4 = this.a;
        this.a1 = new yy(b80Var4.i4);
        this.b1 = new cz(new jf0(new yc3(b80Var4.q0, b80Var4.q, b80Var4.M, b80Var4.p, this.c, b80Var4.D)));
        this.c1 = new az(this.Y);
        this.d1 = new zy(this.K);
        bx4 bx4Var = new bx4(9);
        bx4Var.a("GmsgHandlerInstaller", this.P0);
        bx4Var.a("AdViewabilityMonitorInitializer", this.U0);
        bx4Var.a("WebViewViewabilityMonitorInitializer", this.Y0);
        bx4Var.a("AdEventEmitter", this.Z0);
        bx4Var.a("MraidRequestHandler", this.a1);
        bx4Var.a("WebviewFirebaseAnalyticsEventHandler", this.b1);
        bx4Var.a("WebViewInputEventStore", this.c1);
        bx4Var.a("SafeBrowsingClickListener", this.d1);
        bx4Var.a("SetFollowUrls", defpackage.um1.f);
        this.e1 = new jf0(new ex(new we1(bx4Var.a)));
    }

    @Override // defpackage.cy4
    public final ts4 a() {
        return (jv4) this.P.get();
    }

    public final void a(n40 n40Var) {
        b80 b80Var = this.a;
        cw4 cw4Var = b80Var.H;
        cw4 cw4Var2 = b80Var.d4;
        cw4 cw4Var3 = b80Var.t;
        ad0 ad0Var = b80Var.q;
        cw4 cw4Var4 = b80Var.D;
        cw4 cw4Var5 = b80Var.z;
        this.j0 = new ny(new jf0(new ni1(this.i0, this.r, b80Var.h4, new xj1(cw4Var, cw4Var2, cw4Var3, ad0Var, cw4Var4, cw4Var5, b80Var.B, this.h), new zj1(this.q), cw4Var5, this.K)));
        b80 b80Var2 = this.a;
        this.k0 = new oy(new jf0(new ui1(b80Var2.e, b80Var2.z, b80Var2.d4, b80Var2.v, b80Var2.t, b80Var2.H)));
        b80 b80Var3 = this.a;
        this.l0 = new g02(b80Var3.e, b80Var3.t, b80Var3.s, b80Var3.q, b80Var3.p, b80Var3.A, b80Var3.v, this.m, this.A, this.c, b80Var3.z, this.n, this.I, b80Var3.M, this.N);
        this.m0 = e41.a(n40Var);
        this.n0 = new u53(this.T);
        this.o0 = new v53(this.a0);
        b80 b80Var4 = this.a;
        this.p0 = new z53(b80Var4.U3);
        this.q0 = new b63(b80Var4.g3);
        ad0 ad0Var2 = new ad0();
        this.r0 = ad0Var2;
        this.s0 = new c63(ad0Var2);
        this.t0 = new d63(b80Var4.b0);
        this.u0 = new e63(b80Var4.T3);
        this.v0 = new f63(b80Var4.S3);
        this.w0 = new w53(b80Var4.U0);
        this.x0 = new x53(b80Var4.S0);
        this.y0 = new y53();
        jf0 jf0Var = new jf0(new s0(this.N));
        this.z0 = jf0Var;
        this.A0 = new g63(jf0Var);
        e41 e41Var = we1.b;
        bx4 bx4Var = new bx4(12);
        bx4Var.a("/appEvent", this.n0);
        bx4Var.a("/click", this.o0);
        bx4Var.a("/delayPageLoaded", this.p0);
        bx4Var.a("/httpTrack", this.q0);
        bx4Var.a("/open", this.s0);
        bx4Var.a("/result", this.t0);
        bx4Var.a("/video", this.u0);
        bx4Var.a("/videoMeta", this.v0);
        bx4Var.a("/close", this.w0);
        bx4Var.a("/customClose", this.x0);
        bx4Var.a("/delayPageClosed", this.y0);
        bx4Var.a("/backButton", this.A0);
        this.B0 = new a63(new we1(bx4Var.a));
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(3);
        a63 a63Var = this.B0;
        if (a63Var != null) {
            linkedHashMapC.put("GmsgHandlerInstaller", a63Var);
            linkedHashMapC.put("SetFollowUrls", d55.g);
            linkedHashMapC.put("SetExpanded", vk5.d);
            this.C0 = new we1(linkedHashMapC);
            return;
        }
        ki4.q("provider");
    }

    public final void a(h1 h1Var, qs qsVar, qd2 qd2Var, e91 e91Var, eg2 eg2Var, o6 o6Var, bs0 bs0Var, ss0 ss0Var) {
        this.b = new jf0(defpackage.cf1.i);
        this.c = e41.a(h1Var);
        this.d = e41.a(qsVar);
        this.e = new u90(e41.a(qd2Var));
        this.f = new u90(e41.a(e91Var));
        this.g = new u90(e41.a(eg2Var));
        this.h = new jf0(new os(this.e, this.f, this.g, new u90(e41.a(o6Var))));
        e41 e41VarA = e41.a(bs0Var);
        this.i = e41VarA;
        u90 u90Var = new u90(e41VarA);
        this.j = u90Var;
        b80 b80Var = this.a;
        this.k = new jf0(new ek1(b80Var.d4, u90Var, b80Var.t));
        e41 e41VarA2 = e41.a(ss0Var);
        this.l = e41VarA2;
        this.m = new u90(e41VarA2);
        ad0 ad0Var = new ad0();
        this.n = ad0Var;
        this.o = new wi1(ad0Var);
        this.p = new jf0(new dk0(this.i, this.a.t));
        e41 e41Var = we1.b;
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(2);
        wi1 wi1Var = this.o;
        if (wi1Var != null) {
            linkedHashMapC.put("AdEventListener", wi1Var);
            cw4 cw4Var = this.p;
            if (cw4Var != null) {
                jf0 jf0Var = new jf0(new ji1(this.a.q, s82.l(linkedHashMapC, "FirstPartyFullscreenMraidEventListener", cw4Var, linkedHashMapC)));
                this.q = jf0Var;
                b80 b80Var2 = this.a;
                jf0 jf0Var2 = new jf0(new mj1(b80Var2.d4, b80Var2.t, b80Var2.q, this.k, this.m, b80Var2.z, jf0Var));
                this.r = jf0Var2;
                this.s = new xi1(new jf0(new th1(jf0Var2)));
                return;
            }
            ki4.q("provider");
            return;
        }
        ki4.q("provider");
    }
}
