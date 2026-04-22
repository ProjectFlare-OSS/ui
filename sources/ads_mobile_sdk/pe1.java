package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.hw4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pe1 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;
    public final cw4 e;

    public pe1(e41 e41Var, cw4 cw4Var, ad0 ad0Var, cw4 cw4Var2, cw4 cw4Var3) {
        this.a = e41Var;
        this.b = cw4Var;
        this.c = ad0Var;
        this.d = cw4Var2;
        this.e = cw4Var3;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new oe1((Context) this.a.get(), (String) this.b.get(), (fw) this.c.get(), (dr0) this.d.get(), (cm0) this.e.get());
    }
}
