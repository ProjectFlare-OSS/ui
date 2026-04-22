package ads_mobile_sdk;

import android.view.View;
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
public final class p90 implements bz4 {
    public cw4 A;
    public cw4 A0;
    public li2 B;
    public cw4 B0;
    public cw4 C;
    public cw4 C0;
    public nr1 D;
    public cw4 D0;
    public mr1 E;
    public cw4 E0;
    public cw4 F;
    public cw4 F0;
    public hs1 G;
    public cw4 G0;
    public ad0 H;
    public cw4 H0;
    public fs1 I;
    public cw4 I0;
    public cw4 J;
    public cw4 J0;
    public g02 K;
    public cw4 K0;
    public e41 L;
    public cw4 L0;
    public u53 M;
    public cw4 M0;
    public cw4 N;
    public cw4 N0;
    public cw4 O;
    public cw4 O0;
    public v53 P;
    public cw4 P0;
    public z53 Q;
    public cw4 Q0;
    public b63 R;
    public cw4 R0;
    public ad0 S;
    public cw4 S0;
    public c63 T;
    public cw4 T0;
    public d63 U;
    public cw4 U0;
    public e63 V;
    public cw4 V0;
    public f63 W;
    public cw4 W0;
    public w53 X;
    public cw4 X0;
    public x53 Y;
    public cw4 Y0;
    public y53 Z;
    public cw4 Z0;
    public final h1 a;
    public g63 a0;
    public cw4 a1;
    public final b80 b;
    public a63 b0;
    public cw4 b1;
    public cw4 c;
    public i53 c0;
    public cw4 c1;
    public e41 d;
    public bw1 d0;
    public cw4 d1;
    public e41 e;
    public gs1 e0;
    public cw4 e1;
    public u90 f;
    public we1 f0;
    public u90 g;
    public ds1 g0;
    public u90 h;
    public cw4 h0;
    public cw4 i;
    public e41 i0;
    public e41 j;
    public cw4 j0;
    public u90 k;
    public es1 k0;
    public cw4 l;
    public u90 l0;
    public e41 m;
    public e41 m0;
    public ad0 n;
    public e41 n0;
    public wi1 o;
    public cw4 o0;
    public cw4 p;
    public cw4 p0;
    public xi1 q;
    public fm1 q0;
    public cw4 r;
    public cw4 r0;
    public e41 s;
    public e41 s0;
    public e41 t;
    public cw4 t0;
    public e41 u;
    public cw4 u0;
    public e41 v;
    public cw4 v0;
    public cw4 w;
    public cw4 w0;
    public e41 x;
    public cw4 x0;
    public cw4 y;
    public we1 y0;
    public cw4 z;
    public cw4 z0;

    public p90(b80 b80Var, defpackage.rr rrVar, rh2 rh2Var, Integer num, h1 h1Var, qs qsVar, co2 co2Var, qd2 qd2Var, e91 e91Var, eg2 eg2Var, o6 o6Var, t32 t32Var, lw4 lw4Var, cl1 cl1Var, PerAdNativeJavscriptEngineJsContext perAdNativeJavscriptEngineJsContext, n40 n40Var, defpackage.fq1 fq1Var, defpackage.xd2 xd2Var, View view, bs0 bs0Var) {
        this.b = b80Var;
        this.a = h1Var;
        a(h1Var, qsVar, qd2Var, e91Var, eg2Var, o6Var, fq1Var, bs0Var);
        a(rh2Var, lw4Var, cl1Var, n40Var, xd2Var);
        g();
        a(rrVar, num, co2Var, t32Var, view);
        a(perAdNativeJavscriptEngineJsContext);
        h();
    }

