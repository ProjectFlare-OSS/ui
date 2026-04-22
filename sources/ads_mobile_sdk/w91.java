package ads_mobile_sdk;

import ads_mobile_sdk.w91;
import android.content.Context;
import defpackage.cw4;
import defpackage.jn4;
import defpackage.jo4;
import defpackage.ky4;
import defpackage.nv4;
import defpackage.zs4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w91 implements ky4 {
    public final defpackage.rr a;
    public final eh2 b;
    public final Context c;
    public final x d;
    public final rd0 e;
    public final nv4 f;

    public w91(defpackage.rr rrVar, eh2 eh2Var, Context context, x xVar, rd0 rd0Var, cw4 cw4Var) {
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
        lw1 lw1Var = (lw1) zs4Var;
        co2Var.getClass();
        h1Var.getClass();
        lw1Var.getClass();
        yy2Var.getClass();
        Context contextB = this.d.b();
        if (contextB == null) {
            contextB = this.c;
        }
        lw1Var.a(contextB, this.a, this.b.a(), h1Var.c, yy2Var, this.e);
    }

    @Override // defpackage.ky4
    public final jo4 a(co2 co2Var, h1 h1Var, final lw1 lw1Var) {
        co2Var.getClass();
        h1Var.getClass();
        lw1Var.getClass();
        jo4 jo4Var = (jo4) this.f.get();
        jn4 jn4Var = new jn4() { // from class: tx4
            @Override // defpackage.jn4
            public final void a() {
                w91.a(lw1Var);
            }
        };
        xa0 xa0Var = (xa0) jo4Var;
        xa0Var.getClass();
        xa0Var.o = jn4Var;
        return xa0Var;
    }

    public static final void a(lw1 lw1Var) {
        lw1Var.getClass();
        if (lw1Var.d != null) {
            return;
        }
        defpackage.um1.w("interstitialAd");
        throw null;
    }
}
