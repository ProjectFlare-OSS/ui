package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.hw4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pa1 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;
    public final cw4 e;
    public final cw4 f;

    public pa1(cw4 cw4Var, cw4 cw4Var2, e41 e41Var, cw4 cw4Var3, cw4 cw4Var4, l70 l70Var) {
        this.a = cw4Var;
        this.b = cw4Var2;
        this.c = e41Var;
        this.d = cw4Var3;
        this.e = cw4Var4;
        this.f = l70Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new oa1((defpackage.rr) this.a.get(), (eh2) this.b.get(), (Context) this.c.get(), (x) this.d.get(), (rd0) this.e.get(), this.f);
    }
}
