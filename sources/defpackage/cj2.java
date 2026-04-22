package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cj2 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ mj2 b;

    public /* synthetic */ cj2(mj2 mj2Var, int i) {
        this.a = i;
        this.b = mj2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        mj2 mj2Var = this.b;
        switch (i) {
            case 0:
                mj2Var.g(true);
                break;
            default:
                Log.i("OpOutputChooserDialog", " CheckActiveDevice again");
                mj2Var.n = null;
                mj2Var.g(false);
                break;
        }
    }
}
