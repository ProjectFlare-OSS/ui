package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import defpackage.tu4;
import defpackage.vl4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tm implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;

    public tm(cw4 cw4Var, cw4 cw4Var2, ad0 ad0Var) {
        this.a = cw4Var;
        this.b = cw4Var2;
        this.c = ad0Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new sm((vl4) this.a.get(), (cm0) this.b.get(), (tu4) this.c.get());
    }
}
