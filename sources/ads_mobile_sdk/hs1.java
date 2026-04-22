package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hs1 implements hw4 {
    public final cw4 a;
    public final cw4 b;

    public hs1(e41 e41Var, cw4 cw4Var) {
        this.a = e41Var;
        this.b = cw4Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        h1 h1Var = (h1) this.a.get();
        sn2 sn2Var = (sn2) this.b.get();
        h1Var.getClass();
        sn2Var.getClass();
        return new bs1(sn2Var);
    }
}
