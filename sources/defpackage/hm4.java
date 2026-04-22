package defpackage;

import ads_mobile_sdk.fe1;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hm4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ fe1 b;

    public /* synthetic */ hm4(fe1 fe1Var, int i) {
        this.a = i;
        this.b = fe1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        fe1 fe1Var = this.b;
        switch (i) {
            case 0:
                fe1Var.c();
                break;
            default:
                fe1Var.b();
                break;
        }
    }
}
