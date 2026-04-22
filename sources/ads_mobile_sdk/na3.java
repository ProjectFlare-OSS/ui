package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class na3 extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ oa3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na3(oa3 oa3Var) {
        super(0);
        this.a = oa3Var;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        cm0 cm0Var = this.a.e;
        cm0Var.getClass();
        Boolean bool = (Boolean) cm0Var.a("gads:startup_webview_during_initialization:enabled", Boolean.FALSE, vl.b);
        bool.getClass();
        return bool;
    }
}
