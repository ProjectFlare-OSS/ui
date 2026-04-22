package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qa1 implements gr3 {
    public final hx3 a;

    public qa1(hx3 hx3Var) {
        this.a = hx3Var;
    }

    @Override // defpackage.gr3
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // defpackage.gr3
    public final boolean b(uo uoVar) {
        int i = uoVar.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.c(uoVar.a);
        return true;
    }
}
