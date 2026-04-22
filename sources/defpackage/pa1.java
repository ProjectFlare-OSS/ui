package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pa1 implements gr3 {
    public final p74 a;
    public final hx3 b;

    public pa1(p74 p74Var, hx3 hx3Var) {
        this.a = p74Var;
        this.b = hx3Var;
    }

    @Override // defpackage.gr3
    public final boolean a(Exception exc) {
        this.b.b(exc);
        return true;
    }

    @Override // defpackage.gr3
    public final boolean b(uo uoVar) {
        if (uoVar.b == 4 && !this.a.a(uoVar)) {
            String str = uoVar.c;
            if (str != null) {
                this.b.a(new mo(str, uoVar.e, uoVar.f));
                return true;
            }
            ki4.q("Null token");
        }
        return false;
    }
}
