package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hp4;
import defpackage.vk4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class aa0 implements hp4 {
    public final b80 a;
    public cw4 b;
    public e41 c;
    public cw4 d;
    public cw4 e;
    public e41 f;
    public e41 g;
    public u90 h;
    public cw4 i;
    public cw4 j;
    public cw4 k;

    public aa0(b80 b80Var, defpackage.rr rrVar, rh2 rh2Var, Boolean bool, Boolean bool2, defpackage.lq lqVar) {
        this.a = b80Var;
        a(rrVar, rh2Var, bool, bool2, lqVar);
    }

    public final void a(defpackage.rr rrVar, rh2 rh2Var, Boolean bool, Boolean bool2, defpackage.lq lqVar) {
        b80 b80Var = this.a;
        this.b = new jf0(new yf2(b80Var.q, b80Var.g, b80Var.p));
        this.c = e41.a(lqVar);
        e41 e41Var = vk4.a;
        this.d = new jf0(new pd2(e41Var, e41Var, e41Var));
        this.e = new jf0(new od2(this.a.r0));
        this.f = e41.a(rh2Var);
        this.g = e41.a(bool2);
        this.h = new u90(e41.a(rrVar));
        e41 e41VarA = e41.a(bool);
        b80 b80Var2 = this.a;
        this.i = new jf0(new e01(b80Var2.W0, this.f, this.h, this.e, e41VarA, b80Var2.g));
        jf0 jf0Var = new jf0(defpackage.sg0.g);
        this.j = jf0Var;
        jf0 jf0Var2 = new jf0(new nd2(this.a.q, jf0Var));
        b80 b80Var3 = this.a;
        this.k = new jf0(new hc2(b80Var3.e, b80Var3.s, b80Var3.w2, b80Var3.x2, b80Var3.q, b80Var3.z2, this.b, b80Var3.A2, this.c, this.d, b80Var3.p, b80Var3.B, this.e, this.f, b80Var3.G, this.g, this.i, jf0Var2));
    }

    @Override // defpackage.hp4
    public final db2 b() {
        return (gc2) this.k.get();
    }

    @Override // defpackage.hp4
    public final d01 a() {
        return (d01) this.i.get();
    }
}
