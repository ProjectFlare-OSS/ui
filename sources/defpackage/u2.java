package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u2 extends i41 implements Runnable {
    public static final /* synthetic */ int j = 0;
    public my1 h;
    public Object i;

    public u2(my1 my1Var, Object obj) {
        my1Var.getClass();
        this.h = my1Var;
        this.i = obj;
    }

    @Override // defpackage.m1
    public final void d() {
        my1 my1Var = this.h;
        if ((my1Var != null) & (this.a instanceof q0)) {
            my1Var.cancel(q());
        }
        this.h = null;
        this.i = null;
    }

    @Override // defpackage.m1
    public final String k() {
        String str;
        my1 my1Var = this.h;
        Object obj = this.i;
        String strK = super.k();
        if (my1Var != null) {
            str = "inputFuture=[" + my1Var + "], ";
        } else {
            str = "";
        }
        if (obj == null) {
            if (strK != null) {
                return str.concat(strK);
            }
            return null;
        }
        return str + "function=[" + obj + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        my1 my1Var = this.h;
        Object obj = this.i;
        if (((this.a instanceof q0) | (my1Var == null)) || (obj == null)) {
            return;
        }
        this.h = null;
        if (my1Var.isCancelled()) {
            o(my1Var);
            return;
        }
        try {
            try {
                Object objT = t(obj, wx4.D(my1Var));
                this.i = null;
                u(objT);
            } catch (Throwable th) {
                try {
                    if (th instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    n(th);
                } finally {
                    this.i = null;
                }
            }
        } catch (Error e) {
            n(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (RuntimeException e2) {
            n(e2);
        } catch (ExecutionException e3) {
            n(e3.getCause());
        }
    }

    public abstract Object t(Object obj, Object obj2);

    public abstract void u(Object obj);
}
