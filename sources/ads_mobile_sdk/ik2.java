package ads_mobile_sdk;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import defpackage.cw4;
import defpackage.iz4;
import defpackage.ky4;
import defpackage.nv4;
import defpackage.sl4;
import defpackage.t72;
import defpackage.zs4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ik2 implements ky4 {
    public final rh2 a;
    public final defpackage.rr b;
    public final eh2 c;
    public final Context d;
    public final x e;
    public final rd0 f;
    public final nv4 g;

    public ik2(rh2 rh2Var, defpackage.rr rrVar, eh2 eh2Var, Context context, x xVar, rd0 rd0Var, cw4 cw4Var) {
        rh2Var.getClass();
        rrVar.getClass();
        eh2Var.getClass();
        context.getClass();
        xVar.getClass();
        rd0Var.getClass();
        cw4Var.getClass();
        this.a = rh2Var;
        this.b = rrVar;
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
        if (this.a == rh2.k) {
            Context context = this.d;
            defpackage.rr rrVar = this.b;
            defpackage.d63 d63VarA = this.c.a();
            rd0 rd0Var = this.f;
            context.getClass();
            rrVar.getClass();
            d63VarA.getClass();
            rd0Var.getClass();
            RtbAdapter rtbAdapter = bl2Var.b;
            String str = h1Var.r;
            Bundle bundleC = defpackage.w22.c(h1Var.c);
            Bundle bundleB = defpackage.w22.b(rrVar, bl2Var.a);
            d63VarA.a(context);
            defpackage.w22.d(h1Var.c, d63VarA);
            rtbAdapter.loadRtbRewardedInterstitialAd(new t72(context, str, bundleC, bundleB), new og1(rd0Var, yy2Var, new zk2(bl2Var)));
            return;
        }
        Context contextB = this.e.b();
        if (contextB == null) {
            contextB = this.d;
        }
        defpackage.rr rrVar2 = this.b;
        defpackage.d63 d63VarA2 = this.c.a();
        rd0 rd0Var2 = this.f;
        contextB.getClass();
        rrVar2.getClass();
        d63VarA2.getClass();
        rd0Var2.getClass();
        RtbAdapter rtbAdapter2 = bl2Var.b;
        String str2 = h1Var.r;
        Bundle bundleC2 = defpackage.w22.c(h1Var.c);
        Bundle bundleB2 = defpackage.w22.b(rrVar2, bl2Var.a);
        d63VarA2.a(contextB);
        defpackage.w22.d(h1Var.c, d63VarA2);
        rtbAdapter2.loadRtbRewardedAd(new t72(contextB, str2, bundleC2, bundleB2), new og1(rd0Var2, yy2Var, new al2(bl2Var)));
    }

    @Override // defpackage.ky4
    public final iz4 a(co2 co2Var, h1 h1Var, bl2 bl2Var) {
        co2Var.getClass();
        h1Var.getClass();
        bl2Var.getClass();
        iz4 iz4Var = (iz4) this.g.get();
        sl4 sl4Var = new sl4(bl2Var, this, 1);
        bb0 bb0Var = (bb0) iz4Var;
        bb0Var.getClass();
        bb0Var.o = sl4Var;
        return bb0Var;
    }

    public static final void a(bl2 bl2Var, ik2 ik2Var) {
        bl2Var.getClass();
        ik2Var.getClass();
        Object objB = ik2Var.e.b();
        if (objB == null) {
            objB = ik2Var.d;
        }
        objB.getClass();
        synchronized (bl2Var) {
            defpackage.um1.w("rewardedAd");
            throw null;
        }
    }
}
