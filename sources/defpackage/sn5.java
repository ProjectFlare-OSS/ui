package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sn5 extends ll0 {
    @Override // defpackage.ll0
    public final void S(ep5 ep5Var, ep5 ep5Var2) {
        ep5Var.b = ep5Var2;
    }

    @Override // defpackage.ll0
    public final void T(ep5 ep5Var, Thread thread) {
        ep5Var.a = thread;
    }

    @Override // defpackage.ll0
    public final boolean U(wr5 wr5Var, zf5 zf5Var, zf5 zf5Var2) {
        synchronized (wr5Var) {
            try {
                if (wr5Var.b != zf5Var) {
                    return false;
                }
                wr5Var.b = zf5Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ll0
    public final boolean V(wr5 wr5Var, Object obj, Object obj2) {
        synchronized (wr5Var) {
            try {
                if (wr5Var.a != obj) {
                    return false;
                }
                wr5Var.a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ll0
    public final boolean W(wr5 wr5Var, ep5 ep5Var, ep5 ep5Var2) {
        synchronized (wr5Var) {
            try {
                if (wr5Var.c != ep5Var) {
                    return false;
                }
                wr5Var.c = ep5Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
