package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.hw4;
import defpackage.mr4;
import defpackage.tu4;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hu1 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;
    public final cw4 e;

    public hu1(e41 e41Var, ad0 ad0Var, cw4 cw4Var, ad0 ad0Var2, qo2 qo2Var) {
        this.a = e41Var;
        this.b = ad0Var;
        this.c = cw4Var;
        this.d = ad0Var2;
        this.e = qo2Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new eu1((Context) this.a.get(), (defpackage.kf0) this.b.get(), (mr4) this.c.get(), (tu4) this.d.get(), (Set) this.e.get());
    }
}
