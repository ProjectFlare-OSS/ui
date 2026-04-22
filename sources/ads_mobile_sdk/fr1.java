package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.ky4;
import defpackage.nv4;
import defpackage.px4;
import defpackage.zs4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fr1 implements ky4 {
    public final defpackage.rr a;
    public final defpackage.xd2 b;
    public final eh2 c;
    public final Context d;
    public final x e;
    public final rd0 f;
    public final nv4 g;

    public fr1(defpackage.rr rrVar, defpackage.xd2 xd2Var, eh2 eh2Var, Context context, x xVar, rd0 rd0Var, cw4 cw4Var) {
        rrVar.getClass();
        xd2Var.getClass();
        eh2Var.getClass();
        context.getClass();
        xVar.getClass();
        rd0Var.getClass();
        cw4Var.getClass();
        this.a = rrVar;
        this.b = xd2Var;
        this.c = eh2Var;
        this.d = context;
        this.e = xVar;
        this.f = rd0Var;
        this.g = cw4Var;
    }

    @Override // defpackage.ky4
    public final void a(co2 co2Var, h1 h1Var, zs4 zs4Var, yy2 yy2Var) {
        lw1 lw1Var = (lw1) zs4Var;
        co2Var.getClass();
        h1Var.getClass();
        lw1Var.getClass();
        yy2Var.getClass();
        Context contextB = this.e.b();
        if (contextB == null) {
            contextB = this.d;
        }
        lw1Var.a(contextB, this.a, this.b, this.c.a(), h1Var.c, yy2Var, this.f);
    }

    @Override // defpackage.ky4
    public final px4 a(co2 co2Var, h1 h1Var, Object obj) {
        co2Var.getClass();
        h1Var.getClass();
        ((lw1) obj).getClass();
        defpackage.um1.w("nativeAdMapper");
        throw null;
    }
}
