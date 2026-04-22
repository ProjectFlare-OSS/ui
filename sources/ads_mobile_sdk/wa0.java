package ads_mobile_sdk;

import android.view.View;
import defpackage.cw4;
import defpackage.cy4;
import defpackage.io4;
import defpackage.ki4;
import defpackage.n52;
import defpackage.s82;
import defpackage.ts4;
import defpackage.vk4;
import defpackage.xw;
import defpackage.z15;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wa0 implements cy4 {
    public cw4 A;
    public cw4 B;
    public cw4 C;
    public cw4 D;
    public cw4 E;
    public cw4 F;
    public cw4 G;
    public final b80 a;
    public e41 b;
    public cw4 c;
    public e41 d;
    public e41 e;
    public u90 f;
    public u90 g;
    public u90 h;
    public cw4 i;
    public e41 j;
    public li2 k;
    public u90 l;
    public e41 m;
    public e41 n;
    public cw4 o;
    public e41 p;
    public ad0 q;
    public e41 r;
    public cw4 s;
    public qo2 t;
    public cw4 u;
    public cw4 v;
    public e41 w;
    public cw4 x;
    public cw4 y;
    public cw4 z;

    public wa0(b80 b80Var, defpackage.rr rrVar, rh2 rh2Var, Integer num, h1 h1Var, qs qsVar, co2 co2Var, qd2 qd2Var, e91 e91Var, eg2 eg2Var, o6 o6Var, t32 t32Var, z15 z15Var, View view) {
        this.a = b80Var;
        a(rh2Var, num, h1Var, qsVar, co2Var, qd2Var, e91Var, eg2Var, o6Var, t32Var, view);
        a(rrVar, z15Var);
    }

    public final void a(defpackage.rr rrVar, z15 z15Var) {
        b80 b80Var = this.a;
        this.u = new jf0(new g43(b80Var.B, b80Var.A3, b80Var.N, this.k, this.l, this.m, this.d, this.i, this.n, b80Var.g, this.o, b80Var.e4, this.p, this.q, b80Var.E2, this.t, b80Var.p));
        b80 b80Var2 = this.a;
        this.v = new jf0(new qd0(b80Var2.q, b80Var2.p, this.i, b80Var2.B));
        e41 e41VarA = e41.a(rrVar);
        this.w = e41VarA;
        this.x = new jf0(new g7(this.a.P2, e41VarA));
        e41 e41Var = this.d;
        b80 b80Var3 = this.a;
        this.y = new jf0(new z32(e41Var, b80Var3.f4, b80Var3.p));
        e41 e41Var2 = we1.b;
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(4);
        cw4 cw4Var = this.u;
        if (cw4Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("TrackingPingMonitorAsAdEventListener", cw4Var);
        cw4 cw4Var2 = this.v;
        if (cw4Var2 == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("DelegatingAdEventListener", cw4Var2);
        cw4 cw4Var3 = this.x;
        if (cw4Var3 == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("AdStatsTrackerListener", cw4Var3);
        cw4 cw4Var4 = this.y;
        if (cw4Var4 == null) {
            ki4.q("provider");
            return;
        }
        ad0.a(this.q, new jf0(new f2(this.a.q, s82.l(linkedHashMapC, "PlayPrewarmListener", cw4Var4, linkedHashMapC), this.d)));
        b80 b80Var4 = this.a;
        this.z = new jf0(new am2(b80Var4.v, this.d, b80Var4.M, b80Var4.D, this.r, b80Var4.p));
        this.A = new jf0(new e61(this.b, this.c, this.d, this.e, this.i, this.j, this.q, this.v, this.a.t1, this.z, this.p, e41.a(z15Var)));
        ad0 ad0Var = this.a.q;
        e41 e41Var3 = we1.b;
        this.B = new jf0(new kj2(ad0Var, e41Var3));
        this.C = new jf0(new b03(this.a.q, this.d, this.q, this.B, new jf0(new g13(this.a.q, e41Var3)), vk4.a));
        b80 b80Var5 = this.a;
        new jf0(new ry1(b80Var5.I, this.d, b80Var5.p, b80Var5.s));
        e41 e41Var4 = this.w;
        b80 b80Var6 = this.a;
        this.D = new jf0(new li0(e41Var4, b80Var6.q0, this.d, b80Var6.q));
        this.E = new jf0(new ll2(this.q, this.d));
        LinkedHashMap linkedHashMapC2 = defpackage.dk0.c(2);
        cw4 cw4Var5 = this.D;
        if (cw4Var5 == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC2.put("FirebaseAnalyticsAdEventListener", cw4Var5);
        cw4 cw4Var6 = this.E;
        if (cw4Var6 == null) {
            ki4.q("provider");
            return;
        }
        this.F = new jf0(new g8(this.a.t, s82.l(linkedHashMapC2, "BannerRtbVisibilityListener", cw4Var6, linkedHashMapC2)));
        LinkedHashMap linkedHashMapC3 = defpackage.dk0.c(1);
        cw4 cw4Var7 = this.F;
        if (cw4Var7 == null) {
            ki4.q("provider");
            return;
        }
        jf0 jf0Var = new jf0(new w7(this.a.t, s82.l(linkedHashMapC3, "AdVisibilityChangedEventEmitter", cw4Var7, linkedHashMapC3)));
        b80 b80Var7 = this.a;
        this.G = new jf0(new b8(b80Var7.t, jf0Var, b80Var7.A2, this.b, b80Var7.g, b80Var7.p, this.r));
    }

    @Override // defpackage.cy4
    public final io4 f() {
        return (io4) this.C.get();
    }

    public final void a(rh2 rh2Var, Integer num, h1 h1Var, qs qsVar, co2 co2Var, qd2 qd2Var, e91 e91Var, eg2 eg2Var, o6 o6Var, t32 t32Var, View view) {
        this.b = e41.a(view);
        this.c = new jf0(defpackage.cf1.i);
        this.d = e41.a(h1Var);
        this.e = e41.a(qsVar);
        this.f = new u90(e41.a(qd2Var));
        this.g = new u90(e41.a(e91Var));
        this.h = new u90(e41.a(eg2Var));
        this.i = new jf0(new os(this.f, this.g, this.h, new u90(e41.a(o6Var))));
        this.j = vk4.a;
        b80 b80Var = this.a;
        this.k = new li2(this.d, this.e, new mi2(b80Var.p, b80Var.v2, b80Var.g, b80Var.q, b80Var.D, b80Var.I0, b80Var.u0, b80Var.B, b80Var.A));
        this.l = new u90(this.b);
        this.m = e41.a(co2Var);
        this.n = e41.a(num);
        this.o = new jf0(n52.e);
        this.p = e41.a(t32Var);
        this.q = new ad0();
        e41 e41VarA = e41.a(rh2Var);
        this.r = e41VarA;
        this.s = new jf0(new ns(e41VarA));
        int i = qo2.c;
        List listH = defpackage.dk0.h(1);
        List listH2 = defpackage.dk0.h(0);
        cw4 cw4Var = this.s;
        boolean z = po2.c;
        if (!z && cw4Var == null) {
            xw.i("Codegen error? Null provider");
            return;
        }
        listH.add(cw4Var);
        if (!z && defpackage.dk0.d(listH)) {
            xw.i("Codegen error?  Duplicates in the provider list");
        } else if (z || !defpackage.dk0.d(listH2)) {
            this.t = new qo2(listH, listH2);
        } else {
            xw.i("Codegen error?  Duplicates in the provider list");
        }
    }

    @Override // defpackage.cy4
    public final ts4 a() {
        return (a61) this.A.get();
    }
}
