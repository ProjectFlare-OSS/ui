package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class g1 {
    public static /* synthetic */ boolean a(Unsafe unsafe, m1 m1Var, long j, v0 v0Var, v0 v0Var2) {
        while (!unsafe.compareAndSwapObject(m1Var, j, v0Var, v0Var2)) {
            if (unsafe.getObject(m1Var, j) != v0Var) {
                return false;
            }
        }
        return true;
    }
}
