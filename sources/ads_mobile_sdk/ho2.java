package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ho2 extends em2 {
    public final /* synthetic */ io2 b;

    public ho2(io2 io2Var) {
        this.b = io2Var;
    }

    @Override // ads_mobile_sdk.em2
    public final void a() {
        jo2 jo2Var = this.b.a;
        jo2Var.b.a("unlinkToDeath", new Object[0]);
        jo2Var.n.asBinder().unlinkToDeath(jo2Var.k, 0);
        jo2 jo2Var2 = this.b.a;
        jo2Var2.n = null;
        jo2Var2.g = false;
    }
}
