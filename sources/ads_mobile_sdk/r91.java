package ads_mobile_sdk;

import android.app.Activity;
import defpackage.jc2;
import defpackage.qm1;
import defpackage.ys4;
import defpackage.zq4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r91 extends fk implements defpackage.y5 {
    public static final ys4 d;
    public static final /* synthetic */ defpackage.dr1[] e;
    public final zq4 b;
    public final oy2 c;

    static {
        jc2 jc2Var = new jc2(r91.class, "adEventCallback", "getAdEventCallback()Lcom/google/android/libraries/ads/mobile/sdk/interstitial/InterstitialAdEventCallback;", 0);
        defpackage.x33.a.getClass();
        e = new defpackage.dr1[]{jc2Var};
        d = new ys4();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r91(zq4 zq4Var) {
        super(zq4Var);
        zq4Var.getClass();
        this.b = zq4Var;
        this.c = new oy2(new q91(this), null);
    }

    public final void setAdEventCallback(qm1 qm1Var) {
        this.c.setValue(this, e[0], qm1Var);
    }

    public final void show(Activity activity) {
        activity.getClass();
        this.b.a(activity);
    }
}
