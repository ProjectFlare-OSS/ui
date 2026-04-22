package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.hw4;
import defpackage.mr4;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i4 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;
    public final cw4 e;
    public final cw4 f;
    public final cw4 g;
    public final cw4 h;
    public final cw4 i;
    public final cw4 j;

    public i4(cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3, cw4 cw4Var4, e41 e41Var, cw4 cw4Var5, cw4 cw4Var6, cw4 cw4Var7, cw4 cw4Var8, e41 e41Var2) {
        this.a = cw4Var;
        this.b = cw4Var2;
        this.c = cw4Var3;
        this.d = cw4Var4;
        this.e = e41Var;
        this.f = cw4Var5;
        this.g = cw4Var6;
        this.h = cw4Var7;
        this.i = cw4Var8;
        this.j = e41Var2;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new h4((mr4) this.a.get(), (defpackage.rr) this.b.get(), (Optional) this.c.get(), (eh2) this.d.get(), (Context) this.e.get(), (rh2) this.f.get(), ((Boolean) this.g.get()).booleanValue(), (cm0) this.h.get(), ((Long) this.i.get()).longValue(), ((Boolean) this.j.get()).booleanValue());
    }
}
