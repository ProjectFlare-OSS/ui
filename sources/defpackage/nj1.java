package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nj1 extends o1 {
    public final qj1 d;

    public nj1(qj1 qj1Var, int i) {
        super(qj1Var.size(), i);
        this.d = qj1Var;
    }

    @Override // defpackage.o1
    public final Object a(int i) {
        return this.d.get(i);
    }
}
