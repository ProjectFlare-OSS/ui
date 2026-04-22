package ads_mobile_sdk;

import defpackage.dn4;
import defpackage.q81;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w31 extends defpackage.nt1 implements q81 {
    public static final w31 a = new w31();

    public w31() {
        super(1);
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        np2 np2Var = (np2) obj;
        np2Var.getClass();
        dn4 dn4Var = np2Var.a;
        dn4Var.b();
        hp2 hp2Var = (hp2) dn4Var.b;
        hp2Var.bitField0_ |= 1;
        hp2Var.isInstallReferrerReported_ = true;
        return y44.a;
    }
}
