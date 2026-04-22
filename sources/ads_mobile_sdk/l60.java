package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.ki4;
import defpackage.vk4;
import defpackage.xy4;
import defpackage.yi1;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class l60 {
    public final b80 a;
    public e41 b;
    public e41 c;
    public li2 d;
    public e41 e;
    public cw4 f;
    public u90 g;
    public cw4 h;
    public e41 i;
    public e41 j;
    public e41 k;
    public e41 l;
    public cw4 m;
    public u32 n;
    public ef o;
    public cw4 p;
    public gf q;
    public ff r;
    public e41 s;
    public jf t;
    public Cif u;
    public e41 v;
    public e41 w;
    public e41 x;
    public hf y;
    public cw4 z;

    public l60(b80 b80Var, qs qsVar, h1 h1Var, co2 co2Var, Long l, Integer num, defpackage.rr rrVar, rh2 rh2Var, qd2 qd2Var, e91 e91Var, Boolean bool, d01 d01Var, d6 d6Var, xy4 xy4Var) {
        this.a = b80Var;
        a(qsVar, h1Var, co2Var, l, num, rrVar, rh2Var, qd2Var, e91Var);
        a(bool, d01Var, d6Var, xy4Var);
    }

    public final void a(qs qsVar, h1 h1Var, co2 co2Var, Long l, Integer num, defpackage.rr rrVar, rh2 rh2Var, qd2 qd2Var, e91 e91Var) {
        this.b = e41.a(h1Var);
        e41 e41VarA = e41.a(qsVar);
        this.c = e41VarA;
        b80 b80Var = this.a;
        this.d = new li2(this.b, e41VarA, new mi2(b80Var.p, b80Var.v2, b80Var.g, b80Var.q, b80Var.D, b80Var.I0, b80Var.u0, b80Var.B, b80Var.A));
        e41 e41VarA2 = e41.a(rh2Var);
        this.e = e41VarA2;
        b80 b80Var2 = this.a;
        this.f = new jf0(new o40(b80Var2.q, b80Var2.e, b80Var2.p, b80Var2.g, this.d, e41VarA2, b80Var2.H, this.c));
        this.g = new u90(e41.a(qd2Var));
        this.h = new jf0(new ss(this.g, new u90(e41.a(e91Var))));
        this.i = e41.a(rrVar);
        this.j = e41.a(l);
        this.k = e41.a(num);
        this.l = e41.a(co2Var);
        jf0 jf0Var = new jf0(new rs(this.a.r0));
        this.m = jf0Var;
        e41 e41Var = this.i;
        u32 u32Var = new u32(e41Var);
        this.n = u32Var;
        b80 b80Var3 = this.a;
        this.o = new ef(new jf0(new ve(b80Var3.b4, this.f, b80Var3.X, b80Var3.t, b80Var3.z0, this.h, e41Var, this.e, this.j, this.k, this.b, this.c, this.l, jf0Var, b80Var3.O, u32Var)));
        jf0 jf0Var2 = new jf0(yi1.j);
        this.p = jf0Var2;
        e41 e41Var2 = this.i;
        b80 b80Var4 = this.a;
        this.q = new gf(new jf0(new xe(e41Var2, b80Var4.Q0, b80Var4.e, b80Var4.z, jf0Var2, b80Var4.c4)));
        e41 e41Var3 = this.i;
        b80 b80Var5 = this.a;
        this.r = new ff(new jf0(new nf(e41Var3, b80Var5.Q0, b80Var5.e, b80Var5.z, this.p, b80Var5.c4)));
        this.s = vk4.a;
    }

    public final void a(Boolean bool, d01 d01Var, d6 d6Var, xy4 xy4Var) {
        gf gfVar = this.q;
        ff ffVar = this.r;
        e41 e41Var = this.s;
        b80 b80Var = this.a;
        jf0 jf0Var = new jf0(new dz2(gfVar, ffVar, e41Var, b80Var.v0, this.p, b80Var.t, this.h, this.i, this.e, this.j, this.k, this.b, this.c, this.l, this.m, this.n));
        this.t = new jf(jf0Var);
        this.u = new Cif(new jf0(new sk2(jf0Var, this.h, this.i, this.e, this.j, this.k, this.b, this.c, this.l, this.m, this.n)));
        this.v = e41.a(xy4Var);
        this.w = e41.a(bool);
        this.x = e41.a(d01Var);
        this.y = new hf(new jf0(new pe2(this.v, this.h, this.i, this.e, this.j, this.k, this.b, this.c, this.l, this.m, this.w, this.x, e41.a(d6Var), this.n)));
        e41 e41Var2 = we1.b;
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(4);
        ef efVar = this.o;
        if (efVar != null) {
            linkedHashMapC.put("FirstPartyRendererAppOpenInterstitial", efVar);
            jf jfVar = this.t;
            if (jfVar != null) {
                linkedHashMapC.put("ThirdPartyRendererAppOpenInterstitial", jfVar);
                Cif cif = this.u;
                if (cif != null) {
                    linkedHashMapC.put("RtbRendererAppOpenInterstitial", cif);
                    hf hfVar = this.y;
                    if (hfVar != null) {
                        linkedHashMapC.put("RecursiveRendererAppOpenInterstitial", hfVar);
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
