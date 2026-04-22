package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rs3 extends v71 {
    @Override // defpackage.p23
    public final int a() {
        return 3;
    }

    @Override // defpackage.v71
    public final w61 t(int i) throws Exception {
        if (i == 0) {
            return new ai0();
        }
        if (i == 1) {
            return new fj0();
        }
        if (i == 2) {
            return new nh0();
        }
        throw new Exception(pk4.k(i, "Unexpected position: "));
    }
}
