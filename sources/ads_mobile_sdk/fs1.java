package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fs1 implements hw4 {
    public final cw4 a;
    public final cw4 b;

    public fs1(e41 e41Var, ad0 ad0Var) {
        this.a = e41Var;
        this.b = ad0Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        h1 h1Var = (h1) this.a.get();
        iu0 iu0Var = (iu0) this.b.get();
        h1Var.getClass();
        iu0Var.getClass();
        return new bs1(iu0Var);
    }
}
