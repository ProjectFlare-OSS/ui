package ads_mobile_sdk;

import defpackage.a25;
import defpackage.jc2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bj2 extends cm implements defpackage.y5 {
    public static final a25 d;
    public static final /* synthetic */ defpackage.dr1[] e;
    public final oy2 c;

    static {
        jc2 jc2Var = new jc2(bj2.class, "adEventCallback", "getAdEventCallback()Lcom/google/android/libraries/ads/mobile/sdk/rewarded/RewardedAdEventCallback;", 0);
        defpackage.x33.a.getClass();
        e = new defpackage.dr1[]{jc2Var};
        d = new a25();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj2(f91 f91Var) {
        super(f91Var);
        f91Var.getClass();
        this.c = new oy2(new aj2(f91Var), null);
    }

    public final void setAdEventCallback(defpackage.a83 a83Var) {
        this.c.setValue(this, e[0], a83Var);
    }
}
