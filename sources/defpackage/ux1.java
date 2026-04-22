package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ux1 {
    public static km1 a(Object obj, long j) {
        km1 km1Var = (km1) g64.c.h(obj, j);
        if (((g2) km1Var).a) {
            return km1Var;
        }
        int size = km1Var.size();
        ty2 ty2VarC = ((ty2) km1Var).c(size == 0 ? 10 : size * 2);
        g64.o(j, obj, ty2VarC);
        return ty2VarC;
    }
}
