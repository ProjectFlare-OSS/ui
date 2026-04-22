package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import defpackage.mr4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w43 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;
    public final cw4 e;
    public final cw4 f;

    public w43(cw4 cw4Var, cw4 cw4Var2, ad0 ad0Var, cw4 cw4Var3, cw4 cw4Var4, ad0 ad0Var2) {
        this.a = cw4Var;
        this.b = cw4Var2;
        this.c = ad0Var;
        this.d = cw4Var3;
        this.e = cw4Var4;
        this.f = ad0Var2;
    }

    @Override // defpackage.nv4
    public final Object get() {
        cm0 cm0Var = (cm0) this.a.get();
        mr4 mr4Var = (mr4) this.b.get();
        defpackage.kf0 kf0Var = (defpackage.kf0) this.c.get();
        kk2 kk2Var = (kk2) this.d.get();
        return new v43((fw) this.f.get(), cm0Var, (x) this.e.get(), kk2Var, mr4Var, kf0Var);
    }
}
