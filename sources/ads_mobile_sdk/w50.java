package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.ji4;
import defpackage.ow;
import defpackage.q74;
import defpackage.sy4;
import defpackage.zv4;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w50 {
    public cw4 A;
    public cw4 B;
    public cw4 C;
    public cw4 D;
    public final w50 a = this;
    public e41 b;
    public cw4 c;
    public e41 d;
    public cw4 e;
    public cw4 f;
    public cw4 g;
    public cw4 h;
    public cw4 i;
    public e41 j;
    public cw4 k;
    public cw4 l;
    public cw4 m;
    public qo2 n;
    public cw4 o;
    public cw4 p;
    public cw4 q;
    public cw4 r;
    public cw4 s;
    public cw4 t;
    public cw4 u;
    public cw4 v;
    public cw4 w;
    public cw4 x;
    public cw4 y;
    public cw4 z;

    public w50(zv4 zv4Var, sy4 sy4Var, ji4 ji4Var, ExecutorService executorService, Context context, j5 j5Var) {
        a(zv4Var, sy4Var, ji4Var, executorService, context, j5Var);
        b();
    }

    public final void a(zv4 zv4Var, sy4 sy4Var, ji4 ji4Var, ExecutorService executorService, Context context, j5 j5Var) {
        this.b = e41.a(context);
        this.c = new jf0(ow.g);
        e41 e41VarA = e41.a(executorService);
        this.d = e41VarA;
        this.e = new jf0(new r93(this.b, this.c, e41VarA));
        this.f = new jf0(new uu1(this.b, this.d));
        this.g = new jf0(new g83(this.b, this.d));
        e41 e41Var = this.d;
        e41Var.getClass();
        this.h = new jf0(new fd1(new jf0(e41Var), this.c));
        this.i = new jf0(q74.g);
        e41 e41VarA2 = e41.a(j5Var);
        this.j = e41VarA2;
        this.k = new jf0(new pm2(this.h, this.i, e41VarA2));
        jf0 jf0Var = new jf0(new nv0(this.d, this.j));
        this.l = jf0Var;
        this.m = new jf0(new ge1(this.b, this.k, this.d, jf0Var, this.j));
        int i = qo2.c;
        po2 po2Var = new po2(4);
        po2Var.a(this.e);
        po2Var.a(this.f);
        po2Var.a(this.g);
        po2Var.a(this.m);
        this.n = po2Var.a();
        this.o = new jf0(new v4(zv4Var, new t50(this)));
        this.p = new jf0(new z4(sy4Var, new u50(this)));
        this.q = new jf0(new b5(ji4Var, new v50(this)));
        jf0 jf0Var2 = new jf0(new o33(this.c, this.m));
        this.r = jf0Var2;
        this.s = new jf0(new fv2(this.j, new jf0(new cv2(this.o, this.p, this.q, this.j, this.d, jf0Var2)), this.m, this.d, this.r));
        jf0 jf0Var3 = new jf0(new e5(this.d));
        this.t = jf0Var3;
        this.u = new jf0(new ke(this.b, this.r, this.j, jf0Var3));
    }

    public final void b() {
        this.v = new jf0(new eo0(this.b, this.r, this.t, this.j));
        int i = qo2.c;
        po2 po2Var = new po2(3);
        po2Var.a(this.s);
        po2Var.a(this.u);
        po2Var.a(this.v);
        this.w = new jf0(new pz0(this.n, po2Var.a(), this.d, this.r));
        this.x = new jf0(defpackage.rx.h);
        this.y = new jf0(new y13(this.c));
        po2 po2Var2 = new po2(7);
        po2Var2.a(this.x);
        po2Var2.a(this.e);
        po2Var2.a(this.f);
        po2Var2.a(this.y);
        po2Var2.a(this.g);
        po2Var2.a(this.u);
        po2Var2.a(this.v);
        this.z = new jf0(new uw2(this.x, po2Var2.a()));
        jf0 jf0Var = new jf0(new b(this.r));
        this.A = jf0Var;
        this.B = new jf0(new g5(this.w, this.s, this.z, this.r, this.k, new jf0(new kh1(this.b, this.r, jf0Var, this.j)), this.j));
        this.C = new jf0(new d5(this.b));
        this.D = new jf0(new kx2(this.d));
    }

    public final f5 a() {
        return (f5) this.B.get();
    }
}