    public final void a(defpackage.rr rrVar, Integer num, co2 co2Var, t32 t32Var, View view) {
        this.g0 = new ds1(this.f0);
        e41 e41Var = we1.b;
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(1);
        ds1 ds1Var = this.g0;
        if (ds1Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("GmsgHandlerInstaller", ds1Var);
        is1 is1Var = new is1(new we1(linkedHashMapC));
        b80 b80Var = this.b;
        this.h0 = new jf0(new yr1(b80Var.B, b80Var.X, is1Var));
        e41 e41VarA = e41.a(t32Var);
        this.i0 = e41VarA;
        e41 e41Var2 = this.s;
        b80 b80Var2 = this.b;
        jf0 jf0Var = new jf0(new sk0(e41Var2, b80Var2.t, b80Var2.q, b80Var2.N, this.t, b80Var2.c1, this.u, b80Var2.B, this.i, b80Var2.g, this.v, this.w, this.z, this.A, this.B, this.n, this.F, this.h0, this.x, this.d, b80Var2.j4, b80Var2.p, this.y, b80Var2.A, e41VarA));
        this.j0 = jf0Var;
        ad0.a(this.H, new jf0(new ju0(this.b.t, this.r, jf0Var)));
        this.k0 = new es1(this.H);
        this.l0 = new u90(e41.a(view));
        this.m0 = e41.a(co2Var);
        this.n0 = e41.a(num);
        this.o0 = new jf0(n52.e);
        this.p0 = new jf0(new ns(this.x));
        this.q0 = new fm1(new u90(this.u));
        int i = qo2.c;
        List listH = defpackage.dk0.h(1);
        List listH2 = defpackage.dk0.h(1);
        cw4 cw4Var = this.p0;
        boolean z = po2.c;
        if (!z && cw4Var == null) {
            xw.i("Codegen error? Null provider");
            return;
        }
        listH.add(cw4Var);
        fm1 fm1Var = this.q0;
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
        this.r0 = new jf0(new g43(b80Var3.B, b80Var3.A3, b80Var3.N, this.B, this.l0, this.m0, this.d, this.i, this.n0, b80Var3.g, this.o0, b80Var3.e4, this.i0, this.n, b80Var3.E2, qo2Var, b80Var3.p));
        e41 e41VarA2 = e41.a(rrVar);
        this.s0 = e41VarA2;
        this.t0 = new jf0(new g7(this.b.P2, e41VarA2));
        e41 e41Var3 = this.d;
        b80 b80Var4 = this.b;
        this.u0 = new jf0(new z32(e41Var3, b80Var4.f4, b80Var4.p));
        this.v0 = new jf0(new cq1(this.v));
        this.w0 = new jf0(new ur1(this.F));
        this.x0 = new jf0(new xa3(this.j, this.z));
        bx4 bx4Var = new bx4(12);
        bx4Var.a("MraidAdEventListener", this.q);
        bx4Var.a("hideValidatorOverlayGmsgHandlerAsAdEventListener", this.k0);
        bx4Var.a("TrackingPingMonitorAsAdEventListener", this.r0);
        bx4Var.a("DelegatingAdEventListener", this.A);
        bx4Var.a("AdStatsTrackerListener", this.t0);
        bx4Var.a("PlayPrewarmListener", this.u0);
        bx4Var.a("NativeJavascriptEngineLifeCycleMonitor", this.v0);
        bx4Var.a("NativeOnePointFiveOverlayMonitor", this.w0);
        bx4Var.a("SafeBrowsingLifecycleMonitor", this.y);
        bx4Var.a("OmidMonitorAsAdEventListener", this.z);
        bx4Var.a("WebViewLifecycleMonitor", this.x0);
        bx4Var.a("SafeBrowsingLifecycleMonitor", this.y);
        this.y0 = new we1(bx4Var.a);
    }

    @Override // defpackage.bz4
    public final mt4 d() {
        z34.i(12, "expectedSize");
        defpackage.ve veVar = new defpackage.ve(12);
        h1 h1Var = this.a;
        o02 o02Var = (o02) this.S.get();
        h1Var.getClass();
        o02Var.getClass();
        veVar.m("/open", new t42(h1Var, o02Var));
        h1 h1Var2 = this.a;
        yp ypVar = (yp) this.O.get();
        h1Var2.getClass();
        ypVar.getClass();
        veVar.m("/click", new t42(h1Var2, ypVar));
        h1 h1Var3 = this.a;
        w40 w40Var = (w40) this.K0.get();
        h1Var3.getClass();
        w40Var.getClass();
        veVar.m("/nativeAdCustomClick", new t42(h1Var3, w40Var));
        h1 h1Var4 = this.a;
        hp1 hp1Var = (hp1) this.L0.get();
        h1Var4.getClass();
        hp1Var.getClass();
        veVar.m("/clickRecorded", new t42(h1Var4, hp1Var));
        h1 h1Var5 = this.a;
        qp1 qp1Var = (qp1) this.M0.get();
        h1Var5.getClass();
        qp1Var.getClass();
        veVar.m("/nativeImpression", new t42(h1Var5, qp1Var));
        h1 h1Var6 = this.a;
        sp1 sp1Var = (sp1) this.N0.get();
        h1Var6.getClass();
        sp1Var.getClass();
        veVar.m("/nativeImpressionFlowControl", new t42(h1Var6, sp1Var));
        h1 h1Var7 = this.a;
        kd1 kd1Var = (kd1) this.O0.get();
        h1Var7.getClass();
        kd1Var.getClass();
        veVar.m("/loadHtml", new t42(h1Var7, kd1Var));
        h1 h1Var8 = this.a;
        sp2 sp2Var = (sp2) this.Q0.get();
        h1Var8.getClass();
        sp2Var.getClass();
        veVar.m("/showOverlay", new t42(h1Var8, sp2Var));
        h1 h1Var9 = this.a;
        fu0 fu0Var = (fu0) this.R0.get();
        h1Var9.getClass();
        fu0Var.getClass();
        veVar.m("/hideOverlay", new t42(h1Var9, fu0Var));
        h1 h1Var10 = this.a;
        yd1 yd1Var = (yd1) this.S0.get();
        h1Var10.getClass();
        yd1Var.getClass();
        veVar.m("/logScionEvent", new t42(h1Var10, yd1Var));
        h1 h1Var11 = this.a;
        qd1 qd1Var = (qd1) this.T0.get();
        h1Var11.getClass();
        qd1Var.getClass();
        veVar.m("/loadNativeAdPolicyViolations", new t42(h1Var11, qd1Var));
        h1 h1Var12 = this.a;
        vp2 vp2Var = (vp2) this.U0.get();
        h1Var12.getClass();
        vp2Var.getClass();
        veVar.m("/showValidatorOverlay", new t42(h1Var12, vp2Var));
        return new mt4(defpackage.t43.b(1, new Object[]{"GmsgHandlerInstaller", new s42(veVar.b())}, null));
    }

    @Override // defpackage.cy4
    public final io4 f() {
        return (io4) this.J0.get();
    }

    public final void g() {
        li2 li2Var = this.B;
        cw4 cw4Var = this.w;
        b80 b80Var = this.b;
        jf0 jf0Var = new jf0(new ii(li2Var, cw4Var, b80Var.g0, b80Var.r0, b80Var.p, b80Var.A));
        this.N = jf0Var;
        b80 b80Var2 = this.b;
        jf0 jf0Var2 = new jf0(new zp(b80Var2.N, this.n, jf0Var, b80Var2.e4, this.d));
        this.O = jf0Var2;
        this.P = new v53(jf0Var2);
        b80 b80Var3 = this.b;
        this.Q = new z53(b80Var3.U3);
        this.R = new b63(b80Var3.g3);
        ad0 ad0Var = new ad0();
        this.S = ad0Var;
        this.T = new c63(ad0Var);
        this.U = new d63(b80Var3.b0);
        this.V = new e63(b80Var3.T3);
        this.W = new f63(b80Var3.S3);
        this.X = new w53(b80Var3.U0);
        this.Y = new x53(b80Var3.S0);
        this.Z = new y53();
        this.a0 = new g63(new jf0(new s0(this.J)));
        e41 e41Var = we1.b;
        bx4 bx4Var = new bx4(12);
        bx4Var.a("/appEvent", this.M);
        bx4Var.a("/click", this.P);
        bx4Var.a("/delayPageLoaded", this.Q);
        bx4Var.a("/httpTrack", this.R);
        bx4Var.a("/open", this.T);
        bx4Var.a("/result", this.U);
        bx4Var.a("/video", this.V);
        bx4Var.a("/videoMeta", this.W);
        bx4Var.a("/close", this.X);
        bx4Var.a("/customClose", this.Y);
        bx4Var.a("/delayPageClosed", this.Z);
        bx4Var.a("/backButton", this.a0);
        this.b0 = new a63(new we1(bx4Var.a));
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(3);
        a63 a63Var = this.b0;
        if (a63Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("GmsgHandlerInstaller", a63Var);
        linkedHashMapC.put("SetFollowUrls", d55.g);
        linkedHashMapC.put("SetExpanded", vk5.d);
        h63 h63Var = new h63(new we1(linkedHashMapC));
        b80 b80Var4 = this.b;
        e41 e41Var2 = b80Var4.e;
        cw4 cw4Var2 = b80Var4.t;
        cw4 cw4Var3 = b80Var4.s;
        ad0 ad0Var2 = b80Var4.q;
        cw4 cw4Var4 = b80Var4.p;
        ad0 ad0Var3 = b80Var4.A;
        cw4 cw4Var5 = b80Var4.v;
        e41 e41Var3 = this.x;
        e41 e41Var4 = this.d;
        cw4 cw4Var6 = b80Var4.z;
        ad0 ad0Var4 = this.n;
        cw4 cw4Var7 = this.z;
        cw4 cw4Var8 = b80Var4.M;
        e41 e41Var5 = this.L;
        cw4 cw4Var9 = this.i;
        cw4 cw4Var10 = b80Var4.X;
        cw4 cw4Var11 = this.J;
        cw4 cw4Var12 = b80Var4.B;
        this.c0 = new i53(e41Var2, cw4Var2, cw4Var3, ad0Var2, cw4Var4, ad0Var3, cw4Var5, e41Var3, e41Var4, cw4Var6, ad0Var4, cw4Var7, cw4Var8, e41Var5, cw4Var9, cw4Var10, h63Var, cw4Var11, cw4Var12);
        e41 e41Var6 = this.e;
        this.d0 = new bw1(e41Var4, e41Var6, b80Var4.q1, b80Var4.v2, cw4Var4);
        jf0 jf0Var3 = new jf0(new l42(e41Var4, b80Var4.g, e41Var6, ad0Var2, cw4Var12));
        ad0 ad0Var5 = this.S;
        b80 b80Var5 = this.b;
        ad0.a(ad0Var5, new jf0(new p02(b80Var5.e, b80Var5.p, b80Var5.M, b80Var5.N, this.n, b80Var5.z, this.K, this.c0, this.p, this.N, this.x, b80Var5.I1, b80Var5.e4, this.d, this.y, this.d0, jf0Var3)));
        this.e0 = new gs1(this.S);
        LinkedHashMap linkedHashMapC2 = defpackage.dk0.c(3);
        hs1 hs1Var = this.G;
        if (hs1Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC2.put("/sendMessageToSdk", hs1Var);
        fs1 fs1Var = this.I;
        if (fs1Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC2.put("/hideValidatorOverlay", fs1Var);
        gs1 gs1Var = this.e0;
        if (gs1Var == null) {
            ki4.q("provider");
        } else {
            linkedHashMapC2.put("/open", gs1Var);
            this.f0 = new we1(linkedHashMapC2);
        }
    }

    public final void h() {
        this.N0 = new jf0(new tp1(this.n, this.B));
        this.O0 = new jf0(new ld1(this.j0, this.v));
        b80 b80Var = this.b;
        jf0 jf0Var = new jf0(new ot1(b80Var.e, b80Var.v, this.c, b80Var.z0, this.k, b80Var.g));
        this.P0 = jf0Var;
        this.Q0 = new jf0(new tp2(this.b.s, this.j0, jf0Var));
        this.R0 = new jf0(new gu0(this.b.t, this.j0, this.P0));
        this.S0 = new jf0(new zd1(this.b.q0, this.d));
        b80 b80Var2 = this.b;
        this.T0 = new jf0(new rd1(b80Var2.p, this.j0, this.v, b80Var2.c1, b80Var2.t, this.r));
        this.U0 = new jf0(new wp2(this.b.s, this.j0));
        this.V0 = new jf0(new it1(this.j0, this.t));
        this.W0 = new jf0(new u33(this.P0));
        this.X0 = new jf0(new i73(this.P0));
        this.Y0 = new jf0(new eo1(this.j0));
        this.Z0 = new jf0(new fp1(this.j0));
        u90 u90Var = this.k;
        b80 b80Var3 = this.b;
        this.a1 = new jf0(new cb3(u90Var, b80Var3.t, b80Var3.p));
        this.b1 = new jf0(new nc3(this.b.t, this.k));
        e41 e41Var = we1.b;
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(2);
        cw4 cw4Var = this.a1;
        if (cw4Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("WebViewPauseResumeListener", cw4Var);
        cw4 cw4Var2 = this.b1;
        if (cw4Var2 == null) {
            ki4.q("provider");
            return;
        }
        this.c1 = new jf0(new sc3(this.b.t, s82.l(linkedHashMapC, "WebViewVisibilityChangedAfmaEventListener", cw4Var2, linkedHashMapC)));
        b80 b80Var4 = this.b;
        this.d1 = new jf0(new lt1(b80Var4.d4, this.k, b80Var4.t));
        LinkedHashMap linkedHashMapC2 = defpackage.dk0.c(4);
        cw4 cw4Var3 = this.c1;
        if (cw4Var3 == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC2.put("WebViewVisibilityChangedEventEmitter", cw4Var3);
        cw4 cw4Var4 = this.l;
        if (cw4Var4 == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC2.put("MraidViewabilityEventListener", cw4Var4);
        cw4 cw4Var5 = this.P0;
        if (cw4Var5 == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC2.put("NativeVideoViewabilityMonitor", cw4Var5);
        cw4 cw4Var6 = this.d1;
        if (cw4Var6 == null) {
            ki4.q("provider");
            return;
        }
        jf0 jf0Var2 = new jf0(new hc3(this.b.t, s82.l(linkedHashMapC2, "NativeVideoMraidViewabilityEventListener", cw4Var6, linkedHashMapC2)));
        b80 b80Var5 = this.b;
        this.e1 = new jf0(new kc3(b80Var5.t, jf0Var2, b80Var5.A2, this.k, b80Var5.g, b80Var5.p, this.x));
    }

    public final void a(rh2 rh2Var, lw4 lw4Var, cl1 cl1Var, n40 n40Var, defpackage.xd2 xd2Var) {
        this.t = e41.a(cl1Var);
        this.u = e41.a(xd2Var);
        this.v = e41.a(lw4Var);
        this.w = new jf0(defpackage.ll0.d);
        e41 e41VarA = e41.a(rh2Var);
        this.x = e41VarA;
        b80 b80Var = this.b;
        jf0 jf0Var = new jf0(new am2(b80Var.v, this.d, b80Var.M, b80Var.D, e41VarA, b80Var.p));
        this.y = jf0Var;
        b80 b80Var2 = this.b;
        this.z = new jf0(new nz1(b80Var2.s, b80Var2.q, this.s, this.d, b80Var2.I, this.t, b80Var2.p, jf0Var));
        b80 b80Var3 = this.b;
        this.A = new jf0(new qd0(b80Var3.q, b80Var3.p, this.i, b80Var3.B));
        b80 b80Var4 = this.b;
        this.B = new li2(this.d, this.e, new mi2(b80Var4.p, b80Var4.v2, b80Var4.g, b80Var4.q, b80Var4.D, b80Var4.I0, b80Var4.u0, b80Var4.B, b80Var4.A));
        jf0 jf0Var2 = new jf0(new tn2(this.v));
        this.C = jf0Var2;
        this.D = new nr1(this.d, jf0Var2);
        e41 e41Var = we1.b;
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(1);
        nr1 nr1Var = this.D;
        if (nr1Var != null) {
            linkedHashMapC.put("/sendMessageToSdk", nr1Var);
            this.E = new mr1(new we1(linkedHashMapC));
            LinkedHashMap linkedHashMapC2 = defpackage.dk0.c(1);
            mr1 mr1Var = this.E;
            if (mr1Var != null) {
                linkedHashMapC2.put("GmsgHandlerInstaller", mr1Var);
                or1 or1Var = new or1(new we1(linkedHashMapC2));
                b80 b80Var5 = this.b;
                this.F = new jf0(new sr1(b80Var5.B, b80Var5.X, or1Var));
                e41 e41Var2 = this.d;
                this.G = new hs1(e41Var2, this.C);
                ad0 ad0Var = new ad0();
                this.H = ad0Var;
                this.I = new fs1(e41Var2, ad0Var);
                jf0 jf0Var3 = new jf0(n52.f);
                this.J = jf0Var3;
                b80 b80Var6 = this.b;
                this.K = new g02(b80Var6.e, b80Var6.t, b80Var6.s, b80Var6.q, b80Var6.p, b80Var6.A, b80Var6.v, this.m, this.x, this.d, b80Var6.z, this.n, this.z, b80Var6.M, jf0Var3);
                this.L = e41.a(n40Var);
                this.M = new u53(new jf0(new fe(this.n)));
                return;
            }
            ki4.q("provider");
            return;
        }
        ki4.q("provider");
    }

    @Override // defpackage.cy4
    public final ts4 a() {
        return (InternalNativeAd) this.H0.get();
    }

    public final void a(PerAdNativeJavscriptEngineJsContext perAdNativeJavscriptEngineJsContext) {
        ad0.a(this.n, new jf0(new f2(this.b.q, this.y0, this.d)));
        jf0 jf0Var = new jf0(new d71(this.t));
        this.z0 = jf0Var;
        b80 b80Var = this.b;
        this.A0 = new jf0(new co1(b80Var.t, b80Var.q, this.t, b80Var.p, jf0Var, b80Var.o1, this.s0, this.s));
        e41 e41Var = this.s0;
        b80 b80Var2 = this.b;
        this.B0 = new jf0(new li0(e41Var, b80Var2.q0, this.d, b80Var2.q));
        this.C0 = new jf0(new go1(this.j0));
        e41 e41Var2 = we1.b;
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(2);
        cw4 cw4Var = this.B0;
        if (cw4Var != null) {
            linkedHashMapC.put("FirebaseAnalyticsAdEventListener", cw4Var);
            cw4 cw4Var2 = this.C0;
            if (cw4Var2 != null) {
                this.D0 = new jf0(new g8(this.b.t, s82.l(linkedHashMapC, "NativeAdViewVisibilityChangedEventListener", cw4Var2, linkedHashMapC)));
                this.E0 = new jf0(new qq1(this.b.p, this.j0));
                LinkedHashMap linkedHashMapC2 = defpackage.dk0.c(1);
                cw4 cw4Var3 = this.E0;
                if (cw4Var3 != null) {
                    this.F0 = new jf0(new if1(this.b.t, s82.l(linkedHashMapC2, "NativeMediaViewFullyVisibleEventListener", cw4Var3, linkedHashMapC2)));
                    LinkedHashMap linkedHashMapC3 = defpackage.dk0.c(2);
                    cw4 cw4Var4 = this.D0;
                    if (cw4Var4 != null) {
                        linkedHashMapC3.put("AdVisibilityChangedEventEmitter", cw4Var4);
                        cw4 cw4Var5 = this.F0;
                        if (cw4Var5 != null) {
                            jf0 jf0Var2 = new jf0(new w7(this.b.t, s82.l(linkedHashMapC3, "MediaViewFullyVisibleEventEmitter", cw4Var5, linkedHashMapC3)));
                            b80 b80Var3 = this.b;
                            this.G0 = new jf0(new ko1(new jf0(new io1(b80Var3.t, jf0Var2, b80Var3.A2, b80Var3.g, b80Var3.p)), this.C0, this.E0));
                            u90 u90Var = new u90(e41.a(perAdNativeJavscriptEngineJsContext));
                            b80 b80Var4 = this.b;
                            this.H0 = new jf0(new h81(b80Var4.t, this.c, this.d, this.e, this.i, this.k, this.n, this.A, this.t, this.j0, this.A0, this.G0, this.z0, u90Var, b80Var4.t1, this.y, b80Var4.A, this.i0));
                            ad0 ad0Var = this.b.q;
                            e41 e41Var3 = we1.b;
                            this.I0 = new jf0(new kj2(ad0Var, e41Var3));
                            this.J0 = new jf0(new b03(this.b.q, this.d, this.n, this.I0, new jf0(new g13(this.b.q, e41Var3)), vk4.a));
                            b80 b80Var5 = this.b;
                            new jf0(new ry1(b80Var5.I, this.d, b80Var5.p, b80Var5.s));
                            this.K0 = new jf0(new x40(this.n));
                            this.L0 = new jf0(new ip1(this.n));
                            this.M0 = new jf0(new rp1(this.n));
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

    public final void a(h1 h1Var, qs qsVar, qd2 qd2Var, e91 e91Var, eg2 eg2Var, o6 o6Var, defpackage.fq1 fq1Var, bs0 bs0Var) {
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
        b80 b80Var = this.b;
        this.l = new jf0(new ek1(b80Var.d4, u90Var, b80Var.t));
        this.m = vk4.a;
        ad0 ad0Var = new ad0();
        this.n = ad0Var;
        this.o = new wi1(ad0Var);
        e41 e41Var = we1.b;
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(1);
        wi1 wi1Var = this.o;
        if (wi1Var != null) {
            linkedHashMapC.put("AdEventListener", wi1Var);
            jf0 jf0Var = new jf0(new ji1(this.b.q, new we1(linkedHashMapC)));
            b80 b80Var2 = this.b;
            jf0 jf0Var2 = new jf0(new mj1(b80Var2.d4, b80Var2.t, b80Var2.q, this.l, this.m, b80Var2.z, jf0Var));
            this.p = jf0Var2;
            this.q = new xi1(new jf0(new th1(jf0Var2)));
            this.r = new jf0(vl5.d);
            this.s = e41.a(fq1Var);
            return;
        }
        ki4.q("provider");
    }
}
