package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import defpackage.rj2;
import defpackage.wx4;
import defpackage.ye0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bt implements hw4 {
    public final cw4 a;

    public bt(cw4 cw4Var) {
        this.a = cw4Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        ye0 ye0Var = (ye0) this.a.get();
        ye0Var.getClass();
        return wx4.e(ye0Var.plus(rj2.a()));
    }
}
