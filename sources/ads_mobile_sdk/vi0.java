package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vi0 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;

    public vi0(cw4 cw4Var, ad0 ad0Var, cw4 cw4Var2) {
        this.a = cw4Var;
        this.b = ad0Var;
        this.c = cw4Var2;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new ui0((pi0) this.a.get(), (defpackage.kf0) this.b.get(), (cm0) this.c.get());
    }
}
