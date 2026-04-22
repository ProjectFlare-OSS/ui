package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.hw4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e83 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;

    public e83(cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3) {
        this.a = cw4Var;
        this.b = cw4Var2;
        this.c = cw4Var3;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new d83((Context) this.a.get(), (String) this.b.get(), (ll0) this.c.get());
    }
}
