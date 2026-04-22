package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ov0 extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ pv0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov0(pv0 pv0Var) {
        super(0);
        this.a = pv0Var;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        cm0 cm0Var = this.a.a;
        cm0Var.getClass();
        return Boolean.valueOf(((Boolean) cm0Var.a("gads:use_cronet_for_http_client:enabled", Boolean.FALSE, vl.b)).booleanValue() || this.a.d.a.getBoolean("force_use_cronet"));
    }
}
