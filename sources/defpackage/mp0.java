package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mp0 extends ex3 {
    public int c;

    public mp0(int i) {
        super(0L, false);
        this.c = i;
    }

    public void c(CancellationException cancellationException) {
    }

    public abstract ee0 d();

    public Throwable e(Object obj) {
        w70 w70Var = obj instanceof w70 ? (w70) obj : null;
        if (w70Var != null) {
            return w70Var.a;
        }
        return null;
    }

    public Object f(Object obj) {
        return obj;
    }

    public final void h(Throwable th) {
        as4.B(d().getContext(), new of0("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ee0 ee0VarD = d();
            ee0VarD.getClass();
            kp0 kp0Var = (kp0) ee0VarD;
            ge0 ge0Var = kp0Var.e;
            Object obj = kp0Var.g;
            ye0 context = ge0Var.getContext();
            Object objI = ow.I(context, obj);
            ep1 ep1Var = null;
            t44 t44VarC0 = objI != ow.c ? q74.c0(ge0Var, context, objI) : null;
            try {
                ye0 context2 = ge0Var.getContext();
                Object objI2 = i();
                Throwable thE = e(objI2);
                if (thE == null) {
                    int i = this.c;
                    boolean z = true;
                    if (i != 1 && i != 2) {
                        z = false;
                    }
                    if (z) {
                        ep1Var = (ep1) context2.get(tx.y);
                    }
                }
                if (ep1Var != null && !ep1Var.b()) {
                    CancellationException cancellationExceptionQ = ep1Var.q();
                    c(cancellationExceptionQ);
                    ge0Var.resumeWith(wx4.v(cancellationExceptionQ));
                } else if (thE != null) {
                    ge0Var.resumeWith(new i73(thE));
                } else {
                    ge0Var.resumeWith(f(objI2));
                }
                if (t44VarC0 == null || t44VarC0.e0()) {
                    ow.E(context, objI);
                }
            } catch (Throwable th) {
                if (t44VarC0 == null || t44VarC0.e0()) {
                    ow.E(context, objI);
                }
                throw th;
            }
        } catch (jp0 e) {
            as4.B(d().getContext(), e.a);
        } catch (Throwable th2) {
            h(th2);
        }
    }
}
