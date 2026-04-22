package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.hw4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u12 implements hw4 {
    public final cw4 a;
    public final cw4 b;

    public u12(cw4 cw4Var, e41 e41Var) {
        this.a = cw4Var;
        this.b = e41Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new t12((Context) this.b.get(), (cm0) this.a.get());
    }
}
