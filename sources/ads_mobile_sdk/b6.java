package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.hw4;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b6 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;

    public b6(cw4 cw4Var, cw4 cw4Var2, e41 e41Var, cw4 cw4Var3) {
        this.a = cw4Var;
        this.b = cw4Var2;
        this.c = e41Var;
        this.d = cw4Var3;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new a6((Optional) this.a.get(), (rh2) this.b.get(), (Context) this.c.get(), (cm0) this.d.get());
    }
}
