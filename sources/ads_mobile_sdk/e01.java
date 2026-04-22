package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import defpackage.ii4;
import defpackage.mr4;
import defpackage.y25;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e01 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;
    public final cw4 e;
    public final cw4 f;
    public final cw4 g;

    public e01(ad0 ad0Var, cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3, e41 e41Var, cw4 cw4Var4) {
        ii4 ii4Var = y25.c;
        this.a = ad0Var;
        this.b = cw4Var;
        this.c = cw4Var2;
        this.d = cw4Var3;
        this.e = e41Var;
        this.f = cw4Var4;
        this.g = ii4Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new d01((t11) this.a.get(), (rh2) this.b.get(), (Optional) this.c.get(), (String) this.d.get(), ((Boolean) this.e.get()).booleanValue(), (mr4) this.f.get(), (com.google.gson.a) this.g.get());
    }
}
