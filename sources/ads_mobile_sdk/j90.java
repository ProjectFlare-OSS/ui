package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.ki4;
import defpackage.ni4;
import defpackage.yi1;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j90 {
    public final b80 a;
    public cw4 b;
    public e41 c;
    public e41 d;
    public u90 e;
    public cw4 f;
    public e41 g;
    public li2 h;
    public e41 i;
    public cw4 j;
    public e41 k;
    public e41 l;
    public e41 m;
    public u32 n;
    public fa1 o;
    public cw4 p;
    public ia1 q;
    public ha1 r;
    public cw4 s;
    public la1 t;
    public ka1 u;
    public e41 v;
    public e41 w;
    public e41 x;
    public ja1 y;
    public cw4 z;

    public j90(b80 b80Var, qs qsVar, h1 h1Var, co2 co2Var, Long l, Integer num, defpackage.rr rrVar, rh2 rh2Var, qd2 qd2Var, e91 e91Var, Boolean bool, d01 d01Var, d6 d6Var, ni4 ni4Var) {
        this.a = b80Var;
        a(qsVar, h1Var, co2Var, l, num, rrVar, rh2Var, qd2Var, e91Var);
        a(bool, d01Var, d6Var, ni4Var);
    }

    public final void a(qs qsVar, h1 h1Var, co2 co2Var, Long l, Integer num, defpackage.rr rrVar, rh2 rh2Var, qd2 qd2Var, e91 e91Var) {
        this.b = new jf0(new rs(this.a.r0));
        this.c = e41.a(h1Var);
        this.d = e41.a(co2Var);
        this.e = new u90(e41.a(qd2Var));
        this.f = new jf0(new ss(this.e, new u90(e41.a(e91Var))));
        e41 e41VarA = e41.a(qsVar);
        this.g = e41VarA;
        b80 b80Var = this.a;
        this.h = new li2(this.c, e41VarA, new mi2(b80Var.p, b80Var.v2, b80Var.g, b80Var.q, b80Var.D, b80Var.I0, b80Var.u0, b80Var.B, b80Var.A));
        e41 e41VarA2 = e41.a(rh2Var);
        this.i = e41VarA2;
        b80 b80Var2 = this.a;
        this.j = new jf0(new o40(b80Var2.q, b80Var2.e, b80Var2.p, b80Var2.g, this.h, e41VarA2, b80Var2.H, this.g));
        this.k = e41.a(rrVar);
        this.l = e41.a(l);
        e41 e41VarA3 = e41.a(num);
        this.m = e41VarA3;
        e41 e41Var = this.k;
        u32 u32Var = new u32(e41Var);
        this.n = u32Var;
        cw4 cw4Var = this.b;
        e41 e41Var2 = this.c;
        e41 e41Var3 = this.d;
        cw4 cw4Var2 = this.f;
        b80 b80Var3 = this.a;
        this.o = new fa1(new jf0(new t91(cw4Var, e41Var2, e41Var3, cw4Var2, b80Var3.O3, this.j, b80Var3.X, this.g, e41Var, this.l, e41VarA3, this.i, b80Var3.t, b80Var3.z0, b80Var3.O, u32Var)));
        jf0 jf0Var = new jf0(yi1.j);
        this.p = jf0Var;
        e41 e41Var4 = this.k;
        b80 b80Var4 = this.a;
        this.q = new ia1(new jf0(new v91(e41Var4, b80Var4.Q0, b80Var4.e, b80Var4.z, jf0Var, b80Var4.P3)));
        e41 e41Var5 = this.k;
        b80 b80Var5 = this.a;
        this.r = new ha1(new jf0(new pa1(e41Var5, b80Var5.Q0, b80Var5.e, b80Var5.z, this.p, b80Var5.P3)));
        e41 e41Var6 = this.k;
        b80 b80Var6 = this.a;
        this.s = new jf0(new x91(e41Var6, b80Var6.Q0, b80Var6.e, b80Var6.z, this.p, b80Var6.P3));
    }

    public final void a(Boolean bool, d01 d01Var, d6 d6Var, ni4 ni4Var) {
        u90 u90Var = new u90(new ga1(this.s));
        ia1 ia1Var = this.q;
        ha1 ha1Var = this.r;
        b80 b80Var = this.a;
        jf0 jf0Var = new jf0(new dz2(ia1Var, ha1Var, u90Var, b80Var.v0, this.p, b80Var.t, this.f, this.k, this.i, this.l, this.m, this.c, this.g, this.d, this.b, this.n));
        this.t = new la1(jf0Var);
        this.u = new ka1(new jf0(new sk2(jf0Var, this.f, this.k, this.i, this.l, this.m, this.c, this.g, this.d, this.b, this.n)));
        this.v = e41.a(ni4Var);
        this.w = e41.a(bool);
        this.x = e41.a(d01Var);
        this.y = new ja1(new jf0(new we2(this.v, this.f, this.k, this.i, this.l, this.m, this.c, this.g, this.d, this.b, this.w, this.x, e41.a(d6Var), this.n)));
        e41 e41Var = we1.b;
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(4);
        fa1 fa1Var = this.o;
        if (fa1Var != null) {
            linkedHashMapC.put("FirstPartyRenderer", fa1Var);
            la1 la1Var = this.t;
            if (la1Var != null) {
                linkedHashMapC.put("ThirdPartyRenderer", la1Var);
                ka1 ka1Var = this.u;
                if (ka1Var != null) {
                    linkedHashMapC.put("RtbRendererInterstitial", ka1Var);
                    ja1 ja1Var = this.y;
                    if (ja1Var != null) {
                        linkedHashMapC.put("RecursiveRenderer", ja1Var);
                        this.z = new jf0(new a4(new we1(linkedHashMapC)));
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
