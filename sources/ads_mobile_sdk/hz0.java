package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import defpackage.vl4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hz0 implements hw4 {
    public final cw4 a;
    public final cw4 b;

    public hz0(cw4 cw4Var, cw4 cw4Var2) {
        this.a = cw4Var;
        this.b = cw4Var2;
    }

    @Override // defpackage.nv4
    public final Object get() {
        rp rpVar = (rp) this.a.get();
        vl4 vl4Var = (vl4) this.b.get();
        rpVar.getClass();
        vl4Var.getClass();
        return new sx0(vl4Var, rpVar);
    }
}
