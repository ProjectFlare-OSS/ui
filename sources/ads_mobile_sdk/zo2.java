package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.hw4;
import defpackage.mr4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zo2 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;

    public zo2(e41 e41Var, cw4 cw4Var, cw4 cw4Var2, ad0 ad0Var) {
        this.a = e41Var;
        this.b = cw4Var;
        this.c = cw4Var2;
        this.d = ad0Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new yo2((Context) this.a.get(), (cm0) this.b.get(), (mr4) this.c.get(), (defpackage.kf0) this.d.get());
    }
}
