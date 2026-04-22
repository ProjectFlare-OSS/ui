package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.hw4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class le implements hw4 {
    public final cw4 a;
    public final cw4 b;

    public le(e41 e41Var, cw4 cw4Var) {
        this.a = e41Var;
        this.b = cw4Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new ge((Context) this.a.get(), (String) this.b.get());
    }
}
