package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;
import defpackage.b25;
import defpackage.cw4;
import defpackage.cy4;
import defpackage.io4;
import defpackage.ki4;
import defpackage.n52;
import defpackage.s82;
import defpackage.ts4;
import defpackage.vk4;
import defpackage.xw;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ab0 implements cy4 {
    public cw4 A;
    public cw4 B;
    public cw4 C;
    public cw4 D;
    public cw4 E;
    public cw4 F;
    public cw4 G;
    public cw4 H;
    public cw4 I;
    public cw4 J;
    public cw4 K;
    public e41 L;
    public cw4 M;
    public cw4 N;
    public s03 O;
    public cw4 P;
    public cw4 Q;
    public final b80 a;
    public cw4 b;
    public e41 c;
    public e41 d;
    public u90 e;
    public u90 f;
    public u90 g;
    public cw4 h;
    public e41 i;
    public li2 j;
    public e41 k;
    public e41 l;
    public e41 m;
    public cw4 n;
    public e41 o;
    public ad0 p;
    public e41 q;
    public cw4 r;
    public fm1 s;
    public cw4 t;
    public cw4 u;
    public e41 v;
    public cw4 w;
    public cw4 x;
    public e41 y;
    public e41 z;

    public ab0(b80 b80Var, defpackage.rr rrVar, rh2 rh2Var, Integer num, h1 h1Var, qs qsVar, co2 co2Var, qd2 qd2Var, e91 e91Var, eg2 eg2Var, o6 o6Var, t32 t32Var, b25 b25Var, cl1 cl1Var) {
        this.a = b80Var;
        a(rh2Var, num, h1Var, qsVar, co2Var, qd2Var, e91Var, eg2Var, o6Var, t32Var);
        a(rrVar, b25Var, cl1Var);
        g();
    }

    public final void a(defpackage.rr rrVar, b25 b25Var, cl1 cl1Var) {
        int i = qo2.c;
        List listH = defpackage.dk0.h(1);
        List listH2 = defpackage.dk0.h(1);
        cw4 cw4Var = this.r;
        boolean z = po2.c;
        if (!z && cw4Var == null) {
            xw.i("Codegen error? Null provider");
            return;
        }
        listH.add(cw4Var);
        fm1 fm1Var = this.s;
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
        b80 b80Var = this.a;
        this.t = new jf0(new g43(b80Var.B, b80Var.A3, b80Var.N, this.j, this.k, this.l, this.c, this.h, this.m, b80Var.g, this.n, b80Var.e4, this.o, this.p, b80Var.E2, qo2Var, b80Var.p));
        b80 b80Var2 = this.a;
        this.u = new jf0(new qd0(b80Var2.q, b80Var2.p, this.h, b80Var2.B));
        e41 e41VarA = e41.a(rrVar);
        this.v = e41VarA;
        this.w = new jf0(new g7(this.a.P2, e41VarA));
        e41 e41Var = this.c;
        b80 b80Var3 = this.a;
        this.x = new jf0(new z32(e41Var, b80Var3.f4, b80Var3.p));
        e41 e41Var2 = we1.b;
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(4);
        cw4 cw4Var2 = this.t;
        if (cw4Var2 == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("TrackingPingMonitorAsAdEventListener", cw4Var2);
        cw4 cw4Var3 = this.u;
        if (cw4Var3 == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("DelegatingAdEventListener", cw4Var3);
        cw4 cw4Var4 = this.w;
        if (cw4Var4 == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("AdStatsTrackerListener", cw4Var4);
        cw4 cw4Var5 = this.x;
        if (cw4Var5 == null) {
            ki4.q("provider");
            return;
        }
        ad0.a(this.p, new jf0(new f2(this.a.q, s82.l(linkedHashMapC, "PlayPrewarmListener", cw4Var5, linkedHashMapC), this.c)));
        this.y = e41.a(cl1Var);
        e41 e41VarA2 = e41.a(b25Var);
        this.z = e41VarA2;
        b80 b80Var4 = this.a;
        this.A = new jf0(new o03(b80Var4.q, e41VarA2, this.p, this.c, b80Var4.c1));
        jf0 jf0Var = new jf0(new d71(this.y));
        this.B = jf0Var;
        b80 b80Var5 = this.a;
        this.C = new jf0(new co1(b80Var5.t, b80Var5.q, this.y, b80Var5.p, jf0Var, b80Var5.o1, this.v, defpackage.jg0.e));
        e41 e41Var3 = this.v;
        b80 b80Var6 = this.a;
        this.D = new jf0(new li0(e41Var3, b80Var6.q0, this.c, b80Var6.q));
        this.E = new jf0(new go1(this.A));
        LinkedHashMap linkedHashMapC2 = defpackage.dk0.c(2);
        cw4 cw4Var6 = this.D;
        if (cw4Var6 == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC2.put("FirebaseAnalyticsAdEventListener", cw4Var6);
        cw4 cw4Var7 = this.E;
        if (cw4Var7 == null) {
            ki4.q("provider");
            return;
        }
        this.F = new jf0(new g8(this.a.t, s82.l(linkedHashMapC2, "NativeAdViewVisibilityChangedEventListener", cw4Var7, linkedHashMapC2)));
        this.G = new jf0(new qq1(this.a.p, this.A));
        LinkedHashMap linkedHashMapC3 = defpackage.dk0.c(1);
        cw4 cw4Var8 = this.G;
        if (cw4Var8 == null) {
            ki4.q("provider");
            return;
        }
        this.H = new jf0(new if1(this.a.t, s82.l(linkedHashMapC3, "NativeMediaViewFullyVisibleEventListener", cw4Var8, linkedHashMapC3)));
        LinkedHashMap linkedHashMapC4 = defpackage.dk0.c(2);
        cw4 cw4Var9 = this.F;
        if (cw4Var9 == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC4.put("AdVisibilityChangedEventEmitter", cw4Var9);
        cw4 cw4Var10 = this.H;
        if (cw4Var10 == null) {
            ki4.q("provider");
            return;
        }
        jf0 jf0Var2 = new jf0(new w7(this.a.t, s82.l(linkedHashMapC4, "MediaViewFullyVisibleEventEmitter", cw4Var10, linkedHashMapC4)));
        this.I = jf0Var2;
        b80 b80Var7 = this.a;
        jf0 jf0Var3 = new jf0(new io1(b80Var7.t, jf0Var2, b80Var7.A2, b80Var7.g, b80Var7.p));
        this.J = jf0Var3;
        this.K = new jf0(new ko1(jf0Var3, this.E, this.G));
        this.L = vk4.a;
    }

    @Override // defpackage.cy4
    public final io4 f() {
        return (io4) this.Q.get();
    }

    public final void g() {
        b80 b80Var = this.a;
        jf0 jf0Var = new jf0(new am2(b80Var.v, this.c, b80Var.M, b80Var.D, this.q, b80Var.p));
        b80 b80Var2 = this.a;
        this.M = new jf0(new h81(b80Var2.t, this.b, this.c, this.d, this.h, this.i, this.p, this.u, this.y, this.A, this.C, this.K, this.B, this.L, b80Var2.t1, jf0Var, b80Var2.A, this.o));
        this.N = new jf0(new kj2(this.a.q, we1.b));
        this.O = new s03(new jf0(new q13(this.y, this.a.t)));
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(1);
        s03 s03Var = this.O;
        if (s03Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("provideThirdPartyVideoEventListener", s03Var);
        this.P = new jf0(new g13(this.a.q, new we1(linkedHashMapC)));
        this.Q = new jf0(new b03(this.a.q, this.c, this.p, this.N, this.P, new u90(this.z)));
        b80 b80Var3 = this.a;
        new jf0(new ry1(b80Var3.I, this.c, b80Var3.p, b80Var3.s));
    }

    @Override // defpackage.cy4
    public final ts4 a() {
        return (InternalNativeAd) this.M.get();
    }

    public final void a(rh2 rh2Var, Integer num, h1 h1Var, qs qsVar, co2 co2Var, qd2 qd2Var, e91 e91Var, eg2 eg2Var, o6 o6Var, t32 t32Var) {
        this.b = new jf0(defpackage.cf1.i);
        this.c = e41.a(h1Var);
        this.d = e41.a(qsVar);
        this.e = new u90(e41.a(qd2Var));
        this.f = new u90(e41.a(e91Var));
        this.g = new u90(e41.a(eg2Var));
        this.h = new jf0(new os(this.e, this.f, this.g, new u90(e41.a(o6Var))));
        e41 e41Var = vk4.a;
        this.i = e41Var;
        b80 b80Var = this.a;
        this.j = new li2(this.c, this.d, new mi2(b80Var.p, b80Var.v2, b80Var.g, b80Var.q, b80Var.D, b80Var.I0, b80Var.u0, b80Var.B, b80Var.A));
        this.k = e41Var;
        this.l = e41.a(co2Var);
        this.m = e41.a(num);
        this.n = new jf0(n52.e);
        this.o = e41.a(t32Var);
        this.p = new ad0();
        e41 e41VarA = e41.a(rh2Var);
        this.q = e41VarA;
        this.r = new jf0(new ns(e41VarA));
        this.s = new fm1(e41Var);
    }
}
