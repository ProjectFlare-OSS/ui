package ads_mobile_sdk;

import defpackage.ol3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qr2 extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ cm0 a;
    public final /* synthetic */ ol3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qr2(cm0 cm0Var, ol3 ol3Var) {
        super(0);
        this.a = cm0Var;
        this.b = ol3Var;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        return Boolean.valueOf(this.a.H().contains(String.valueOf(this.b.k.getNumber())));
    }
}
