package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r32 {
    public static o32 a(Object obj, Object obj2) {
        o32 o32VarC = (o32) obj;
        o32 o32Var = (o32) obj2;
        if (!o32Var.isEmpty()) {
            if (!o32VarC.a) {
                o32VarC = o32VarC.c();
            }
            o32VarC.a();
            if (!o32Var.isEmpty()) {
                o32VarC.putAll(o32Var);
            }
        }
        return o32VarC;
    }
}
