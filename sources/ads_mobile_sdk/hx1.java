package ads_mobile_sdk;

import android.os.AsyncTask;
import defpackage.in4;
import defpackage.qm4;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hx1 extends AsyncTask {
    public qm4 a;
    public final in4 b;

    public hx1(sw2 sw2Var) {
        this.b = sw2Var;
    }

    public final void a(ThreadPoolExecutor threadPoolExecutor) {
        executeOnExecutor(threadPoolExecutor, new Object[0]);
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(String str) {
        qm4 qm4Var = this.a;
        if (qm4Var != null) {
            ix1 ix1Var = (ix1) qm4Var;
            ix1Var.c = null;
            ix1Var.a();
        }
    }
}
