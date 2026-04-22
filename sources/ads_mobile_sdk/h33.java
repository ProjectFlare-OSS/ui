package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import defpackage.uy4;
import defpackage.vl4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h33 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;

    public h33(ad0 ad0Var, cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3) {
        this.a = ad0Var;
        this.b = cw4Var;
        this.c = cw4Var2;
        this.d = cw4Var3;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new g33(this.a, (vl4) this.b.get(), (cm0) this.c.get(), (uy4) this.d.get());
    }
}
