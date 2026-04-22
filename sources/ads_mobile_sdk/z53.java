package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import defpackage.my4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z53 implements hw4 {
    public final cw4 a;

    public z53(cw4 cw4Var) {
        this.a = cw4Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        my4 my4Var = (my4) this.a.get();
        my4Var.getClass();
        return new s53(my4Var);
    }
}
