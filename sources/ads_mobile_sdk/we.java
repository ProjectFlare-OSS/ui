package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.k72;
import defpackage.ky4;
import defpackage.nv4;
import defpackage.sl4;
import defpackage.zl4;
import defpackage.zs4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class we implements ky4 {
    public final defpackage.rr a;
    public final eh2 b;
    public final Context c;
    public final x d;
    public final rd0 e;
    public final nv4 f;

    public we(defpackage.rr rrVar, eh2 eh2Var, Context context, x xVar, rd0 rd0Var, cw4 cw4Var) {
        rrVar.getClass();
        eh2Var.getClass();
        context.getClass();
        xVar.getClass();
        rd0Var.getClass();
        cw4Var.getClass();
        this.a = rrVar;
        this.b = eh2Var;
        this.c = context;
        this.d = xVar;
        this.e = rd0Var;
        this.f = cw4Var;
    }

    @Override // defpackage.ky4
    public final void a(co2 co2Var, h1 h1Var, zs4 zs4Var, yy2 yy2Var) {
        ag1 ag1Var = (ag1) zs4Var;
        co2Var.getClass();
        h1Var.getClass();
        ag1Var.getClass();
        yy2Var.getClass();
        Context contextB = this.d.b();
        if (contextB == null) {
            contextB = this.c;
        }
        defpackage.rr rrVar = this.a;
        defpackage.d63 d63VarA = this.b.a();
        defpackage.fq1 fq1Var = h1Var.c;
        rd0 rd0Var = this.e;
        contextB.getClass();
        rrVar.getClass();
        d63VarA.getClass();
        fq1Var.getClass();
        rd0Var.getClass();
        defpackage.t6 t6Var = ag1Var.a;
        defpackage.w22.c(fq1Var);
        defpackage.w22.b(rrVar, ag1Var.a);
        d63VarA.a(contextB);
        defpackage.w22.d(fq1Var, d63VarA);
        t6Var.loadAppOpenAd(new k72(), new gg1(rd0Var, yy2Var, new tf1(ag1Var)));
    }

    @Override // defpackage.ky4
    public final zl4 a(co2 co2Var, h1 h1Var, ag1 ag1Var) {
        co2Var.getClass();
        h1Var.getClass();
        ag1Var.getClass();
        zl4 zl4Var = (zl4) this.f.get();
        sl4 sl4Var = new sl4(ag1Var, this, 5);
        ta0 ta0Var = (ta0) zl4Var;
        ta0Var.getClass();
        ta0Var.o = sl4Var;
        return ta0Var;
    }

    public static final void a(ag1 ag1Var, we weVar) {
        ag1Var.getClass();
        weVar.getClass();
        Object objB = weVar.d.b();
        if (objB == null) {
            objB = weVar.c;
        }
        objB.getClass();
        defpackage.um1.w("appOpenAd");
        throw null;
    }
}
