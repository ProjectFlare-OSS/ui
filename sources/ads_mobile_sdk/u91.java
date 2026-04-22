package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.jo4;
import defpackage.ky4;
import defpackage.nv4;
import defpackage.sl4;
import defpackage.zs4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u91 implements ky4 {
    public final defpackage.rr a;
    public final eh2 b;
    public final Context c;
    public final x d;
    public final rd0 e;
    public final nv4 f;

    public u91(defpackage.rr rrVar, eh2 eh2Var, Context context, x xVar, rd0 rd0Var, cw4 cw4Var) {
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
        t6Var.loadInterstitialAd(new defpackage.p72(), new kg1(rd0Var, yy2Var, new vf1(ag1Var)));
    }

    @Override // defpackage.ky4
    public final jo4 a(co2 co2Var, h1 h1Var, ag1 ag1Var) {
        co2Var.getClass();
        h1Var.getClass();
        ag1Var.getClass();
        jo4 jo4Var = (jo4) this.f.get();
        sl4 sl4Var = new sl4(ag1Var, this, 4);
        xa0 xa0Var = (xa0) jo4Var;
        xa0Var.getClass();
        xa0Var.o = sl4Var;
        return xa0Var;
    }

    public static final void a(ag1 ag1Var, u91 u91Var) {
        ag1Var.getClass();
        u91Var.getClass();
        Object objB = u91Var.d.b();
        if (objB == null) {
            objB = u91Var.c;
        }
        objB.getClass();
        defpackage.um1.w("interstitialAd");
        throw null;
    }
}
