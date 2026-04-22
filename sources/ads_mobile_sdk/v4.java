package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.fz4;
import defpackage.hw4;
import defpackage.zv4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v4 implements hw4 {
    public final zv4 a;
    public final cw4 b;

    public v4(zv4 zv4Var, t50 t50Var) {
        this.a = zv4Var;
        this.b = t50Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        zv4 zv4Var = this.a;
        z50 z50Var = (z50) this.b.get();
        zv4Var.getClass();
        fz4 fz4Var = (fz4) new b60(z50Var.a).d.get();
        defpackage.cf1.h(fz4Var);
        return fz4Var;
    }
}
