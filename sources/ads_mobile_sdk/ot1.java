package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.hw4;
import defpackage.mr4;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ot1 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;
    public final cw4 e;
    public final cw4 f;

    public ot1(e41 e41Var, cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3, cw4 cw4Var4, cw4 cw4Var5) {
        this.a = e41Var;
        this.b = cw4Var;
        this.c = cw4Var2;
        this.d = cw4Var3;
        this.e = cw4Var4;
        this.f = cw4Var5;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new nt1((Context) this.a.get(), (String) this.b.get(), (String) this.c.get(), (ng) this.d.get(), (Optional) this.e.get(), (mr4) this.f.get());
    }
}
