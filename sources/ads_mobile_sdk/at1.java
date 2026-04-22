package ads_mobile_sdk;

import android.content.Context;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import defpackage.cw4;
import defpackage.is3;
import defpackage.ky4;
import defpackage.nv4;
import defpackage.px4;
import defpackage.r72;
import defpackage.zs4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class at1 implements ky4 {
    public final defpackage.rr a;
    public final defpackage.xd2 b;
    public final eh2 c;
    public final Context d;
    public final x e;
    public final rd0 f;
    public final nv4 g;

    public at1(defpackage.rr rrVar, defpackage.xd2 xd2Var, eh2 eh2Var, Context context, x xVar, rd0 rd0Var, cw4 cw4Var) {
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
        bl2 bl2Var = (bl2) zs4Var;
        co2Var.getClass();
        h1Var.getClass();
        bl2Var.getClass();
        yy2Var.getClass();
        Context contextB = this.e.b();
        if (contextB == null) {
            contextB = this.d;
        }
        defpackage.rr rrVar = this.a;
        defpackage.xd2 xd2Var = this.b;
        defpackage.d63 d63VarA = this.c.a();
        rd0 rd0Var = this.f;
        contextB.getClass();
        rrVar.getClass();
        xd2Var.getClass();
        d63VarA.getClass();
        rd0Var.getClass();
        try {
            RtbAdapter rtbAdapter = bl2Var.b;
            String str = h1Var.r;
            defpackage.w22.c(h1Var.c);
            defpackage.w22.b(rrVar, bl2Var.a);
            d63VarA.a(contextB);
            defpackage.w22.d(h1Var.c, d63VarA);
            defpackage.w22.a(xd2Var);
            str.getClass();
            rtbAdapter.loadRtbNativeAdMapper(new r72(), new mg1(rd0Var, yy2Var, new xk2(bl2Var)));
        } catch (IllegalStateException e) {
            if (!is3.G(e.getMessage(), defpackage.t6.ERROR_MESSAGE_METHOD_NOT_FOUND, false)) {
                throw e;
            }
            RtbAdapter rtbAdapter2 = bl2Var.b;
            String str2 = h1Var.r;
            defpackage.w22.c(h1Var.c);
            defpackage.w22.b(rrVar, bl2Var.a);
            d63VarA.a(contextB);
            defpackage.w22.d(h1Var.c, d63VarA);
            defpackage.w22.a(xd2Var);
            str2.getClass();
            rtbAdapter2.loadRtbNativeAd(new r72(), new qg1(rd0Var, yy2Var, new yk2(bl2Var)));
        }
    }

    @Override // defpackage.ky4
    public final px4 a(co2 co2Var, h1 h1Var, Object obj) {
        co2Var.getClass();
        h1Var.getClass();
        ((bl2) obj).getClass();
        defpackage.um1.w("nativeAdMapper");
        throw null;
    }
}
