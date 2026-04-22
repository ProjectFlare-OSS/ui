package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.ei4;
import defpackage.hw4;
import defpackage.ii4;
import defpackage.wl4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p52 implements hw4 {
    public final cw4 a;
    public final cw4 b;

    public p52(cw4 cw4Var) {
        ii4 ii4Var = ei4.i;
        this.a = cw4Var;
        this.b = ii4Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        h1 h1Var = (h1) this.a.get();
        wl4 wl4Var = (wl4) this.b.get();
        h1Var.getClass();
        wl4Var.getClass();
        return new m52(h1Var, wl4Var);
    }
}
