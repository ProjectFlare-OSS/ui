package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ey5 extends gx3 {
    public final Object a = new Object();
    public final rl5 b = new rl5(6);
    public boolean c;
    public volatile boolean d;
    public Object e;
    public Exception f;

    @Override // defpackage.gx3
    public final ey5 a(Executor executor, ji2 ji2Var) {
        this.b.e(new bg5(executor, ji2Var));
        r();
        return this;
    }

    @Override // defpackage.gx3
    public final ey5 b(Executor executor, oi2 oi2Var) {
        this.b.e(new bg5(executor, oi2Var));
        r();
        return this;
    }

    @Override // defpackage.gx3
    public final ey5 c(Executor executor, si2 si2Var) {
        this.b.e(new bg5(executor, si2Var));
        r();
        return this;
    }

    @Override // defpackage.gx3
    public final ey5 d(Executor executor, fe0 fe0Var) {
        ey5 ey5Var = new ey5();
        this.b.e(new a95(executor, fe0Var, ey5Var, 0));
        r();
        return ey5Var;
    }

    @Override // defpackage.gx3
    public final ey5 e(Executor executor, fe0 fe0Var) {
        ey5 ey5Var = new ey5();
        this.b.e(new a95(executor, fe0Var, ey5Var, 1));
        r();
        return ey5Var;
    }

    @Override // defpackage.gx3
    public final Exception f() {
        Exception exc;
        synchronized (this.a) {
            exc = this.f;
        }
        return exc;
    }

    @Override // defpackage.gx3
    public final Object g() {
        Object obj;
        synchronized (this.a) {
            try {
                n95.l("Task is not yet complete", this.c);
                if (this.d) {
                    throw new CancellationException("Task is already canceled.");
                }
                Exception exc = this.f;
                if (exc != null) {
                    throw new kb3(exc);
                }
                obj = this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // defpackage.gx3
    public final boolean h() {
        boolean z;
        synchronized (this.a) {
            z = this.c;
        }
        return z;
    }

    @Override // defpackage.gx3
    public final boolean i() {
        boolean z;
        synchronized (this.a) {
            try {
                z = false;
                if (this.c && !this.d && this.f == null) {
                    z = true;
                }
            } finally {
            }
        }
        return z;
    }

    @Override // defpackage.gx3
    public final ey5 j(Executor executor, du3 du3Var) {
        ey5 ey5Var = new ey5();
        this.b.e(new bg5(executor, du3Var, ey5Var));
        r();
        return ey5Var;
    }

    public final ey5 k(ki2 ki2Var) {
        this.b.e(new bg5(ix3.a, ki2Var));
        r();
        return this;
    }

    public final Object l() {
        Object obj;
        synchronized (this.a) {
            try {
                n95.l("Task is not yet complete", this.c);
                if (this.d) {
                    throw new CancellationException("Task is already canceled.");
                }
                boolean zIsInstance = kh.class.isInstance(this.f);
                Exception exc = this.f;
                if (zIsInstance) {
                    throw ((Throwable) kh.class.cast(exc));
                }
                if (exc != null) {
                    throw new kb3(exc);
                }
                obj = this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public final void m(Object obj) {
        synchronized (this.a) {
            q();
            this.c = true;
            this.e = obj;
        }
        this.b.g(this);
    }

    public final boolean n(Object obj) {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return false;
                }
                this.c = true;
                this.e = obj;
                this.b.g(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o(Exception exc) {
        n95.k(exc, "Exception must not be null");
        synchronized (this.a) {
            q();
            this.c = true;
            this.f = exc;
        }
        this.b.g(this);
    }

    public final void p() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return;
                }
                this.c = true;
                this.d = true;
                this.b.g(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void q() {
        if (this.c) {
            if (!h()) {
                throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
            }
            Exception excF = f();
        }
    }

    public final void r() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    this.b.g(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
