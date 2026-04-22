package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b1 extends ow {
    @Override // defpackage.ow
    public final void C(k1 k1Var, k1 k1Var2) {
        k1Var.b = k1Var2;
    }

    @Override // defpackage.ow
    public final void D(k1 k1Var, Thread thread) {
        k1Var.a = thread;
    }

    @Override // defpackage.ow
    public final boolean f(m1 m1Var, v0 v0Var, v0 v0Var2) {
        synchronized (m1Var) {
            try {
                if (m1Var.b != v0Var) {
                    return false;
                }
                m1Var.b = v0Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ow
    public final boolean g(m1 m1Var, Object obj, Object obj2) {
        synchronized (m1Var) {
            try {
                if (m1Var.a != obj) {
                    return false;
                }
                m1Var.a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ow
    public final boolean h(m1 m1Var, k1 k1Var, k1 k1Var2) {
        synchronized (m1Var) {
            try {
                if (m1Var.c != k1Var) {
                    return false;
                }
                m1Var.c = k1Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ow
    public final v0 s(m1 m1Var) {
        v0 v0Var;
        v0 v0Var2 = v0.d;
        synchronized (m1Var) {
            try {
                v0Var = m1Var.b;
                if (v0Var != v0Var2) {
                    m1Var.b = v0Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return v0Var;
    }

    @Override // defpackage.ow
    public final k1 t(m1 m1Var) {
        k1 k1Var;
        k1 k1Var2 = k1.c;
        synchronized (m1Var) {
            try {
                k1Var = m1Var.c;
                if (k1Var != k1Var2) {
                    m1Var.c = k1Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return k1Var;
    }
}
