package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.js4;
import defpackage.ki4;
import defpackage.nr4;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class l90 {
    public final b80 a;
    public e41 b;
    public u90 c;
    public cw4 d;
    public e41 e;
    public e41 f;
    public e41 g;
    public e41 h;
    public e41 i;
    public e41 j;
    public e41 k;
    public cw4 l;
    public e41 m;
    public e41 n;
    public e41 o;
    public e41 p;
    public e41 q;
    public e41 r;
    public vs1 s;
    public we1 t;
    public cw4 u;

    public l90(b80 b80Var, qs qsVar, h1 h1Var, co2 co2Var, Long l, Integer num, defpackage.rr rrVar, rh2 rh2Var, qd2 qd2Var, e91 e91Var, Boolean bool, d01 d01Var, d6 d6Var, Integer num2, defpackage.xd2 xd2Var, Boolean bool2, js4 js4Var, nr4 nr4Var) {
        this.a = b80Var;
        a(qsVar, h1Var, co2Var, l, num, rrVar, rh2Var, qd2Var, e91Var, bool, d01Var, d6Var, num2, xd2Var, bool2, js4Var, nr4Var);
        a();
    }

    public final void a(qs qsVar, h1 h1Var, co2 co2Var, Long l, Integer num, defpackage.rr rrVar, rh2 rh2Var, qd2 qd2Var, e91 e91Var, Boolean bool, d01 d01Var, d6 d6Var, Integer num2, defpackage.xd2 xd2Var, Boolean bool2, js4 js4Var, nr4 nr4Var) {
        this.b = e41.a(nr4Var);
        this.c = new u90(e41.a(qd2Var));
        this.d = new jf0(new ss(this.c, new u90(e41.a(e91Var))));
        this.e = e41.a(rrVar);
        this.f = e41.a(rh2Var);
        this.g = e41.a(l);
        this.h = e41.a(num);
        this.i = e41.a(h1Var);
        this.j = e41.a(qsVar);
        this.k = e41.a(co2Var);
        this.l = new jf0(new rs(this.a.r0));
        this.m = e41.a(bool);
        this.n = e41.a(d01Var);
        this.o = e41.a(xd2Var);
        this.p = e41.a(num2);
        this.q = e41.a(bool2);
        this.r = e41.a(js4Var);
        e41 e41VarA = e41.a(d6Var);
        e41 e41Var = this.e;
        this.s = new vs1(new jf0(new ze2(this.b, this.d, e41Var, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, e41VarA, new u32(e41Var))));
        e41 e41Var2 = we1.b;
        LinkedHashMap linkedHashMapC = defpackage.dk0.c(1);
        vs1 vs1Var = this.s;
        if (vs1Var == null) {
            ki4.q("provider");
        } else {
            linkedHashMapC.put("RecursiveRendererNative", vs1Var);
            this.t = new we1(linkedHashMapC);
        }
    }

    public final void a() {
        this.u = new jf0(new a4(this.t));
    }
}
