package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j0 extends lp1 implements ee0, kf0 {
    public final ye0 c;

    public j0(ye0 ye0Var, boolean z) {
        super(z);
        I((ep1) ye0Var.get(tx.y));
        this.c = ye0Var.plus(this);
    }

    @Override // defpackage.lp1
    public final void H(x70 x70Var) {
        as4.B(this.c, x70Var);
    }

    @Override // defpackage.lp1
    public final void S(Object obj) {
        if (!(obj instanceof w70)) {
            b0(obj);
        } else {
            w70 w70Var = (w70) obj;
            a0(w70Var.a, w70.b.get(w70Var) == 1);
        }
    }

    public void a0(Throwable th, boolean z) {
    }

    public void b0(Object obj) {
    }

    public final void c0(nf0 nf0Var, j0 j0Var, e91 e91Var) {
        Object objInvoke;
        int iOrdinal = nf0Var.ordinal();
        y44 y44Var = y44.a;
        if (iOrdinal == 0) {
            try {
                z34.M(y25.t(y25.j(j0Var, this, e91Var)), y44Var);
                return;
            } finally {
                th = th;
                if (th instanceof jp0) {
                    th = ((jp0) th).a;
                }
                resumeWith(wx4.v(th));
            }
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                e91Var.getClass();
                y25.t(y25.j(j0Var, this, e91Var)).resumeWith(y44Var);
                return;
            }
            if (iOrdinal != 3) {
                ki4.a();
                return;
            }
            try {
                ye0 ye0Var = this.c;
                Object objI = ow.I(ye0Var, null);
                try {
                    if (e91Var instanceof yq) {
                        z34.g(2, e91Var);
                        objInvoke = e91Var.invoke(j0Var, this);
                    } else {
                        objInvoke = y25.C(e91Var, j0Var, this);
                    }
                    ow.E(ye0Var, objI);
                    if (objInvoke != lf0.a) {
                        resumeWith(objInvoke);
                    }
                } catch (Throwable th) {
                    ow.E(ye0Var, objI);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    @Override // defpackage.ee0
    public final ye0 getContext() {
        return this.c;
    }

    @Override // defpackage.kf0
    public final ye0 j() {
        return this.c;
    }

    @Override // defpackage.ee0
    public final void resumeWith(Object obj) {
        Throwable thA = j73.a(obj);
        if (thA != null) {
            obj = new w70(thA, false);
        }
        Object objO = O(obj);
        if (objO == jw.c) {
            return;
        }
        r(objO);
    }

    @Override // defpackage.lp1
    public final String w() {
        return getClass().getSimpleName().concat(" was cancelled");
    }
}
