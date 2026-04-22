package defpackage;

import org.chromium.net.UrlResponseInfo;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class to1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ uo1 b;
    public final /* synthetic */ UrlResponseInfo c;

    public /* synthetic */ to1(uo1 uo1Var, UrlResponseInfo urlResponseInfo, int i) {
        this.a = i;
        this.b = uo1Var;
        this.c = urlResponseInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        UrlResponseInfo urlResponseInfo = this.c;
        uo1 uo1Var = this.b;
        switch (i) {
            case 0:
                xo1 xo1Var = uo1Var.d;
                try {
                    uo1Var.a.onCanceled(xo1Var, urlResponseInfo);
                } catch (Exception e) {
                    xo1.a(xo1Var, "onCanceled", e);
                }
                uo1Var.d();
                xo1Var.s.e.decrementAndGet();
                break;
            default:
                xo1 xo1Var2 = uo1Var.d;
                try {
                    uo1Var.a.onSucceeded(xo1Var2, urlResponseInfo);
                } catch (Exception e2) {
                    xo1.a(xo1Var2, "onSucceded", e2);
                }
                uo1Var.d();
                xo1Var2.s.e.decrementAndGet();
                break;
        }
    }
}
