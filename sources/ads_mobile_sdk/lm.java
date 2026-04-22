package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.hw4;
import defpackage.mr4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lm implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;
    public final cw4 e;
    public final cw4 f;

    public lm(cw4 cw4Var, e41 e41Var, ad0 ad0Var, cw4 cw4Var2, cw4 cw4Var3, cw4 cw4Var4) {
        this.a = cw4Var;
        this.b = e41Var;
        this.c = ad0Var;
        this.d = cw4Var2;
        this.e = cw4Var3;
        this.f = cw4Var4;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new km((cm0) this.a.get(), (Context) this.b.get(), (defpackage.kf0) this.c.get(), (mr4) this.d.get(), (kk2) this.e.get(), (x) this.f.get());
    }
}
