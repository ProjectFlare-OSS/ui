package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qm0 extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ tm0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qm0(tm0 tm0Var) {
        super(0);
        this.a = tm0Var;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        ss0 ss0Var = this.a.F;
        if (ss0Var != null) {
            return ss0Var.a;
        }
        defpackage.um1.w("gmaWebViewContainer");
        throw null;
    }
}
