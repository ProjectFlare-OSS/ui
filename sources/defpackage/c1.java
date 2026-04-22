package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c1 extends rx {
    @Override // defpackage.rx
    public final void H(l1 l1Var, l1 l1Var2) {
        l1Var.b = l1Var2;
    }

    @Override // defpackage.rx
    public final void I(l1 l1Var, Thread thread) {
        l1Var.a = thread;
    }

    @Override // defpackage.rx
    public final boolean p(n1 n1Var, w0 w0Var, w0 w0Var2) {
        synchronized (n1Var) {
            try {
                if (n1Var.b != w0Var) {
                    return false;
                }
                n1Var.b = w0Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.rx
    public final boolean q(n1 n1Var, Object obj, Object obj2) {
        synchronized (n1Var) {
            try {
                if (n1Var.a != obj) {
                    return false;
                }
                n1Var.a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.rx
    public final boolean r(n1 n1Var, l1 l1Var, l1 l1Var2) {
        synchronized (n1Var) {
            try {
                if (n1Var.c != l1Var) {
                    return false;
                }
                n1Var.c = l1Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
