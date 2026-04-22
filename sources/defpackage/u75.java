package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u75 extends jg0 {
    @Override // defpackage.jg0
    public final r75 F(v95 v95Var) {
        r75 r75Var;
        r75 r75Var2 = r75.d;
        synchronized (v95Var) {
            try {
                r75Var = v95Var.b;
                if (r75Var != r75Var2) {
                    v95Var.b = r75Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return r75Var;
    }

    @Override // defpackage.jg0
    public final w75 G(v95 v95Var) {
        w75 w75Var;
        w75 w75Var2 = w75.c;
        synchronized (v95Var) {
            try {
                w75Var = v95Var.c;
                if (w75Var != w75Var2) {
                    v95Var.c = w75Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return w75Var;
    }

    @Override // defpackage.jg0
    public final void H(w75 w75Var, w75 w75Var2) {
        w75Var.b = w75Var2;
    }

    @Override // defpackage.jg0
    public final void I(w75 w75Var, Thread thread) {
        w75Var.a = thread;
    }

    @Override // defpackage.jg0
    public final boolean J(v95 v95Var, r75 r75Var, r75 r75Var2) {
        synchronized (v95Var) {
            try {
                if (v95Var.b != r75Var) {
                    return false;
                }
                v95Var.b = r75Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.jg0
    public final boolean K(x75 x75Var, Object obj, Object obj2) {
        synchronized (x75Var) {
            try {
                if (x75Var.a != obj) {
                    return false;
                }
                x75Var.a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.jg0
    public final boolean L(x75 x75Var, w75 w75Var, w75 w75Var2) {
        synchronized (x75Var) {
            try {
                if (x75Var.c != w75Var) {
                    return false;
                }
                x75Var.c = w75Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
