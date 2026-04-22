package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.fz4;
import defpackage.hw4;
import defpackage.sy4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z4 implements hw4 {
    public final sy4 a;
    public final cw4 b;

    public z4(sy4 sy4Var, u50 u50Var) {
        this.a = sy4Var;
        this.b = u50Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        sy4 sy4Var = this.a;
        x50 x50Var = (x50) this.b.get();
        sy4Var.getClass();
        fz4 fz4Var = (fz4) new y50(x50Var.a).p.get();
        defpackage.cf1.h(fz4Var);
        return fz4Var;
    }
}
