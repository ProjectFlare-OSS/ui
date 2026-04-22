package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cx2 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;

    public cx2(cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3, z81 z81Var) {
        this.a = cw4Var;
        this.b = cw4Var2;
        this.c = cw4Var3;
        this.d = z81Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new bx2((c7) this.a.get(), (th) this.b.get(), (String) this.c.get(), ((Long) this.d.get()).longValue());
    }
}
