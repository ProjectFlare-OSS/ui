package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.hw4;
import defpackage.uy4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rv0 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;

    public rv0(cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3, cw4 cw4Var4) {
        this.a = cw4Var;
        this.b = cw4Var2;
        this.c = cw4Var3;
        this.d = cw4Var4;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new dv0((cm0) this.a.get(), (kt) this.b.get(), (uy4) this.c.get(), (Context) this.d.get());
    }
}
