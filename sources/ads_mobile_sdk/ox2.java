package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import defpackage.kj4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ox2 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;

    public ox2(cw4 cw4Var, cw4 cw4Var2, e41 e41Var) {
        this.a = cw4Var;
        this.b = cw4Var2;
        this.c = e41Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        kj4 kj4Var = (kj4) (((j5) this.c.get()).u() ? jf0.a(this.b).get() : jf0.a(this.a).get());
        defpackage.cf1.h(kj4Var);
        return kj4Var;
    }
}
