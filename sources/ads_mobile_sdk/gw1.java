package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.hw4;
import defpackage.uy4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gw1 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;

    public gw1(cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3, cw4 cw4Var4) {
        this.a = cw4Var;
        this.b = cw4Var2;
        this.c = cw4Var3;
        this.d = cw4Var4;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new fw1((Context) this.a.get(), ((Integer) this.b.get()).intValue(), ((Long) this.c.get()).longValue(), (uy4) this.d.get());
    }
}
