package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q32 {
    public static n32 a(Object obj, Object obj2) {
        n32 n32VarF = (n32) obj;
        n32 n32Var = (n32) obj2;
        if (!n32Var.isEmpty()) {
            if (!n32VarF.a) {
                n32VarF = n32VarF.f();
            }
            n32VarF.c();
            if (!n32Var.isEmpty()) {
                n32VarF.putAll(n32Var);
            }
        }
        return n32VarF;
    }
}
