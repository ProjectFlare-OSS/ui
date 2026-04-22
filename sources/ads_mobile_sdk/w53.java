package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import defpackage.lx4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w53 implements hw4 {
    public final cw4 a;

    public w53(cw4 cw4Var) {
        this.a = cw4Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        lx4 lx4Var = (lx4) this.a.get();
        lx4Var.getClass();
        return new s53(lx4Var);
    }
}
