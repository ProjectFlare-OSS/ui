package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ot1 implements y43, cf0 {
    public final ye0 a;
    public final e91 b;
    public final ce0 c;
    public nq3 d;

    public ot1(ye0 ye0Var, e91 e91Var) {
        this.a = ye0Var;
        this.b = e91Var;
        this.c = wx4.e(ye0Var.plus(this));
    }

    @Override // defpackage.y43
    public final void a() {
        nq3 nq3Var = this.d;
        if (nq3Var != null) {
            nq3Var.u(new m20());
        }
        this.d = null;
    }

    @Override // defpackage.y43
    public final void f() {
        nq3 nq3Var = this.d;
        if (nq3Var != null) {
            nq3Var.u(new m20());
        }
        this.d = null;
    }

    @Override // defpackage.ye0
    public final Object fold(Object obj, e91 e91Var) {
        return e91Var.invoke(obj, this);
    }

    @Override // defpackage.y43
    public final void g() {
        nq3 nq3Var = this.d;
        if (nq3Var != null) {
            CancellationException cancellationException = new CancellationException("Old job was still running!");
            cancellationException.initCause(null);
            nq3Var.u(cancellationException);
        }
        this.d = mk5.T(this.c, null, this.b, 3);
    }

    @Override // defpackage.ye0
    public final we0 get(xe0 xe0Var) {
        return z34.w(this, xe0Var);
    }

    @Override // defpackage.we0
    public final xe0 getKey() {
        return tx.q;
    }

    @Override // defpackage.cf0
    public final void handleException(ye0 ye0Var, Throwable th) throws Throwable {
        aa0 aa0Var = (aa0) ye0Var.get(aa0.b);
        if (aa0Var != null) {
            rd.y(th, new z90(0, aa0Var, this));
        }
        cf0 cf0Var = (cf0) this.a.get(tx.q);
        if (cf0Var == null) {
            throw th;
        }
        cf0Var.handleException(ye0Var, th);
    }

    @Override // defpackage.ye0
    public final ye0 minusKey(xe0 xe0Var) {
        return z34.E(this, xe0Var);
    }

    @Override // defpackage.ye0
    public final ye0 plus(ye0 ye0Var) {
        return z34.J(this, ye0Var);
    }
}
