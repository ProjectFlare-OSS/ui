package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g7 implements hw4 {
    public final cw4 a;
    public final cw4 b;

    public g7(cw4 cw4Var, e41 e41Var) {
        this.a = cw4Var;
        this.b = e41Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new f7((c7) this.a.get(), (defpackage.rr) this.b.get());
    }
}
