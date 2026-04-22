package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d80 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ n80 b;

    public /* synthetic */ d80(n80 n80Var, int i) {
        this.a = i;
        this.b = n80Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        n80 n80Var = this.b;
        switch (i) {
            case 0:
                n80.e(n80Var);
                break;
            default:
                n80Var.invalidateOptionsMenu();
                break;
        }
    }
}
