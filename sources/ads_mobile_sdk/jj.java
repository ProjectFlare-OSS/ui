package ads_mobile_sdk;

import android.content.Context;
import android.view.View;
import defpackage.c6;
import defpackage.cw4;
import defpackage.cy4;
import defpackage.ky4;
import defpackage.mi4;
import defpackage.nv4;
import defpackage.px4;
import defpackage.z15;
import defpackage.zs4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jj implements ky4 {
    public final defpackage.rr a;
    public final defpackage.mq b;
    public final eh2 c;
    public final Context d;
    public final x e;
    public final rd0 f;
    public final nv4 g;
    public final z15 h;

    public jj(defpackage.rr rrVar, defpackage.mq mqVar, eh2 eh2Var, Context context, x xVar, rd0 rd0Var, cw4 cw4Var, z15 z15Var) {
        rrVar.getClass();
        mqVar.getClass();
        eh2Var.getClass();
        context.getClass();
        xVar.getClass();
        rd0Var.getClass();
        cw4Var.getClass();
        z15Var.getClass();
        this.a = rrVar;
        this.b = mqVar;
        this.c = eh2Var;
        this.d = context;
        this.e = xVar;
        this.f = rd0Var;
        this.g = cw4Var;
        this.h = z15Var;
    }

    @Override // defpackage.ky4
    public final void a(co2 co2Var, h1 h1Var, zs4 zs4Var, yy2 yy2Var) {
        lw1 lw1Var = (lw1) zs4Var;
        co2Var.getClass();
        h1Var.getClass();
        lw1Var.getClass();
        yy2Var.getClass();
        defpackage.k6 k6VarC = this.b.c();
        if (k6VarC == null) {
            yy2Var.a(new c6(0, "No AdSize available for banner mediation. This may happen when a server-to-server ad response triggers mediation but no AdSize was provided in the signal request."));
            return;
        }
        Context contextB = this.e.b();
        if (contextB == null) {
            contextB = this.d;
        }
        lw1Var.a(contextB, k6VarC, this.a, this.c.a(), h1Var.c, yy2Var, this.f);
    }

    @Override // defpackage.ky4
    public final void a(cy4 cy4Var) {
        wa0 wa0Var = (wa0) cy4Var;
        wa0Var.getClass();
        ((mi4) wa0Var.G.get()).getClass();
    }

    @Override // defpackage.ky4
    public final px4 a(co2 co2Var, h1 h1Var, Object obj) {
        lw1 lw1Var = (lw1) obj;
        co2Var.getClass();
        h1Var.getClass();
        lw1Var.getClass();
        va0 va0Var = (va0) this.g.get();
        View view = lw1Var.b;
        if (view != null) {
            va0Var.getClass();
            va0Var.p = view;
            z15 z15Var = this.h;
            z15Var.getClass();
            va0Var.o = z15Var;
            return va0Var;
        }
        defpackage.um1.w("view");
        throw null;
    }
}
