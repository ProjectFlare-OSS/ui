package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hp4;
import defpackage.vk4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class x90 implements hp4 {
    public final b80 a;
    public cw4 b;
    public cw4 c;
    public e41 d;
    public e41 e;
    public u90 f;
    public cw4 g;
    public e41 h;
    public cw4 i;

    public x90(b80 b80Var, defpackage.h6 h6Var, defpackage.rr rrVar, rh2 rh2Var, Boolean bool, Boolean bool2) {
        this.a = b80Var;
        a(h6Var, rrVar, rh2Var, bool, bool2);
    }

    public final void a(defpackage.h6 h6Var, defpackage.rr rrVar, rh2 rh2Var, Boolean bool, Boolean bool2) {
        e41 e41Var = vk4.a;
        this.b = new jf0(new pd2(e41Var, e41Var, e41Var));
        this.c = new jf0(new od2(this.a.r0));
        this.d = e41.a(rh2Var);
        this.e = e41.a(bool2);
        this.f = new u90(e41.a(rrVar));
        e41 e41VarA = e41.a(bool);
        b80 b80Var = this.a;
        this.g = new jf0(new e01(b80Var.W0, this.d, this.f, this.c, e41VarA, b80Var.g));
        this.h = e41.a(h6Var);
        jf0 jf0Var = new jf0(new nd2(this.a.q, new jf0(defpackage.sg0.g)));
        b80 b80Var2 = this.a;
        this.i = new jf0(new nb2(b80Var2.x2, b80Var2.q, this.b, b80Var2.p, b80Var2.B, this.c, this.d, b80Var2.G, this.e, this.g, this.h, b80Var2.y2, jf0Var));
    }

    @Override // defpackage.hp4
    public final db2 b() {
        return (mb2) this.i.get();
    }

    @Override // defpackage.hp4
    public final d01 a() {
        return (d01) this.g.get();
    }
}
