package ads_mobile_sdk;

import defpackage.q81;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e62 extends defpackage.nt1 implements q81 {
    public final /* synthetic */ p72 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e62(p72 p72Var) {
        super(1);
        this.a = p72Var;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        rh2 rh2Var = (rh2) obj;
        rh2Var.getClass();
        return Boolean.valueOf(rh2Var == rh2.e && this.a.q);
    }
}
