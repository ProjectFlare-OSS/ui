package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.cy4;
import defpackage.io4;
import defpackage.jn4;
import defpackage.ki4;
import defpackage.n52;
import defpackage.n95;
import defpackage.s82;
import defpackage.ts4;
import defpackage.vk4;
import defpackage.xw;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cb0 implements cy4 {
    public cw4 A;
    public cw4 B;
    public cw4 C;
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
    public cw4 s;
    public cw4 t;
    public cw4 u;
    public cw4 v;
    public vs w;
    public us x;
    public cw4 y;
    public cw4 z;

    public cb0(b80 b80Var, defpackage.rr rrVar, rh2 rh2Var, Integer num, h1 h1Var, qs qsVar, co2 co2Var, qd2 qd2Var, e91 e91Var, eg2 eg2Var, o6 o6Var, t32 t32Var, jn4 jn4Var) {
        this.a = b80Var;
        a(rh2Var, num, h1Var, qsVar, co2Var, qd2Var, e91Var, eg2Var, o6Var, t32Var);
        a(rrVar, jn4Var);
    }

    public final void a(defpackage.rr rrVar, jn4 jn4Var) {
        b80 b80Var = this.a;
        this.t = new jf0(new qd0(b80Var.q, b80Var.p, this.h, b80Var.B));
        this.u = new jf0(new g7(this.a.P2, e41.a(rrVar)));
        e41 e41Var = this.c;
        b80 b80Var2 = this.a;
        this.v = new jf0(new z32(e41Var, b80Var2.f4, b80Var2.p));
        e41 e41Var2 = we1.b;
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(4);
        cw4 cw4Var = this.s;
        if (cw4Var == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("TrackingPingMonitorAsAdEventListener", cw4Var);
        cw4 cw4Var2 = this.t;
        if (cw4Var2 == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("DelegatingAdEventListener", cw4Var2);
        cw4 cw4Var3 = this.u;
        if (cw4Var3 == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC.put("AdStatsTrackerListener", cw4Var3);
        cw4 cw4Var4 = this.v;
        if (cw4Var4 == null) {
            ki4.q("provider");
            return;
        }
        ad0.a(this.p, new jf0(new f2(this.a.q, s82.l(linkedHashMapC, "PlayPrewarmListener", cw4Var4, linkedHashMapC), this.c)));
        this.w = new vs(this.s);
        this.x = new us(this.t);
        LinkedHashMap linkedHashMapC2 = defpackage.dk0.c(2);
        vs vsVar = this.w;
        if (vsVar == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC2.put("trackingPingMonitorAsRewardedEventListener", vsVar);
        us usVar = this.x;
        if (usVar == null) {
            ki4.q("provider");
            return;
        }
        linkedHashMapC2.put("provideDelegatingAdEventListenerAsRewardedEventListener", usVar);
        this.y = new jf0(new kj2(this.a.q, new we1(linkedHashMapC2)));
        this.z = new jf0(new b03(this.a.q, this.c, this.p, this.y, new jf0(new g13(this.a.q, we1.b)), vk4.a));
        this.A = new jf0(new g03(this.a.q, this.p, this.z, e41.a(jn4Var)));
        this.B = new jf0(n95.i);
        b80 b80Var3 = this.a;
        this.C = new jf0(new i91(this.b, this.c, this.d, this.h, this.i, this.p, this.t, this.A, this.n, this.B, this.a.t1, new jf0(new am2(b80Var3.v, this.c, b80Var3.M, b80Var3.D, this.q, b80Var3.p)), this.o));
        b80 b80Var4 = this.a;
        new jf0(new ry1(b80Var4.I, this.c, b80Var4.p, b80Var4.s));
    }

    @Override // defpackage.cy4
    public final io4 f() {
        return (io4) this.z.get();
    }

    @Override // defpackage.cy4
    public final ts4 a() {
        return (f91) this.C.get();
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
        int i = qo2.c;
        List listH = defpackage.dk0.h(1);
        List listH2 = defpackage.dk0.h(0);
        cw4 cw4Var = this.r;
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
        this.s = new jf0(new g43(b80Var2.B, b80Var2.A3, b80Var2.N, this.j, this.k, this.l, this.c, this.h, this.m, b80Var2.g, this.n, b80Var2.e4, this.o, this.p, b80Var2.E2, qo2Var, b80Var2.p));
    }
}
