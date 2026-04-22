package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public interface li1 {
    default void a(ki1 ki1Var) {
        jg jgVarB = b();
        jgVarB.getClass();
        jgVarB.e = ki1Var;
        jg jgVarB2 = b();
        jgVarB2.getClass();
        jgVarB2.d = ki1Var;
        sl2 sl2Var = (sl2) this;
        int iOrdinal = ki1Var.ordinal();
        if (iOrdinal == 0) {
            sl2Var.setIsLocked(true);
            return;
        }
        if (iOrdinal == 1) {
            sl2Var.setIsLocked(true);
        } else if (iOrdinal == 2) {
            sl2Var.setIsLocked(false);
        } else {
            ki4.a();
        }
    }

    jg b();
}
