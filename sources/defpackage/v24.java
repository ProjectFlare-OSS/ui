package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v24 implements q24 {
    public final cp a;
    public final String b;
    public final kw0 c;
    public final x14 d;
    public final w24 e;

    public v24(cp cpVar, String str, kw0 kw0Var, x14 x14Var, w24 w24Var) {
        this.a = cpVar;
        this.b = str;
        this.c = kw0Var;
        this.d = x14Var;
        this.e = w24Var;
    }

    public final void a(co coVar, y24 y24Var) {
        x14 x14Var = this.d;
        if (x14Var == null) {
            ki4.q("Null transformer");
            return;
        }
        w24 w24Var = this.e;
        om0 om0Var = w24Var.c;
        cp cpVarB = this.a.b(coVar.b);
        eo eoVar = new eo(0);
        eoVar.i = new HashMap();
        eoVar.g = Long.valueOf(w24Var.a.b());
        eoVar.h = Long.valueOf(w24Var.b.b());
        eoVar.b = this.b;
        eoVar.f = new hw0(this.c, (byte[]) x14Var.apply(coVar.a));
        eoVar.d = null;
        om0Var.b.execute(new mm0(om0Var, cpVarB, y24Var, eoVar.c(), 0));
    }
}
