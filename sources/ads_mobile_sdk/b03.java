package ads_mobile_sdk;

import defpackage.am4;
import defpackage.cw4;
import defpackage.hw4;
import defpackage.mp4;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b03 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;
    public final cw4 e;
    public final cw4 f;

    public b03(ad0 ad0Var, e41 e41Var, ad0 ad0Var2, cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3) {
        this.a = ad0Var;
        this.b = e41Var;
        this.c = ad0Var2;
        this.d = cw4Var;
        this.e = cw4Var2;
        this.f = cw4Var3;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new a03((defpackage.kf0) this.a.get(), (h1) this.b.get(), (e2) this.c.get(), (mp4) this.d.get(), (am4) this.e.get(), (Optional) this.f.get());
    }
}
