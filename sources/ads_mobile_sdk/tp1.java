package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tp1 implements hw4 {
    public final cw4 a;
    public final cw4 b;

    public tp1(ad0 ad0Var, li2 li2Var) {
        this.a = ad0Var;
        this.b = li2Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new sp1((e2) this.a.get(), (ki2) this.b.get());
    }
}
