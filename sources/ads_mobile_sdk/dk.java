package ads_mobile_sdk;

import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import defpackage.c6;
import defpackage.cw4;
import defpackage.cy4;
import defpackage.ky4;
import defpackage.l6;
import defpackage.l72;
import defpackage.mi4;
import defpackage.nv4;
import defpackage.px4;
import defpackage.z15;
import defpackage.zs4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dk implements ky4 {
    public final defpackage.rr a;
    public final defpackage.mq b;
    public final eh2 c;
    public final Context d;
    public final x e;
    public final rd0 f;
    public final nv4 g;
    public final z15 h;

    public dk(defpackage.rr rrVar, defpackage.mq mqVar, eh2 eh2Var, Context context, x xVar, rd0 rd0Var, cw4 cw4Var, z15 z15Var) {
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
        bl2 bl2Var = (bl2) zs4Var;
        co2Var.getClass();
        h1Var.getClass();
        bl2Var.getClass();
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
        defpackage.rr rrVar = this.a;
        defpackage.d63 d63VarA = this.c.a();
        rd0 rd0Var = this.f;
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
        int i = k6VarC.a;
        int i2 = k6VarC.b;
        String str2 = k6VarC.f;
        boolean z = k6VarC.c;
        boolean z2 = k6VarC.d;
        str2.getClass();
        new l6(i, i2, str2, z, z2);
        str.getClass();
        rtbAdapter.loadRtbBannerAd(new l72(), new ig1(rd0Var, yy2Var, new vk2(bl2Var)));
    }

    @Override // defpackage.ky4
    public final void a(cy4 cy4Var) {
        wa0 wa0Var = (wa0) cy4Var;
        wa0Var.getClass();
        ((mi4) wa0Var.G.get()).getClass();
    }

    @Override // defpackage.ky4
    public final px4 a(co2 co2Var, h1 h1Var, Object obj) {
        bl2 bl2Var = (bl2) obj;
        co2Var.getClass();
        h1Var.getClass();
        bl2Var.getClass();
        va0 va0Var = (va0) this.g.get();
        View view = bl2Var.c;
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
