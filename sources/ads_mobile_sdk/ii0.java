package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ii0 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ ki0 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii0(ki0 ki0Var, String str, boolean z, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = ki0Var;
        this.b = str;
        this.c = z;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new ii0(this.a, this.b, this.c, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((ii0) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        pi0 pi0Var = this.a.b;
        String str = this.b;
        boolean z = this.c;
        pi0Var.getClass();
        str.getClass();
        try {
            if (pi0Var.e.getValue() != null) {
                Class.forName(pi0Var.d.D()).getMethod(z ? "beginAdUnitExposure" : "endAdUnitExposure", String.class).invoke(pi0Var.e.getValue(), str);
            }
        } catch (Exception e) {
            ((w23) pi0Var.b).a("FirebaseAnalyticsAdapter.invokeMethod AdUnitExposure", e);
        }
        return y44.a;
    }
}
