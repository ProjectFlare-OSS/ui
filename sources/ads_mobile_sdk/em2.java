package ads_mobile_sdk;

import defpackage.hx3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class em2 implements Runnable {
    public final hx3 a;

    public em2() {
        this.a = null;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e) {
            hx3 hx3Var = this.a;
            if (hx3Var != null) {
                hx3Var.b(e);
            }
        }
    }

    public em2(hx3 hx3Var) {
        this.a = hx3Var;
    }
}
