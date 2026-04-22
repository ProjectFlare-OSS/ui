package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;
import com.google.android.libraries.ads.mobile.sdk.internal.webview.PerAdNativeJavscriptEngineJsContext;
import defpackage.bx4;
import defpackage.bz4;
import defpackage.cw4;
import defpackage.d55;
import defpackage.io4;
import defpackage.ki4;
import defpackage.lw4;
import defpackage.mt4;
import defpackage.n52;
import defpackage.s82;
import defpackage.ts4;
import defpackage.vk4;
import defpackage.vk5;
import defpackage.vl5;
import defpackage.xw;
import defpackage.z34;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n90 implements bz4 {
    public li2 A;
    public cw4 A0;
    public cw4 B;
    public cw4 B0;
    public nr1 C;
    public cw4 C0;
    public mr1 D;
    public cw4 D0;
    public cw4 E;
    public cw4 E0;
    public hs1 F;
    public cw4 F0;
    public ad0 G;
    public cw4 G0;
    public fs1 H;
    public cw4 H0;
    public cw4 I;
    public cw4 I0;
    public g02 J;
    public cw4 J0;
    public e41 K;
    public cw4 K0;
    public u53 L;
    public cw4 L0;
    public cw4 M;
    public cw4 M0;
    public cw4 N;
    public cw4 N0;
    public v53 O;
    public cw4 O0;
    public z53 P;
    public cw4 P0;
    public b63 Q;
    public cw4 Q0;
    public ad0 R;
    public c63 S;
    public d63 T;
    public e63 U;
    public f63 V;
    public w53 W;
    public x53 X;
    public y53 Y;
    public g63 Z;
    public final h1 a;
    public a63 a0;
    public final b80 b;
    public i53 b0;
    public cw4 c;
    public bw1 c0;
    public e41 d;
    public gs1 d0;
    public e41 e;
    public ds1 e0;
    public u90 f;
    public cw4 f0;
    public u90 g;
    public e41 g0;
    public u90 h;
    public cw4 h0;
    public cw4 i;
    public es1 i0;
    public e41 j;
    public e41 j0;
    public cw4 k;
    public e41 k0;
    public e41 l;
    public e41 l0;
    public ad0 m;
    public cw4 m0;
    public wi1 n;
    public cw4 n0;
    public cw4 o;
    public fm1 o0;
    public xi1 p;
    public cw4 p0;
    public cw4 q;
    public e41 q0;
    public e41 r;
    public cw4 r0;
    public e41 s;
    public cw4 s0;
    public e41 t;
    public cw4 t0;
    public e41 u;
    public cw4 u0;
    public cw4 v;
    public cw4 v0;
    public e41 w;
    public cw4 w0;
    public cw4 x;
    public cw4 x0;
    public cw4 y;
    public cw4 y0;
    public cw4 z;
    public cw4 z0;

    public n90(b80 b80Var, defpackage.rr rrVar, rh2 rh2Var, Integer num, h1 h1Var, qs qsVar, co2 co2Var, qd2 qd2Var, e91 e91Var, eg2 eg2Var, o6 o6Var, t32 t32Var, lw4 lw4Var, cl1 cl1Var, PerAdNativeJavscriptEngineJsContext perAdNativeJavscriptEngineJsContext, n40 n40Var, defpackage.fq1 fq1Var, defpackage.xd2 xd2Var) {
        this.b = b80Var;
        this.a = h1Var;
        a(h1Var, qsVar, qd2Var, e91Var, eg2Var, o6Var, cl1Var, fq1Var);
        a(rh2Var, lw4Var, n40Var, xd2Var);
        g();
        a(rrVar, num, co2Var, t32Var);
        a(perAdNativeJavscriptEngineJsContext);
        h();
    }

    public final void a(defpackage.rr rrVar, Integer num, co2 co2Var, t32 t32Var) {
        e41 e41Var = we1.b;
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(1);
        ds1 ds1Var = this.e0;
        if (ds1Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("GmsgHandlerInstaller", ds1Var);
        is1 is1Var = new is1(new we1(linkedHashMapC));
        b80 b80Var = this.b;
        this.f0 = new jf0(new yr1(b80Var.B, b80Var.X, is1Var));
        e41 e41VarA = e41.a(t32Var);
        this.g0 = e41VarA;
        e41 e41Var2 = this.r;
        b80 b80Var2 = this.b;
        jf0 jf0Var = new jf0(new sk0(e41Var2, b80Var2.t, b80Var2.q, b80Var2.N, this.s, b80Var2.c1, this.t, b80Var2.B, this.i, b80Var2.g, this.u, this.v, this.y, this.z, this.A, this.m, this.E, this.f0, this.w, this.d, b80Var2.j4, b80Var2.p, this.x, b80Var2.A, e41VarA));
        this.h0 = jf0Var;
        ad0.a(this.G, new jf0(new ju0(this.b.t, this.q, jf0Var)));
        this.i0 = new es1(this.G);
        this.j0 = vk4.a;
        this.k0 = e41.a(co2Var);
        this.l0 = e41.a(num);
        this.m0 = new jf0(n52.e);
        this.n0 = new jf0(new ns(this.w));
        this.o0 = new fm1(new u90(this.t));
        int i = qo2.c;
        List listH = defpackage.dk0.h(1);
        List listH2 = defpackage.dk0.h(1);
        cw4 cw4Var = this.n0;
        boolean z = po2.c;
        if (!z && cw4Var == null) {
            xw.i("Codegen error? Null provider");
            return;
        }
        listH.add(cw4Var);
        fm1 fm1Var = this.o0;
        if (!z && fm1Var == null) {
            xw.i("Codegen error? Null provider");
            return;
        }
        listH2.add(fm1Var);
        if (!z && defpackage.dk0.d(listH)) {
            xw.i("Codegen error?  Duplicates in the provider list");
            return;
        }
        if (!z && defpackage.dk0.d(listH2)) {
            xw.i("Codegen error?  Duplicates in the provider list");
            return;
        }
        qo2 qo2Var = new qo2(listH, listH2);
        b80 b80Var3 = this.b;
        this.p0 = new jf0(new g43(b80Var3.B, b80Var3.A3, b80Var3.N, this.A, this.j0, this.k0, this.d, this.i, this.l0, b80Var3.g, this.m0, b80Var3.e4, this.g0, this.m, b80Var3.E2, qo2Var, b80Var3.p));
        e41 e41VarA2 = e41.a(rrVar);
        this.q0 = e41VarA2;
        this.r0 = new jf0(new g7(this.b.P2, e41VarA2));
        e41 e41Var3 = this.d;
        b80 b80Var4 = this.b;
        this.s0 = new jf0(new z32(e41Var3, b80Var4.f4, b80Var4.p));
        this.t0 = new jf0(new cq1(this.u));
        this.u0 = new jf0(new ur1(this.E));
        bx4 bx4Var = new bx4(10);
        bx4Var.a("MraidAdEventListener", this.p);
        bx4Var.a("hideValidatorOverlayGmsgHandlerAsAdEventListener", this.i0);
        bx4Var.a("TrackingPingMonitorAsAdEventListener", this.p0);
        bx4Var.a("DelegatingAdEventListener", this.z);
        bx4Var.a("AdStatsTrackerListener", this.r0);
        bx4Var.a("PlayPrewarmListener", this.s0);
        bx4Var.a("NativeJavascriptEngineLifeCycleMonitor", this.t0);
        bx4Var.a("NativeOnePointFiveOverlayMonitor", this.u0);
        bx4Var.a("SafeBrowsingLifecycleMonitor", this.x);
        bx4Var.a("OmidMonitorAsAdEventListener", this.y);
        ad0.a(this.m, new jf0(new f2(this.b.q, new we1(bx4Var.a), this.d)));
        jf0 jf0Var2 = new jf0(new d71(this.s));
        this.v0 = jf0Var2;
        b80 b80Var5 = this.b;
        this.w0 = new jf0(new co1(b80Var5.t, b80Var5.q, this.s, b80Var5.p, jf0Var2, b80Var5.o1, this.q0, this.r));
    }

    @Override // defpackage.bz4
    public final mt4 d() {
        z34.i(12, "expectedSize");
        defpackage.ve veVar = new defpackage.ve(12);
        h1 h1Var = this.a;
        o02 o02Var = (o02) this.R.get();
        h1Var.getClass();
        o02Var.getClass();
        veVar.m("/open", new t42(h1Var, o02Var));
        h1 h1Var2 = this.a;
        yp ypVar = (yp) this.N.get();
        h1Var2.getClass();
        ypVar.getClass();
        veVar.m("/click", new t42(h1Var2, ypVar));
        h1 h1Var3 = this.a;
        w40 w40Var = (w40) this.G0.get();
        h1Var3.getClass();
        w40Var.getClass();
        veVar.m("/nativeAdCustomClick", new t42(h1Var3, w40Var));
        h1 h1Var4 = this.a;
        hp1 hp1Var = (hp1) this.H0.get();
        h1Var4.getClass();
        hp1Var.getClass();
        veVar.m("/clickRecorded", new t42(h1Var4, hp1Var));
        h1 h1Var5 = this.a;
        qp1 qp1Var = (qp1) this.I0.get();
        h1Var5.getClass();
        qp1Var.getClass();
        veVar.m("/nativeImpression", new t42(h1Var5, qp1Var));
        h1 h1Var6 = this.a;
        sp1 sp1Var = (sp1) this.J0.get();
        h1Var6.getClass();
        sp1Var.getClass();
        veVar.m("/nativeImpressionFlowControl", new t42(h1Var6, sp1Var));
        h1 h1Var7 = this.a;
        kd1 kd1Var = (kd1) this.K0.get();
        h1Var7.getClass();
        kd1Var.getClass();
        veVar.m("/loadHtml", new t42(h1Var7, kd1Var));
        h1 h1Var8 = this.a;
        sp2 sp2Var = (sp2) this.M0.get();
        h1Var8.getClass();
        sp2Var.getClass();
        veVar.m("/showOverlay", new t42(h1Var8, sp2Var));
        h1 h1Var9 = this.a;
        fu0 fu0Var = (fu0) this.N0.get();
        h1Var9.getClass();
        fu0Var.getClass();
        veVar.m("/hideOverlay", new t42(h1Var9, fu0Var));
        h1 h1Var10 = this.a;
        yd1 yd1Var = (yd1) this.O0.get();
        h1Var10.getClass();
        yd1Var.getClass();
        veVar.m("/logScionEvent", new t42(h1Var10, yd1Var));
        h1 h1Var11 = this.a;
        qd1 qd1Var = (qd1) this.P0.get();
        h1Var11.getClass();
        qd1Var.getClass();
        veVar.m("/loadNativeAdPolicyViolations", new t42(h1Var11, qd1Var));
        h1 h1Var12 = this.a;
        vp2 vp2Var = (vp2) this.Q0.get();
        h1Var12.getClass();
        vp2Var.getClass();
        veVar.m("/showValidatorOverlay", new t42(h1Var12, vp2Var));
        return new mt4(defpackage.t43.b(1, new Object[]{"GmsgHandlerInstaller", new s42(veVar.b())}, null));
    }

    @Override // defpackage.cy4
    public final io4 f() {
        return (io4) this.F0.get();
    }

    public final void g() {
        b80 b80Var = this.b;
        jf0 jf0Var = new jf0(new zp(b80Var.N, this.m, this.M, b80Var.e4, this.d));
        this.N = jf0Var;
        this.O = new v53(jf0Var);
        b80 b80Var2 = this.b;
        this.P = new z53(b80Var2.U3);
        this.Q = new b63(b80Var2.g3);
        ad0 ad0Var = new ad0();
        this.R = ad0Var;
        this.S = new c63(ad0Var);
        this.T = new d63(b80Var2.b0);
        this.U = new e63(b80Var2.T3);
        this.V = new f63(b80Var2.S3);
        this.W = new w53(b80Var2.U0);
        this.X = new x53(b80Var2.S0);
        this.Y = new y53();
        this.Z = new g63(new jf0(new s0(this.I)));
        e41 e41Var = we1.b;
        bx4 bx4Var = new bx4(12);
        bx4Var.a("/appEvent", this.L);
        bx4Var.a("/click", this.O);
        bx4Var.a("/delayPageLoaded", this.P);
        bx4Var.a("/httpTrack", this.Q);
        bx4Var.a("/open", this.S);
        bx4Var.a("/result", this.T);
        bx4Var.a("/video", this.U);
        bx4Var.a("/videoMeta", this.V);
        bx4Var.a("/close", this.W);
        bx4Var.a("/customClose", this.X);
        bx4Var.a("/delayPageClosed", this.Y);
        bx4Var.a("/backButton", this.Z);
        this.a0 = new a63(new we1(bx4Var.a));
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(3);
        a63 a63Var = this.a0;
        if (a63Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("GmsgHandlerInstaller", a63Var);
        linkedHashMapC.put("SetFollowUrls", d55.g);
        linkedHashMapC.put("SetExpanded", vk5.d);
        h63 h63Var = new h63(new we1(linkedHashMapC));
        b80 b80Var3 = this.b;
        e41 e41Var2 = b80Var3.e;
        cw4 cw4Var = b80Var3.t;
        cw4 cw4Var2 = b80Var3.s;
        ad0 ad0Var2 = b80Var3.q;
        cw4 cw4Var3 = b80Var3.p;
        ad0 ad0Var3 = b80Var3.A;
        cw4 cw4Var4 = b80Var3.v;
        e41 e41Var3 = this.w;
        e41 e41Var4 = this.d;
        cw4 cw4Var5 = b80Var3.z;
        ad0 ad0Var4 = this.m;
        cw4 cw4Var6 = this.y;
        cw4 cw4Var7 = b80Var3.M;
        e41 e41Var5 = this.K;
        cw4 cw4Var8 = this.i;
        cw4 cw4Var9 = b80Var3.X;
        cw4 cw4Var10 = this.I;
        cw4 cw4Var11 = b80Var3.B;
        this.b0 = new i53(e41Var2, cw4Var, cw4Var2, ad0Var2, cw4Var3, ad0Var3, cw4Var4, e41Var3, e41Var4, cw4Var5, ad0Var4, cw4Var6, cw4Var7, e41Var5, cw4Var8, cw4Var9, h63Var, cw4Var10, cw4Var11);
        e41 e41Var6 = this.e;
        this.c0 = new bw1(e41Var4, e41Var6, b80Var3.q1, b80Var3.v2, cw4Var3);
        jf0 jf0Var2 = new jf0(new l42(e41Var4, b80Var3.g, e41Var6, ad0Var2, cw4Var11));
        ad0 ad0Var5 = this.R;
        b80 b80Var4 = this.b;
        ad0.a(ad0Var5, new jf0(new p02(b80Var4.e, b80Var4.p, b80Var4.M, b80Var4.N, this.m, b80Var4.z, this.J, this.b0, this.o, this.M, this.w, b80Var4.I1, b80Var4.e4, this.d, this.x, this.c0, jf0Var2)));
        this.d0 = new gs1(this.R);
        LinkedHashMap linkedHashMapC2 = defpackage.dk0.c(3);
        hs1 hs1Var = this.F;
        if (hs1Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC2.put("/sendMessageToSdk", hs1Var);
        fs1 fs1Var = this.H;
        if (fs1Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC2.put("/hideValidatorOverlay", fs1Var);
        gs1 gs1Var = this.d0;
        if (gs1Var == null) {
            ki4.q("provider");
        } else {
            linkedHashMapC2.put("/open", gs1Var);
            this.e0 = new ds1(new we1(linkedHashMapC2));
        }
    }

    public final void h() {
        this.M0 = new jf0(new tp2(this.b.s, this.h0, this.L0));
        this.N0 = new jf0(new gu0(this.b.t, this.h0, this.L0));
        this.O0 = new jf0(new zd1(this.b.q0, this.d));
        b80 b80Var = this.b;
        this.P0 = new jf0(new rd1(b80Var.p, this.h0, this.u, b80Var.c1, b80Var.t, this.q));
        this.Q0 = new jf0(new wp2(this.b.s, this.h0));
    }

    public final void a(rh2 rh2Var, lw4 lw4Var, n40 n40Var, defpackage.xd2 xd2Var) {
        this.t = e41.a(xd2Var);
        this.u = e41.a(lw4Var);
        this.v = new jf0(defpackage.ll0.d);
        e41 e41VarA = e41.a(rh2Var);
        this.w = e41VarA;
        b80 b80Var = this.b;
        jf0 jf0Var = new jf0(new am2(b80Var.v, this.d, b80Var.M, b80Var.D, e41VarA, b80Var.p));
        this.x = jf0Var;
        b80 b80Var2 = this.b;
        this.y = new jf0(new nz1(b80Var2.s, b80Var2.q, this.r, this.d, b80Var2.I, this.s, b80Var2.p, jf0Var));
        b80 b80Var3 = this.b;
        this.z = new jf0(new qd0(b80Var3.q, b80Var3.p, this.i, b80Var3.B));
        b80 b80Var4 = this.b;
        this.A = new li2(this.d, this.e, new mi2(b80Var4.p, b80Var4.v2, b80Var4.g, b80Var4.q, b80Var4.D, b80Var4.I0, b80Var4.u0, b80Var4.B, b80Var4.A));
        jf0 jf0Var2 = new jf0(new tn2(this.u));
        this.B = jf0Var2;
        this.C = new nr1(this.d, jf0Var2);
        e41 e41Var = we1.b;
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(1);
        nr1 nr1Var = this.C;
        if (nr1Var != null) {
            linkedHashMapC.put("/sendMessageToSdk", nr1Var);
            this.D = new mr1(new we1(linkedHashMapC));
            LinkedHashMap linkedHashMapC2 = defpackage.dk0.c(1);
            mr1 mr1Var = this.D;
            if (mr1Var != null) {
                linkedHashMapC2.put("GmsgHandlerInstaller", mr1Var);
                or1 or1Var = new or1(new we1(linkedHashMapC2));
                b80 b80Var5 = this.b;
                this.E = new jf0(new sr1(b80Var5.B, b80Var5.X, or1Var));
                e41 e41Var2 = this.d;
                this.F = new hs1(e41Var2, this.B);
                ad0 ad0Var = new ad0();
                this.G = ad0Var;
                this.H = new fs1(e41Var2, ad0Var);
                jf0 jf0Var3 = new jf0(n52.f);
                this.I = jf0Var3;
                b80 b80Var6 = this.b;
                this.J = new g02(b80Var6.e, b80Var6.t, b80Var6.s, b80Var6.q, b80Var6.p, b80Var6.A, b80Var6.v, this.l, this.w, this.d, b80Var6.z, this.m, this.y, b80Var6.M, jf0Var3);
                this.K = e41.a(n40Var);
                this.L = new u53(new jf0(new fe(this.m)));
                li2 li2Var = this.A;
                cw4 cw4Var = this.v;
                b80 b80Var7 = this.b;
                this.M = new jf0(new ii(li2Var, cw4Var, b80Var7.g0, b80Var7.r0, b80Var7.p, b80Var7.A));
                return;
            }
            ki4.q("provider");
            return;
        }
        ki4.q("provider");
    }

    @Override // defpackage.cy4
    public final ts4 a() {
        return (InternalNativeAd) this.D0.get();
    }

    public final void a(PerAdNativeJavscriptEngineJsContext perAdNativeJavscriptEngineJsContext) {
        e41 e41Var = this.q0;
        b80 b80Var = this.b;
        this.x0 = new jf0(new li0(e41Var, b80Var.q0, this.d, b80Var.q));
        this.y0 = new jf0(new go1(this.h0));
        e41 e41Var2 = we1.b;
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(2);
        cw4 cw4Var = this.x0;
        if (cw4Var != null) {
            linkedHashMapC.put("FirebaseAnalyticsAdEventListener", cw4Var);
            cw4 cw4Var2 = this.y0;
            if (cw4Var2 != null) {
                this.z0 = new jf0(new g8(this.b.t, s82.l(linkedHashMapC, "NativeAdViewVisibilityChangedEventListener", cw4Var2, linkedHashMapC)));
                this.A0 = new jf0(new qq1(this.b.p, this.h0));
                LinkedHashMap linkedHashMapC2 = defpackage.dk0.c(1);
                cw4 cw4Var3 = this.A0;
                if (cw4Var3 != null) {
                    this.B0 = new jf0(new if1(this.b.t, s82.l(linkedHashMapC2, "NativeMediaViewFullyVisibleEventListener", cw4Var3, linkedHashMapC2)));
                    LinkedHashMap linkedHashMapC3 = defpackage.dk0.c(2);
                    cw4 cw4Var4 = this.z0;
                    if (cw4Var4 != null) {
                        linkedHashMapC3.put("AdVisibilityChangedEventEmitter", cw4Var4);
                        cw4 cw4Var5 = this.B0;
                        if (cw4Var5 != null) {
                            jf0 jf0Var = new jf0(new w7(this.b.t, s82.l(linkedHashMapC3, "MediaViewFullyVisibleEventEmitter", cw4Var5, linkedHashMapC3)));
                            b80 b80Var2 = this.b;
                            this.C0 = new jf0(new ko1(new jf0(new io1(b80Var2.t, jf0Var, b80Var2.A2, b80Var2.g, b80Var2.p)), this.y0, this.A0));
                            u90 u90Var = new u90(e41.a(perAdNativeJavscriptEngineJsContext));
                            b80 b80Var3 = this.b;
                            this.D0 = new jf0(new h81(b80Var3.t, this.c, this.d, this.e, this.i, this.j, this.m, this.z, this.s, this.h0, this.w0, this.C0, this.v0, u90Var, b80Var3.t1, this.x, b80Var3.A, this.g0));
                            ad0 ad0Var = this.b.q;
                            e41 e41Var3 = we1.b;
                            this.E0 = new jf0(new kj2(ad0Var, e41Var3));
                            this.F0 = new jf0(new b03(this.b.q, this.d, this.m, this.E0, new jf0(new g13(this.b.q, e41Var3)), vk4.a));
                            b80 b80Var4 = this.b;
                            new jf0(new ry1(b80Var4.I, this.d, b80Var4.p, b80Var4.s));
                            this.G0 = new jf0(new x40(this.m));
                            this.H0 = new jf0(new ip1(this.m));
                            this.I0 = new jf0(new rp1(this.m));
                            this.J0 = new jf0(new tp1(this.m, this.A));
                            this.K0 = new jf0(new ld1(this.h0, this.u));
                            b80 b80Var5 = this.b;
                            this.L0 = new jf0(new ot1(b80Var5.e, b80Var5.v, this.c, b80Var5.z0, this.j, b80Var5.g));
                            return;
                        }
                        ki4.q("provider");
                        return;
                    }
                    ki4.q("provider");
                    return;
                }
                ki4.q("provider");
                return;
            }
            ki4.q("provider");
            return;
        }
        ki4.q("provider");
    }

    public final void a(h1 h1Var, qs qsVar, qd2 qd2Var, e91 e91Var, eg2 eg2Var, o6 o6Var, cl1 cl1Var, defpackage.fq1 fq1Var) {
        this.c = new jf0(defpackage.cf1.i);
        this.d = e41.a(h1Var);
        this.e = e41.a(qsVar);
        this.f = new u90(e41.a(qd2Var));
        this.g = new u90(e41.a(e91Var));
        this.h = new u90(e41.a(eg2Var));
        this.i = new jf0(new os(this.f, this.g, this.h, new u90(e41.a(o6Var))));
        e41 e41Var = vk4.a;
        this.j = e41Var;
        b80 b80Var = this.b;
        this.k = new jf0(new ek1(b80Var.d4, e41Var, b80Var.t));
        this.l = e41Var;
        ad0 ad0Var = new ad0();
        this.m = ad0Var;
        this.n = new wi1(ad0Var);
        e41 e41Var2 = we1.b;
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(1);
        wi1 wi1Var = this.n;
        if (wi1Var != null) {
            linkedHashMapC.put("AdEventListener", wi1Var);
            jf0 jf0Var = new jf0(new ji1(this.b.q, new we1(linkedHashMapC)));
            b80 b80Var2 = this.b;
            jf0 jf0Var2 = new jf0(new mj1(b80Var2.d4, b80Var2.t, b80Var2.q, this.k, this.l, b80Var2.z, jf0Var));
            this.o = jf0Var2;
            this.p = new xi1(new jf0(new th1(jf0Var2)));
            this.q = new jf0(vl5.d);
            this.r = e41.a(fq1Var);
            this.s = e41.a(cl1Var);
            return;
        }
        ki4.q("provider");
    }
}
