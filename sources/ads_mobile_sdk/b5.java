package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.fz4;
import defpackage.hw4;
import defpackage.ji4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b5 implements hw4 {
    public final ji4 a;
    public final cw4 b;

    public b5(ji4 ji4Var, v50 v50Var) {
        this.a = ji4Var;
        this.b = v50Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        ji4 ji4Var = this.a;
        c60 c60Var = (c60) this.b.get();
        ji4Var.getClass();
        fz4 fz4Var = (fz4) new d60(c60Var.a).h.get();
        defpackage.cf1.h(fz4Var);
        return fz4Var;
    }
}
