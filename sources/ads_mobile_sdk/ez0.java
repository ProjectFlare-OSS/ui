package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import defpackage.oq4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ez0 implements hw4 {
    public final cw4 a;
    public final cw4 b;

    public ez0(cw4 cw4Var, ad0 ad0Var) {
        this.a = cw4Var;
        this.b = ad0Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        oq4 oq4Var = (oq4) this.a.get();
        fw fwVar = (fw) this.b.get();
        oq4Var.getClass();
        fwVar.getClass();
        return new px0(oq4Var, fwVar);
    }
}
