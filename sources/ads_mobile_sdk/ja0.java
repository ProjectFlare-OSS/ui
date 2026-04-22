package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.sn4;
import defpackage.ud2;
import defpackage.vk4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ja0 implements sn4 {
    public final b80 a;
    public e41 b;
    public cw4 c;
    public cw4 d;
    public e41 e;
    public e41 f;
    public u90 g;
    public cw4 h;
    public e41 i;
    public cw4 j;

    public ja0(b80 b80Var, defpackage.rr rrVar, rh2 rh2Var, Boolean bool, Boolean bool2, ud2 ud2Var, Integer num) {
        this.a = b80Var;
        a(rrVar, rh2Var, bool, bool2, ud2Var, num);
    }

    public final void a(defpackage.rr rrVar, rh2 rh2Var, Boolean bool, Boolean bool2, ud2 ud2Var, Integer num) {
        this.b = e41.a(ud2Var);
        e41 e41Var = vk4.a;
        this.c = new jf0(new pd2(e41Var, e41Var, e41Var));
        this.d = new jf0(new od2(this.a.r0));
        this.e = e41.a(rh2Var);
        this.f = e41.a(bool2);
        this.g = new u90(e41.a(rrVar));
        e41 e41VarA = e41.a(bool);
        b80 b80Var = this.a;
        this.h = new jf0(new e01(b80Var.W0, this.e, this.g, this.d, e41VarA, b80Var.g));
        this.i = e41.a(num);
        jf0 jf0Var = new jf0(new nd2(this.a.q, new jf0(defpackage.sg0.g)));
        b80 b80Var2 = this.a;
        this.j = new jf0(new cd2(b80Var2.x2, b80Var2.q, this.b, this.c, b80Var2.p, b80Var2.B, this.d, this.e, b80Var2.G, this.f, this.h, b80Var2.C2, this.i, jf0Var));
    }

    @Override // defpackage.hp4
    public final db2 b() {
        return (db2) this.j.get();
    }

    @Override // defpackage.hp4
    public final d01 a() {
        return (d01) this.h.get();
    }
}
