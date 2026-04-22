package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fz0 implements hw4 {
    public final cw4 a;
    public final cw4 b;

    public fz0(cw4 cw4Var, qo2 qo2Var) {
        this.a = cw4Var;
        this.b = qo2Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        x xVar = (x) this.a.get();
        Set set = (Set) this.b.get();
        xVar.getClass();
        set.getClass();
        return new qx0(xVar, set);
    }
}
