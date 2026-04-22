package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import defpackage.mr4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k2 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;
    public final cw4 e;
    public final cw4 f;

    public k2(ad0 ad0Var, ad0 ad0Var2, cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3, cw4 cw4Var4) {
        this.a = ad0Var;
        this.b = ad0Var2;
        this.c = cw4Var;
        this.d = cw4Var2;
        this.e = cw4Var3;
        this.f = cw4Var4;
    }

    @Override // defpackage.nv4
    public final Object get() {
        defpackage.kf0 kf0Var = (defpackage.kf0) this.a.get();
        fw fwVar = (fw) this.b.get();
        mr4 mr4Var = (mr4) this.c.get();
        return new j2(fwVar, (cm0) this.d.get(), (x) this.f.get(), (kk2) this.e.get(), mr4Var, kf0Var);
    }
}
