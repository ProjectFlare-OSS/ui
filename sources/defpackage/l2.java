package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class l2 extends dk0 {
    @Override // defpackage.dk0
    public final void K(m2 m2Var, m2 m2Var2) {
        m2Var.b = m2Var2;
    }

    @Override // defpackage.dk0
    public final void L(m2 m2Var, Thread thread) {
        m2Var.a = thread;
    }

    @Override // defpackage.dk0
    public final boolean j(n2 n2Var, j2 j2Var, j2 j2Var2) {
        synchronized (n2Var) {
            try {
                if (n2Var.b != j2Var) {
                    return false;
                }
                n2Var.b = j2Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.dk0
    public final boolean k(n2 n2Var, Object obj, Object obj2) {
        synchronized (n2Var) {
            try {
                if (n2Var.a != obj) {
                    return false;
                }
                n2Var.a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.dk0
    public final boolean l(n2 n2Var, m2 m2Var, m2 m2Var2) {
        synchronized (n2Var) {
            try {
                if (n2Var.c != m2Var) {
                    return false;
                }
                n2Var.c = m2Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
