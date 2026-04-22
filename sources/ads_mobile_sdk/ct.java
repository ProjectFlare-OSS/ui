package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import defpackage.v22;
import defpackage.ye0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ct implements hw4 {
    public final cw4 a;
    public final cw4 b;

    public ct(cw4 cw4Var, ad0 ad0Var) {
        this.a = cw4Var;
        this.b = ad0Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        kt ktVar = (kt) this.a.get();
        cp0 cp0Var = (cp0) this.b.get();
        ktVar.getClass();
        cp0Var.getClass();
        defpackage.nm0 nm0Var = defpackage.pp0.a;
        ye0 ye0VarPlus = v22.a.plus(cp0Var).plus(new l33());
        defpackage.cf1.h(ye0VarPlus);
        return ye0VarPlus;
    }
}
