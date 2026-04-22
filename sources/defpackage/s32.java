package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class s32 {
    public static p32 a(Object obj, Object obj2) {
        p32 p32VarC = (p32) obj;
        p32 p32Var = (p32) obj2;
        if (!p32Var.isEmpty()) {
            if (!p32VarC.a) {
                p32VarC = p32VarC.c();
            }
            p32VarC.a();
            if (!p32Var.isEmpty()) {
                p32VarC.putAll(p32Var);
            }
        }
        return p32VarC;
    }
}
