package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m82 implements hw4 {
    public final cw4 a;

    public m82(k12 k12Var) {
        this.a = k12Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        j12 j12Var = (j12) this.a.get();
        j12Var.getClass();
        return new x11(j12Var);
    }
}
