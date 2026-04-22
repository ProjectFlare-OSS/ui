package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xy2 {
    public final tu1 a;

    public xy2(o81 o81Var) {
        this.a = new tu1(o81Var);
    }

    public abstract zh a(Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    public final y74 b(zh zhVar, y74 y74Var) {
        Object obj = zhVar.b;
        boolean z = zhVar.d;
        ls0 ls0Var = 0;
        ls0Var = 0;
        ls0Var = 0;
        ls0Var = 0;
        ls0Var = 0;
        if (y74Var instanceof ls0) {
            if (z) {
                ls0Var = (ls0) y74Var;
                ls0Var.a.setValue(zhVar.c());
            }
        } else if (y74Var instanceof nr3) {
            if ((zhVar.c || obj != null) && !z) {
                nr3 nr3Var = (nr3) y74Var;
                if (um1.d(zhVar.c(), nr3Var.a)) {
                    ls0Var = nr3Var;
                }
            }
        } else if (y74Var instanceof ha0) {
            throw null;
        }
        if (ls0Var != 0) {
            return ls0Var;
        }
        if (!z) {
            return new nr3(zhVar.c());
        }
        lo3 lo3Var = (lo3) zhVar.a;
        if (lo3Var == null) {
            lo3Var = ke1.s;
        }
        return new ls0(new cq2(obj, lo3Var));
    }
}
