package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import defpackage.tu4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z83 implements hw4 {
    public final cw4 a;
    public final cw4 b;

    public z83(ad0 ad0Var, cw4 cw4Var) {
        this.a = ad0Var;
        this.b = cw4Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new y83((tu4) this.a.get(), (defpackage.kf0) this.b.get());
    }
}
