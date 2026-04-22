package ads_mobile_sdk;

import android.content.Context;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import defpackage.cw4;
import defpackage.jo4;
import defpackage.ky4;
import defpackage.nv4;
import defpackage.sl4;
import defpackage.zs4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oa1 implements ky4 {
    public final defpackage.rr a;
    public final eh2 b;
    public final Context c;
    public final x d;
    public final rd0 e;
    public final nv4 f;

    public oa1(defpackage.rr rrVar, eh2 eh2Var, Context context, x xVar, rd0 rd0Var, cw4 cw4Var) {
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
        bl2 bl2Var = (bl2) zs4Var;
        co2Var.getClass();
        h1Var.getClass();
        bl2Var.getClass();
        yy2Var.getClass();
        Context contextB = this.d.b();
        if (contextB == null) {
            contextB = this.c;
        }
        defpackage.rr rrVar = this.a;
        defpackage.d63 d63VarA = this.b.a();
        rd0 rd0Var = this.e;
        contextB.getClass();
        rrVar.getClass();
        d63VarA.getClass();
        rd0Var.getClass();
        RtbAdapter rtbAdapter = bl2Var.b;
        String str = h1Var.r;
        defpackage.w22.c(h1Var.c);
        defpackage.w22.b(rrVar, bl2Var.a);
        d63VarA.a(contextB);
        defpackage.w22.d(h1Var.c, d63VarA);
        str.getClass();
        rtbAdapter.loadRtbInterstitialAd(new defpackage.p72(), new kg1(rd0Var, yy2Var, new wk2(bl2Var)));
    }

    @Override // defpackage.ky4
    public final jo4 a(co2 co2Var, h1 h1Var, bl2 bl2Var) {
        co2Var.getClass();
        h1Var.getClass();
        bl2Var.getClass();
        jo4 jo4Var = (jo4) this.f.get();
        sl4 sl4Var = new sl4(bl2Var, this, 3);
        xa0 xa0Var = (xa0) jo4Var;
        xa0Var.getClass();
        xa0Var.o = sl4Var;
        return xa0Var;
    }

    public static final void a(bl2 bl2Var, oa1 oa1Var) {
        bl2Var.getClass();
        oa1Var.getClass();
        Object objB = oa1Var.d.b();
        if (objB == null) {
            objB = oa1Var.c;
        }
        objB.getClass();
        synchronized (bl2Var) {
            defpackage.um1.w("interstitialAd");
            throw null;
        }
    }
}
