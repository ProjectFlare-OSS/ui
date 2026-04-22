package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import defpackage.ki4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ad0 implements hw4 {
    public cw4 a;

    public static void a(cw4 cw4Var, cw4 cw4Var2) {
        ad0 ad0Var = (ad0) cw4Var;
        if (ad0Var.a == null) {
            ad0Var.a = cw4Var2;
        } else {
            ki4.i();
        }
    }

    @Override // defpackage.nv4
    public final Object get() {
        cw4 cw4Var = this.a;
        if (cw4Var != null) {
            return cw4Var.get();
        }
        ki4.i();
        return null;
    }
}
