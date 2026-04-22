package ads_mobile_sdk;

import defpackage.cv4;
import defpackage.cw4;
import defpackage.cx4;
import defpackage.hw4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tl2 implements hw4 {
    public final cw4 a;

    public tl2(cw4 cw4Var) {
        this.a = cw4Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        cx4 cx4Var = (cx4) this.a.get();
        cx4Var.getClass();
        return new cv4(cx4Var);
    }
}
