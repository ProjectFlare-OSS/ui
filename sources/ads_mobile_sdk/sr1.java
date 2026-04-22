package ads_mobile_sdk;

import defpackage.bo4;
import defpackage.cw4;
import defpackage.hw4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sr1 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;

    public sr1(cw4 cw4Var, cw4 cw4Var2, or1 or1Var) {
        this.a = cw4Var;
        this.b = cw4Var2;
        this.c = or1Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new rr1((kk2) this.a.get(), (z93) this.b.get(), (bo4) this.c.get());
    }
}
