package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nu1 extends nq3 {
    public final ee0 d;

    public nu1(ye0 ye0Var, e91 e91Var) {
        super(ye0Var, false);
        this.d = y25.j(this, this, e91Var);
    }

    @Override // defpackage.lp1
    public final void T() throws Throwable {
        try {
            z34.M(y25.t(this.d), y44.a);
        } catch (Throwable th) {
            th = th;
            if (th instanceof jp0) {
                th = ((jp0) th).a;
            }
            resumeWith(wx4.v(th));
            throw th;
        }
    }
}
