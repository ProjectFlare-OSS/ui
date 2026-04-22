package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.hw4;
import defpackage.tu4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k23 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;

    public k23(e41 e41Var, ad0 ad0Var, ad0 ad0Var2, cw4 cw4Var) {
        this.a = e41Var;
        this.b = ad0Var;
        this.c = ad0Var2;
        this.d = cw4Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new j23((Context) this.a.get(), (fw) this.b.get(), (tu4) this.c.get(), (cm0) this.d.get());
    }
}
