package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import defpackage.ye0;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xs implements hw4 {
    public final cw4 a;

    public xs(cw4 cw4Var) {
        this.a = cw4Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        kt ktVar = (kt) this.a.get();
        ktVar.getClass();
        ye0 ye0VarPlus = new defpackage.yx0(ktVar.b).plus(new l33());
        defpackage.cf1.h(ye0VarPlus);
        return ye0VarPlus;
    }
}
