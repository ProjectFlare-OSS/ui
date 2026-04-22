package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oq2 implements c13, au2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ oq2(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.au2
    public final Object c(String str, q81 q81Var, ge0 ge0Var) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return ((tq2) obj).c(str, q81Var, ge0Var);
            default:
                return ((hu2) obj).c(str, q81Var, ge0Var);
        }
    }

    @Override // defpackage.c13
    public final lb3 d() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return ((tq2) obj).b;
            default:
                return ((hu2) obj).b;
        }
    }
}
