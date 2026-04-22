package ads_mobile_sdk;

import defpackage.sq4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i43 implements Runnable {
    public final /* synthetic */ l43 a;

    public i43(l43 l43Var) {
        this.a = l43Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sw2 sw2Var = this.a.e;
        sw2Var.b.a(new sq4(sw2Var));
    }
}
