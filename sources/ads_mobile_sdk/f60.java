package ads_mobile_sdk;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import defpackage.cw4;
import defpackage.dk4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f60 {
    public cw4 A;
    public final w50 a;
    public final b60 b;
    public e41 c;
    public e41 d;
    public e41 e;
    public uf0 f;
    public ae0 g;
    public e41 h;
    public pu1 i;
    public xg0 j;
    public w13 k;
    public ua1 l;
    public e41 m;
    public um2 n;
    public ie o;
    public j82 p;
    public ie2 q;
    public q0 r;
    public qo2 s;
    public e41 t;
    public q u;
    public cw4 v;
    public e93 w;
    public qo2 x;
    public n23 y;
    public qo2 z;

    public f60(w50 w50Var, b60 b60Var, Context context, View view, Activity activity, String str, Map map, dk4 dk4Var, rw2 rw2Var) {
        this.a = w50Var;
        this.b = b60Var;
        a(context, view, activity, str, map, dk4Var, rw2Var);
        a();
    }

    public final void a(Context context, View view, Activity activity, String str, Map map, dk4 dk4Var, rw2 rw2Var) {
        this.c = e41.a(rw2Var);
        this.d = str == null ? e41.b : new e41(str);
        e41 e41VarA = e41.a(dk4Var);
        this.e = e41VarA;
        cw4 cw4Var = this.b.c;
        w50 w50Var = this.a;
        e41 e41Var = w50Var.b;
        cw4 cw4Var2 = w50Var.r;
        this.f = new uf0(e41VarA, cw4Var, e41Var, cw4Var2);
        this.g = new ae0(e41VarA, cw4Var, cw4Var2);
        e41 e41VarA2 = e41.a(map);
        this.h = e41VarA2;
        e41 e41Var2 = this.e;
        cw4 cw4Var3 = this.b.c;
        w50 w50Var2 = this.a;
        cw4 cw4Var4 = w50Var2.r;
        this.i = new pu1(e41Var2, cw4Var3, e41VarA2, cw4Var4);
        this.j = new xg0(e41Var2, cw4Var3, w50Var2.j, cw4Var4);
        this.k = new w13(e41Var2, cw4Var3, this.c, e41VarA2, cw4Var4);
        this.l = new ua1(e41Var2, cw4Var3, cw4Var4);
        e41 e41VarA3 = e41.a(context);
        this.m = e41VarA3;
        e41 e41Var3 = this.e;
        cw4 cw4Var5 = this.b.c;
        e41 e41Var4 = this.c;
        e41 e41Var5 = this.h;
        w50 w50Var3 = this.a;
        cw4 cw4Var6 = w50Var3.r;
        this.n = new um2(e41Var3, cw4Var5, e41Var4, e41VarA3, e41Var5, cw4Var6);
        e41 e41Var6 = w50Var3.b;
        e41 e41Var7 = w50Var3.j;
        this.o = new ie(e41Var3, cw4Var5, e41Var5, e41Var6, e41Var4, e41Var7, cw4Var6);
        this.p = new j82(e41Var3, cw4Var5, e41Var6, cw4Var6);
        this.q = new ie2(e41Var3, cw4Var5, e41Var5, e41Var6, cw4Var6);
        this.r = new q0(e41Var3, e41Var5, e41Var7, cw4Var6);
        int i = qo2.c;
        po2 po2Var = new po2(11);
        po2Var.a(this.f);
        po2Var.a(this.g);
        po2Var.a(this.i);
        po2Var.a(this.j);
        po2Var.a(this.k);
        po2Var.a(this.l);
        po2Var.a(this.n);
        po2Var.a(this.o);
        po2Var.a(this.p);
        po2Var.a(this.q);
        po2Var.a(this.r);
        this.s = po2Var.a();
        e41 e41Var8 = view == null ? e41.b : new e41(view);
        this.t = e41Var8;
        this.u = new q(this.e, this.b.c, e41Var8, activity == null ? e41.b : new e41(activity), this.a.r);
        jf0 jf0Var = new jf0(new xs2(this.m));
        this.v = jf0Var;
        this.w = new e93(this.e, this.b.c, jf0Var, this.t, this.a.r);
        po2 po2Var2 = new po2(11);
        po2Var2.a(this.f);
        po2Var2.a(this.g);
        po2Var2.a(this.j);
        po2Var2.a(this.u);
        po2Var2.a(this.w);
        po2Var2.a(this.k);
        po2Var2.a(this.l);
        po2Var2.a(this.n);
        po2Var2.a(this.o);
        po2Var2.a(this.p);
        po2Var2.a(this.q);
        this.x = po2Var2.a();
        this.y = new n23(this.e, this.b.c, this.h, this.v, this.a.r);
        po2 po2Var3 = new po2(12);
        po2Var3.a(this.f);
        po2Var3.a(this.g);
        po2Var3.a(this.j);
        po2Var3.a(this.u);
        po2Var3.a(this.w);
        po2Var3.a(this.k);
        po2Var3.a(this.l);
        po2Var3.a(this.n);
        po2Var3.a(this.o);
        po2Var3.a(this.p);
        po2Var3.a(this.q);
        po2Var3.a(this.y);
        this.z = po2Var3.a();
    }

    public final void a() {
        w50 w50Var = this.a;
        this.A = new jf0(new vs2(w50Var.t, w50Var.A, this.b.c, this.c, this.d, this.e, this.s, this.x, this.z, w50Var.r));
    }
}
