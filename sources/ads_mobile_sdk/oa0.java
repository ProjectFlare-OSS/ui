package ads_mobile_sdk;

import android.view.View;
import defpackage.bq4;
import defpackage.bx4;
import defpackage.cw4;
import defpackage.d55;
import defpackage.gl4;
import defpackage.io4;
import defpackage.ki4;
import defpackage.n52;
import defpackage.n95;
import defpackage.s82;
import defpackage.ts4;
import defpackage.vk4;
import defpackage.vk5;
import defpackage.xw;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oa0 implements bq4 {
    public e41 A;
    public y53 A0;
    public cw4 B;
    public cw4 B0;
    public cw4 C;
    public g63 C0;
    public cw4 D;
    public a63 D0;
    public e41 E;
    public py E0;
    public cw4 F;
    public ry F0;
    public cw4 G;
    public ty G0;
    public cw4 H;
    public uy H0;
    public cw4 I;
    public my I0;
    public cw4 J;
    public sy J0;
    public cw4 K;
    public qy K0;
    public cw4 L;
    public rj0 L0;
    public cw4 M;
    public pj0 M0;
    public cw4 N;
    public oj0 N0;
    public cw4 O;
    public qj0 O0;
    public cw4 P;
    public sj0 P0;
    public cw4 Q;
    public vk0 Q0;
    public vs R;
    public wk0 R0;
    public us S;
    public we1 S0;
    public cw4 T;
    public uk0 T0;
    public cw4 U;
    public jy U0;
    public cw4 V;
    public cw4 V0;
    public cw4 W;
    public cw4 W0;
    public ay X;
    public cw4 X0;
    public ey Y;
    public xy Y0;
    public dy Z;
    public cw4 Z0;
    public final b80 a;
    public cy a0;
    public cw4 a1;
    public cw4 b;
    public cw4 b0;
    public cw4 b1;
    public e41 c;
    public cw4 c0;
    public bz c1;
    public e41 d;
    public cw4 d0;
    public wy d1;
    public u90 e;
    public fy e0;
    public yy e1;
    public u90 f;
    public iy f0;
    public cz f1;
    public u90 g;
    public hy g0;
    public az g1;
    public cw4 h;
    public ky h0;
    public zy h1;
    public e41 i;
    public gy i0;
    public cw4 i1;
    public u90 j;
    public ly j0;
    public cw4 k;
    public vy k0;
    public e41 l;
    public ny l0;
    public u90 m;
    public oy m0;
    public ad0 n;
    public g02 n0;
    public wi1 o;
    public e41 o0;
    public cw4 p;
    public u53 p0;
    public cw4 q;
    public v53 q0;
    public cw4 r;
    public z53 r0;
    public xi1 s;
    public b63 s0;
    public li2 t;
    public ad0 t0;
    public e41 u;
    public c63 u0;
    public u90 v;
    public d63 v0;
    public e41 w;
    public e63 w0;
    public e41 x;
    public f63 x0;
    public cw4 y;
    public w53 y0;
    public e41 z;
    public x53 z0;

    public oa0(b80 b80Var, defpackage.rr rrVar, rh2 rh2Var, Integer num, h1 h1Var, qs qsVar, co2 co2Var, qd2 qd2Var, e91 e91Var, eg2 eg2Var, o6 o6Var, t32 t32Var, bs0 bs0Var, View view, ss0 ss0Var, n40 n40Var) {
        this.a = b80Var;
        a(h1Var, qsVar, qd2Var, e91Var, eg2Var, o6Var, bs0Var, ss0Var);
        a(rrVar, rh2Var, num, co2Var, t32Var, view);
        g();
        a(n40Var);
        h();
        i();
        j();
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
        return (hc0) this.V.get();
    }

    @Override // defpackage.bq4
    public final gl4 c() {
        return (gl4) this.i1.get();
    }

    @Override // defpackage.cy4
    public final qy1 e() {
        return (qy1) this.H.get();
    }

    @Override // defpackage.cy4
    public final io4 f() {
        return (io4) this.U.get();
    }

    public final void g() {
        jf0 jf0Var = new jf0(n52.f);
        this.N = jf0Var;
        b80 b80Var = this.a;
        this.O = new jf0(new ak0(b80Var.e, b80Var.t, b80Var.s, b80Var.q, b80Var.p, b80Var.A, b80Var.N, b80Var.v, this.n, this.M, this.l, b80Var.B, this.h, this.A, this.c, this.I, b80Var.M, jf0Var));
        jf0 jf0Var2 = new jf0(n95.i);
        this.P = jf0Var2;
        this.Q = new jf0(new i91(this.b, this.c, this.d, this.h, this.j, this.n, this.D, this.O, this.y, jf0Var2, this.a.t1, this.K, this.z));
        this.R = new vs(this.C);
        this.S = new us(this.D);
        e41 e41Var = we1.b;
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(2);
        vs vsVar = this.R;
        if (vsVar == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("trackingPingMonitorAsRewardedEventListener", vsVar);
        us usVar = this.S;
        if (usVar == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("provideDelegatingAdEventListenerAsRewardedEventListener", usVar);
        this.T = new jf0(new kj2(this.a.q, new we1(linkedHashMapC)));
        this.U = new jf0(new b03(this.a.q, this.c, this.n, this.T, new jf0(new g13(this.a.q, we1.b)), vk4.a));
        b80 b80Var2 = this.a;
        this.V = new jf0(new ic0(b80Var2.e, b80Var2.q, b80Var2.q2, b80Var2.p, this.E, this.c, this.h));
        jf0 jf0Var3 = new jf0(new fe(this.n));
        this.W = jf0Var3;
        this.X = new ay(jf0Var3);
        this.Y = new ey();
        b80 b80Var3 = this.a;
        this.Z = new dy(b80Var3.X3);
        this.a0 = new cy(b80Var3.Y2);
        jf0 jf0Var4 = new jf0(defpackage.ll0.d);
        this.b0 = jf0Var4;
        li2 li2Var = this.t;
        b80 b80Var4 = this.a;
        jf0 jf0Var5 = new jf0(new ii(li2Var, jf0Var4, b80Var4.g0, b80Var4.r0, b80Var4.p, b80Var4.A));
        this.c0 = jf0Var5;
        b80 b80Var5 = this.a;
        jf0 jf0Var6 = new jf0(new zp(b80Var5.N, this.n, jf0Var5, b80Var5.e4, this.c));
        this.d0 = jf0Var6;
        this.e0 = new fy(jf0Var6);
        b80 b80Var6 = this.a;
        this.f0 = new iy(b80Var6.g4);
        this.g0 = new hy(b80Var6.U3);
        this.h0 = new ky(b80Var6.g3);
        this.i0 = new gy(b80Var6.W3);
    }

    public final void h() {
        this.C0 = new g63(this.B0);
        e41 e41Var = we1.b;
        bx4 bx4Var = new bx4(12);
        bx4Var.a("/appEvent", this.p0);
        bx4Var.a("/click", this.q0);
        bx4Var.a("/delayPageLoaded", this.r0);
        bx4Var.a("/httpTrack", this.s0);
        bx4Var.a("/open", this.u0);
        bx4Var.a("/result", this.v0);
        bx4Var.a("/video", this.w0);
        bx4Var.a("/videoMeta", this.x0);
        bx4Var.a("/close", this.y0);
        bx4Var.a("/customClose", this.z0);
        bx4Var.a("/delayPageClosed", this.A0);
        bx4Var.a("/backButton", this.C0);
        this.D0 = new a63(new we1(bx4Var.a));
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(3);
        a63 a63Var = this.D0;
        if (a63Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("GmsgHandlerInstaller", a63Var);
        linkedHashMapC.put("SetFollowUrls", d55.g);
        linkedHashMapC.put("SetExpanded", vk5.d);
        h63 h63Var = new h63(new we1(linkedHashMapC));
        b80 b80Var = this.a;
        e41 e41Var2 = b80Var.e;
        cw4 cw4Var = b80Var.t;
        cw4 cw4Var2 = b80Var.s;
        ad0 ad0Var = b80Var.q;
        cw4 cw4Var3 = b80Var.p;
        ad0 ad0Var2 = b80Var.A;
        cw4 cw4Var4 = b80Var.v;
        e41 e41Var3 = this.A;
        e41 e41Var4 = this.c;
        cw4 cw4Var5 = b80Var.z;
        ad0 ad0Var3 = this.n;
        cw4 cw4Var6 = this.I;
        cw4 cw4Var7 = b80Var.M;
        ad0.a(this.t0, new jf0(new p02(e41Var2, cw4Var3, cw4Var7, b80Var.N, ad0Var3, cw4Var5, this.n0, new i53(e41Var2, cw4Var, cw4Var2, ad0Var, cw4Var3, ad0Var2, cw4Var4, e41Var3, e41Var4, cw4Var5, ad0Var3, cw4Var6, cw4Var7, this.o0, this.h, b80Var.X, h63Var, this.N, b80Var.B), this.r, this.c0, e41Var3, b80Var.I1, b80Var.e4, e41Var4, this.K, new bw1(e41Var4, this.d, b80Var.q1, b80Var.v2, cw4Var3), this.L)));
        this.E0 = new py(this.t0);
        b80 b80Var2 = this.a;
        this.F0 = new ry(b80Var2.b0);
        this.G0 = new ty(b80Var2.T3);
        this.H0 = new uy(b80Var2.S3);
        this.I0 = new my(b80Var2.Z);
        this.J0 = new sy(b80Var2.c3);
        this.K0 = new qy(b80Var2.e3);
        this.L0 = new rj0(new jf0(new z91(this.O)));
        b80 b80Var3 = this.a;
        this.M0 = new pj0(b80Var3.S0);
        this.N0 = new oj0(b80Var3.U0);
        this.O0 = new qj0();
        this.P0 = new sj0(this.B0);
        this.Q0 = new vk0(new jf0(new pi2(this.T, this.c)));
        this.R0 = new wk0(this.D);
        LinkedHashMap linkedHashMapC2 = defpackage.dk0.c(1);
        wk0 wk0Var = this.R0;
        if (wk0Var == null) {
            ki4.q("provider");
        } else {
            linkedHashMapC2.put("provideDelegatingAdEventListenerAsAdMetadataChangedListener", wk0Var);
            this.S0 = new we1(linkedHashMapC2);
        }
    }

    public final void i() {
        this.T0 = new uk0(new jf0(new x2(this.P, new jf0(new u2(this.a.q, this.S0)))));
        e41 e41Var = we1.b;
        bx4 bx4Var = new bx4(27);
        bx4Var.a("/appEvent", this.X);
        bx4Var.a("/canOpenURLs", this.Y);
        bx4Var.a("/canOpenIntents", this.Z);
        bx4Var.a("/canOpenApp", this.a0);
        bx4Var.a("/click", this.e0);
        bx4Var.a("/contentHeight", this.f0);
        bx4Var.a("/delayPageLoaded", this.g0);
        bx4Var.a("/httpTrack", this.h0);
        bx4Var.a("/instrument", this.i0);
        bx4Var.a("/getLocationInfo", this.j0);
        bx4Var.a("/logScionEvent", this.k0);
        bx4Var.a("/mraid", this.l0);
        bx4Var.a("/mraidLoaded", this.m0);
        bx4Var.a("/open", this.E0);
        bx4Var.a("/result", this.F0);
        bx4Var.a("/video", this.G0);
        bx4Var.a("/videoMeta", this.H0);
        bx4Var.a("/log", this.I0);
        bx4Var.a("/setPAIDPersonalizationEnabled", this.J0);
        bx4Var.a("/resetPAID", this.K0);
        bx4Var.a("/setInterstitialProperties", this.L0);
        bx4Var.a("/customClose", this.M0);
        bx4Var.a("/close", this.N0);
        bx4Var.a("/delayPageClosed", this.O0);
        bx4Var.a("/backButton", this.P0);
        bx4Var.a("/reward", this.Q0);
        bx4Var.a("/adMetadata", this.T0);
        this.U0 = new jy(new we1(bx4Var.a));
        e41 e41Var2 = this.E;
        b80 b80Var = this.a;
        this.V0 = new jf0(new li0(e41Var2, b80Var.q0, this.c, b80Var.q));
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(1);
        cw4 cw4Var = this.V0;
        if (cw4Var == null) {
            ki4.q("provider");
            return;
        }
        this.W0 = new jf0(new g8(this.a.t, s82.l(linkedHashMapC, "FirebaseAnalyticsAdEventListener", cw4Var, linkedHashMapC)));
        this.X0 = new jf0(new z7(this.n));
        LinkedHashMap linkedHashMapC2 = defpackage.dk0.c(2);
        cw4 cw4Var2 = this.W0;
        if (cw4Var2 == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC2.put("AdVisibilityChangedEventEmitter", cw4Var2);
        cw4 cw4Var3 = this.X0;
        if (cw4Var3 == null) {
            ki4.q("provider");
            return;
        }
        jf0 jf0Var = new jf0(new w7(this.a.t, s82.l(linkedHashMapC2, "AdViewabilityMonitor", cw4Var3, linkedHashMapC2)));
        b80 b80Var2 = this.a;
        this.Y0 = new xy(new jf0(new b8(b80Var2.t, jf0Var, b80Var2.A2, this.u, b80Var2.g, b80Var2.p, this.A)));
        u90 u90Var = this.j;
        b80 b80Var3 = this.a;
        this.Z0 = new jf0(new cb3(u90Var, b80Var3.t, b80Var3.p));
        this.a1 = new jf0(new nc3(this.a.t, this.j));
        LinkedHashMap linkedHashMapC3 = defpackage.dk0.c(2);
        cw4 cw4Var4 = this.Z0;
        if (cw4Var4 == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC3.put("WebViewPauseResumeListener", cw4Var4);
        cw4 cw4Var5 = this.a1;
        if (cw4Var5 == null) {
            ki4.q("provider");
            return;
        }
        this.b1 = new jf0(new sc3(this.a.t, s82.l(linkedHashMapC3, "WebViewVisibilityChangedAfmaEventListener", cw4Var5, linkedHashMapC3)));
        LinkedHashMap linkedHashMapC4 = defpackage.dk0.c(2);
        cw4 cw4Var6 = this.b1;
        if (cw4Var6 == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC4.put("WebViewVisibilityChangedEventEmitter", cw4Var6);
        cw4 cw4Var7 = this.k;
        if (cw4Var7 == null) {
            ki4.q("provider");
            return;
        }
        jf0 jf0Var2 = new jf0(new hc3(this.a.t, s82.l(linkedHashMapC4, "MraidViewabilityEventListener", cw4Var7, linkedHashMapC4)));
        b80 b80Var4 = this.a;
        this.c1 = new bz(new jf0(new kc3(b80Var4.t, jf0Var2, b80Var4.A2, this.j, b80Var4.g, b80Var4.p, this.A)));
        this.d1 = new wy(this.n);
        b80 b80Var5 = this.a;
        this.e1 = new yy(b80Var5.i4);
        this.f1 = new cz(new jf0(new yc3(b80Var5.q0, b80Var5.q, b80Var5.M, b80Var5.p, this.c, b80Var5.D)));
    }

    public final void j() {
        this.g1 = new az(this.b0);
        this.h1 = new zy(this.K);
        e41 e41Var = we1.b;
        bx4 bx4Var = new bx4(9);
        bx4Var.a("GmsgHandlerInstaller", this.U0);
        bx4Var.a("AdViewabilityMonitorInitializer", this.Y0);
        bx4Var.a("WebViewViewabilityMonitorInitializer", this.c1);
        bx4Var.a("AdEventEmitter", this.d1);
        bx4Var.a("MraidRequestHandler", this.e1);
        bx4Var.a("WebviewFirebaseAnalyticsEventHandler", this.f1);
        bx4Var.a("WebViewInputEventStore", this.g1);
        bx4Var.a("SafeBrowsingClickListener", this.h1);
        bx4Var.a("SetFollowUrls", defpackage.um1.f);
        this.i1 = new jf0(new ex(new we1(bx4Var.a)));
    }

    @Override // defpackage.cy4
    public final ts4 a() {
        return (f91) this.Q.get();
    }

    public final void a(n40 n40Var) {
        b80 b80Var = this.a;
        this.j0 = new ly(b80Var.V3);
        this.k0 = new vy(new jf0(new zd1(b80Var.q0, this.c)));
        b80 b80Var2 = this.a;
        cw4 cw4Var = b80Var2.d4;
        cw4 cw4Var2 = b80Var2.t;
        qj1 qj1Var = new qj1(cw4Var, cw4Var2);
        cw4 cw4Var3 = b80Var2.H;
        ad0 ad0Var = b80Var2.q;
        cw4 cw4Var4 = b80Var2.D;
        cw4 cw4Var5 = b80Var2.z;
        this.l0 = new ny(new jf0(new ni1(qj1Var, this.r, b80Var2.h4, new xj1(cw4Var3, cw4Var, cw4Var2, ad0Var, cw4Var4, cw4Var5, b80Var2.B, this.h), new zj1(this.q), cw4Var5, this.K)));
        b80 b80Var3 = this.a;
        this.m0 = new oy(new jf0(new ui1(b80Var3.e, b80Var3.z, b80Var3.d4, b80Var3.v, b80Var3.t, b80Var3.H)));
        b80 b80Var4 = this.a;
        this.n0 = new g02(b80Var4.e, b80Var4.t, b80Var4.s, b80Var4.q, b80Var4.p, b80Var4.A, b80Var4.v, this.m, this.A, this.c, b80Var4.z, this.n, this.I, b80Var4.M, this.N);
        this.o0 = e41.a(n40Var);
        this.p0 = new u53(this.W);
        this.q0 = new v53(this.d0);
        b80 b80Var5 = this.a;
        this.r0 = new z53(b80Var5.U3);
        this.s0 = new b63(b80Var5.g3);
        ad0 ad0Var2 = new ad0();
        this.t0 = ad0Var2;
        this.u0 = new c63(ad0Var2);
        this.v0 = new d63(b80Var5.b0);
        this.w0 = new e63(b80Var5.T3);
        this.x0 = new f63(b80Var5.S3);
        this.y0 = new w53(b80Var5.U0);
        this.z0 = new x53(b80Var5.S0);
        this.A0 = new y53();
        this.B0 = new jf0(new s0(this.N));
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
