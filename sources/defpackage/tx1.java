package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tx1 {
    public static jm1 a(Object obj, long j) {
        jm1 jm1Var = (jm1) e64.c.i(obj, j);
        if (((e2) jm1Var).a) {
            return jm1Var;
        }
        int size = jm1Var.size();
        jm1 jm1VarN = jm1Var.n(size == 0 ? 10 : size * 2);
        e64.p(j, obj, jm1VarN);
        return jm1VarN;
    }
}
