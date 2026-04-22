package ads_mobile_sdk;

import android.app.Application;
import android.content.Context;
import defpackage.cw4;
import defpackage.hw4;
import defpackage.mr4;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;
    public final cw4 e;
    public final cw4 f;

    public y(e41 e41Var, cw4 cw4Var, e41 e41Var2, ad0 ad0Var, cw4 cw4Var2, cw4 cw4Var3) {
        this.a = e41Var;
        this.b = cw4Var;
        this.c = e41Var2;
        this.d = ad0Var;
        this.e = cw4Var2;
        this.f = cw4Var3;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new x((Context) this.a.get(), (Application) this.b.get(), (WeakReference) this.c.get(), (defpackage.kf0) this.d.get(), (cm0) this.e.get(), (mr4) this.f.get());
    }
}
