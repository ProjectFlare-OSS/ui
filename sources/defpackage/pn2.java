package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pn2 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ eo2 b;

    public /* synthetic */ pn2(eo2 eo2Var, int i) {
        this.a = i;
        this.b = eo2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        eo2 eo2Var = this.b;
        switch (i) {
            case 0:
                eo2Var.q();
                break;
            case 1:
                zp zpVar = eo2Var.j;
                zpVar.d.post(new xp(zpVar, 2));
                break;
            case 2:
                eo2Var.e(null);
                break;
            default:
                eo2Var.b.performGlobalAction(9);
                break;
        }
    }
}
