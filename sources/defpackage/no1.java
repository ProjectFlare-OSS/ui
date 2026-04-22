package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class no1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ xo1 b;
    public final /* synthetic */ yo1 c;

    public /* synthetic */ no1(xo1 xo1Var, yo1 yo1Var, int i) {
        this.a = i;
        this.b = xo1Var;
        this.c = yo1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        yo1 yo1Var = this.c;
        xo1 xo1Var = this.b;
        switch (i) {
            case 0:
                try {
                    yo1Var.mo20run();
                } catch (Throwable th) {
                    xo1Var.c(new jc("Exception received from UploadDataProvider", th));
                }
                break;
            case 1:
                try {
                    yo1Var.mo20run();
                } catch (Throwable th2) {
                    xo1Var.d(new po1(xo1Var, 1), "enterUserErrorState");
                    xo1Var.c(new jc("Exception received from UrlRequest.Callback", th2));
                    return;
                }
                break;
            default:
                try {
                    yo1Var.mo20run();
                } catch (Throwable th3) {
                    xo1Var.c(new ue("System error", th3));
                    return;
                }
                break;
        }
    }
}
