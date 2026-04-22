package ads_mobile_sdk;

import android.content.Context;
import defpackage.bn4;
import defpackage.cw4;
import defpackage.dk4;
import defpackage.hw4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uf0 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;

    public uf0(e41 e41Var, cw4 cw4Var, e41 e41Var2, cw4 cw4Var2) {
        this.a = e41Var;
        this.b = cw4Var;
        this.c = e41Var2;
        this.d = cw4Var2;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new tf0((dk4) this.a.get(), (bn4) this.b.get(), (Context) this.c.get(), (n33) this.d.get());
    }
}
