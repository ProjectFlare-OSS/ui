package defpackage;

import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f0 extends i41 implements Runnable {
    public j41 h;
    public Class i;
    public Object j;

    public f0(j41 j41Var, Class cls, Object obj) {
        this.h = j41Var;
        this.i = cls;
        this.j = obj;
    }

    @Override // defpackage.m1
    public final void d() {
        j41 j41Var = this.h;
        if ((j41Var != null) & (this.a instanceof q0)) {
            j41Var.cancel(q());
        }
        this.h = null;
        this.i = null;
        this.j = null;
    }

    @Override // defpackage.m1
    public final String k() {
        String str;
        j41 j41Var = this.h;
        Class cls = this.i;
        Object obj = this.j;
        String strK = super.k();
        if (j41Var != null) {
            str = "inputFuture=[" + j41Var + "], ";
        } else {
            str = "";
        }
        if (cls == null || obj == null) {
            if (strK != null) {
                return str.concat(strK);
            }
            return null;
        }
        return str + "exceptionType=[" + cls + "], fallback=[" + obj + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable e;
        j41 j41Var = this.h;
        Class cls = this.i;
        Object obj = this.j;
        if (((obj == null) || ((j41Var == null) | (cls == null))) || (this.a instanceof q0)) {
            return;
        }
        this.h = null;
        if (j41Var != null) {
            try {
                e = j41Var.p();
            } catch (Error e2) {
                e = e2;
            } catch (RuntimeException e3) {
                e = e3;
            } catch (ExecutionException e4) {
                Throwable cause = e4.getCause();
                if (cause == null) {
                    cause = new NullPointerException("Future type " + j41Var.getClass() + " threw " + e4.getClass() + " without a cause");
                }
                e = cause;
            }
        } else {
            e = null;
        }
        Object objD = e == null ? wx4.D(j41Var) : null;
        if (e == null) {
            m(objD);
            return;
        }
        if (!cls.isInstance(e)) {
            o(j41Var);
            return;
        }
        try {
            Object objT = t(obj, e);
            this.i = null;
            this.j = null;
            u(objT);
        } catch (Throwable th) {
            try {
                if (th instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                n(th);
            } finally {
                this.i = null;
                this.j = null;
            }
        }
    }

    public abstract Object t(Object obj, Throwable th);

    public abstract void u(Object obj);
}
