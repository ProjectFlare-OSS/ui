package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z32 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;

    public z32(e41 e41Var, cw4 cw4Var, cw4 cw4Var2) {
        this.a = e41Var;
        this.b = cw4Var;
        this.c = cw4Var2;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new y32((h1) this.a.get(), (d42) this.b.get(), (cm0) this.c.get());
    }
}
