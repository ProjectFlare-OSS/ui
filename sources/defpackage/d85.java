package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class d85 {
    public static /* synthetic */ boolean a(Unsafe unsafe, x75 x75Var, long j, Object obj, Object obj2) {
        while (!b85.a(unsafe, x75Var, j, obj, obj2)) {
            if (unsafe.getObject(x75Var, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
