package ads_mobile_sdk;

import android.app.AppOpsManager$OnOpActiveChangedListener;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p93 implements AppOpsManager$OnOpActiveChangedListener {
    public final /* synthetic */ q93 a;

    public p93(q93 q93Var) {
        this.a = q93Var;
    }

    public final void onOpActiveChanged(String str, int i, String str2, boolean z) {
        synchronized (this.a) {
            q93 q93Var = this.a;
            try {
                if (z) {
                    q93Var.a.getClass();
                    q93Var.d = System.currentTimeMillis();
                    this.a.g = true;
                } else {
                    q93Var.a.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    q93 q93Var2 = this.a;
                    long j = q93Var2.e;
                    if (j > 0 && jCurrentTimeMillis >= j) {
                        q93Var2.f = jCurrentTimeMillis - j;
                    }
                    q93Var2.g = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
