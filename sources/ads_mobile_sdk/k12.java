package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.hw4;
import defpackage.ii4;
import defpackage.tu4;
import defpackage.y25;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k12 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;
    public final cw4 e;
    public final cw4 f;

    public k12(cw4 cw4Var, ad0 ad0Var, cw4 cw4Var2, cw4 cw4Var3, e41 e41Var) {
        ii4 ii4Var = y25.c;
        this.a = cw4Var;
        this.b = ad0Var;
        this.c = cw4Var2;
        this.d = ii4Var;
        this.e = cw4Var3;
        this.f = e41Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new j12((g12) this.a.get(), (tu4) this.b.get(), (cm0) this.c.get(), (com.google.gson.a) this.d.get(), (sn1) this.e.get(), (Context) this.f.get());
    }
}
