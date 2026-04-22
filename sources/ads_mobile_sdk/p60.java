package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hr4;
import defpackage.js4;
import defpackage.ki4;
import defpackage.yi1;
import defpackage.z15;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p60 {
    public e41 A;
    public e41 B;
    public yj C;
    public cw4 D;
    public final b80 a;
    public e41 b;
    public e41 c;
    public li2 d;
    public e41 e;
    public cw4 f;
    public e41 g;
    public u90 h;
    public cw4 i;
    public e41 j;
    public e41 k;
    public e41 l;
    public e41 m;
    public cw4 n;
    public e41 o;
    public u32 p;
    public uj q;
    public cw4 r;
    public xj s;
    public cw4 t;
    public wj u;
    public ak v;
    public zj w;
    public e41 x;
    public e41 y;
    public e41 z;

    public p60(b80 b80Var, qs qsVar, h1 h1Var, co2 co2Var, Long l, Integer num, defpackage.rr rrVar, rh2 rh2Var, qd2 qd2Var, e91 e91Var, Boolean bool, d01 d01Var, d6 d6Var, z15 z15Var, defpackage.mq mqVar, Boolean bool2, hr4 hr4Var, js4 js4Var) {
        this.a = b80Var;
        a(qsVar, h1Var, co2Var, l, num, rrVar, rh2Var, qd2Var, e91Var, z15Var, mqVar);
        a(bool, d01Var, d6Var, bool2, hr4Var, js4Var);
    }

    public final void a(qs qsVar, h1 h1Var, co2 co2Var, Long l, Integer num, defpackage.rr rrVar, rh2 rh2Var, qd2 qd2Var, e91 e91Var, z15 z15Var, defpackage.mq mqVar) {
        this.b = e41.a(h1Var);
        e41 e41VarA = e41.a(qsVar);
        this.c = e41VarA;
        b80 b80Var = this.a;
        this.d = new li2(this.b, e41VarA, new mi2(b80Var.p, b80Var.v2, b80Var.g, b80Var.q, b80Var.D, b80Var.I0, b80Var.u0, b80Var.B, b80Var.A));
        e41 e41VarA2 = e41.a(rh2Var);
        this.e = e41VarA2;
        b80 b80Var2 = this.a;
        this.f = new jf0(new o40(b80Var2.q, b80Var2.e, b80Var2.p, b80Var2.g, this.d, e41VarA2, b80Var2.H, this.c));
        this.g = e41.a(z15Var);
        this.h = new u90(e41.a(qd2Var));
        this.i = new jf0(new ss(this.h, new u90(e41.a(e91Var))));
        this.j = e41.a(rrVar);
        this.k = e41.a(l);
        this.l = e41.a(num);
        this.m = e41.a(co2Var);
        this.n = new jf0(new rs(this.a.r0));
        e41 e41VarA3 = e41.a(mqVar);
        this.o = e41VarA3;
        e41 e41Var = this.j;
        u32 u32Var = new u32(e41Var);
        this.p = u32Var;
        b80 b80Var3 = this.a;
        this.q = new uj(new jf0(new bj(b80Var3.e, b80Var3.M3, this.f, b80Var3.X, this.g, b80Var3.t, b80Var3.O, b80Var3.z0, this.i, e41Var, this.e, this.k, this.l, this.b, this.c, this.m, this.n, e41VarA3, u32Var)));
        jf0 jf0Var = new jf0(yi1.j);
        this.r = jf0Var;
        e41 e41Var2 = this.j;
        e41 e41Var3 = this.o;
        b80 b80Var4 = this.a;
        this.s = new xj(new jf0(new gj(e41Var2, e41Var3, b80Var4.Q0, b80Var4.e, b80Var4.z, jf0Var, b80Var4.N3, this.g)));
        e41 e41Var4 = this.j;
        e41 e41Var5 = this.o;
        b80 b80Var5 = this.a;
        this.t = new jf0(new ek(e41Var4, e41Var5, b80Var5.Q0, b80Var5.e, b80Var5.z, this.r, b80Var5.N3, this.g));
    }

    public final void a(Boolean bool, d01 d01Var, d6 d6Var, Boolean bool2, hr4 hr4Var, js4 js4Var) {
        this.u = new wj(this.t);
        e41 e41Var = this.j;
        e41 e41Var2 = this.o;
        b80 b80Var = this.a;
        u90 u90Var = new u90(new vj(new jf0(new kj(e41Var, e41Var2, b80Var.Q0, b80Var.e, b80Var.z, this.r, b80Var.N3, this.g))));
        xj xjVar = this.s;
        wj wjVar = this.u;
        b80 b80Var2 = this.a;
        jf0 jf0Var = new jf0(new dz2(xjVar, wjVar, u90Var, b80Var2.v0, this.r, b80Var2.t, this.i, this.j, this.e, this.k, this.l, this.b, this.c, this.m, this.n, this.p));
        this.v = new ak(jf0Var);
        this.w = new zj(new jf0(new sk2(jf0Var, this.i, this.j, this.e, this.k, this.l, this.b, this.c, this.m, this.n, this.p)));
        this.x = e41.a(hr4Var);
        this.y = e41.a(bool);
        this.z = e41.a(bool2);
        this.A = e41.a(js4Var);
        this.B = e41.a(d01Var);
        this.C = new yj(new jf0(new te2(this.x, this.i, this.j, this.e, this.k, this.l, this.b, this.c, this.m, this.n, this.y, this.z, this.o, this.g, this.A, this.B, e41.a(d6Var), this.p)));
        e41 e41Var3 = we1.b;
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(4);
        uj ujVar = this.q;
        if (ujVar != null) {
            linkedHashMapC.put("FirstPartyRendererBanner", ujVar);
            ak akVar = this.v;
            if (akVar != null) {
                linkedHashMapC.put("ThirdPartyRendererBanner", akVar);
                zj zjVar = this.w;
                if (zjVar != null) {
                    linkedHashMapC.put("RtbRendererBanner", zjVar);
                    yj yjVar = this.C;
                    if (yjVar != null) {
                        linkedHashMapC.put("RecursiveRendererBanner", yjVar);
                        this.D = new jf0(new a4(new we1(linkedHashMapC)));
                        return;
                    } else {
                        ki4.q("provider");
                        return;
                    }
                }
                ki4.q("provider");
                return;
            }
            ki4.q("provider");
            return;
        }
        ki4.q("provider");
    }
}
