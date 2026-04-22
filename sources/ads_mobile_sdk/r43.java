package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.hw4;
import defpackage.tu4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r43 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;

    public r43(ad0 ad0Var, e41 e41Var, ad0 ad0Var2) {
        this.a = ad0Var;
        this.b = e41Var;
        this.c = ad0Var2;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new q43((defpackage.kf0) this.a.get(), (Context) this.b.get(), (tu4) this.c.get());
    }
}
