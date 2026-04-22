package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.hw4;
import defpackage.ml4;
import defpackage.vw4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w93 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;

    public w93(e41 e41Var, cw4 cw4Var, cw4 cw4Var2) {
        this.a = e41Var;
        this.b = cw4Var;
        this.c = cw4Var2;
    }

    @Override // defpackage.nv4
    public final Object get() {
        Context context = (Context) this.a.get();
        ml4 ml4Var = (ml4) this.b.get();
        cm0 cm0Var = (cm0) this.c.get();
        context.getClass();
        ml4Var.getClass();
        cm0Var.getClass();
        return new vw4(context, ml4Var, cm0Var);
    }
}
