package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.RejectedExecutionException;
import org.chromium.net.CronetException;
import org.chromium.net.RequestFinishedInfo;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gf extends h63 {
    public static final String g = h63.class.getSimpleName();
    public static boolean h;

    public static void a(te teVar, String str, Collection collection, q84 q84Var, int i, xf xfVar, CronetException cronetException) {
        gf gfVar = new gf(str, collection, new tg0(), i, xfVar, cronetException);
        teVar.getClass();
        ArrayList arrayList = new ArrayList();
        synchronized (teVar.b) {
            arrayList.addAll(teVar.b.values());
        }
        if (q84Var != null) {
            arrayList.add(q84Var);
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            q84 q84Var2 = (q84) obj;
            try {
                q84Var2.a.getExecutor().execute(new ma(3, q84Var2, gfVar));
            } catch (RejectedExecutionException e) {
                Log.e("HttpEngineWrapper", "Exception posting task to executor", e);
            }
        }
    }

    @Override // org.chromium.net.RequestFinishedInfo
    public final RequestFinishedInfo.Metrics getMetrics() {
        if (!h) {
            Log.i(g, "RequestFinishedInfo.getMetrics() is unsupported when HttpEngineNativeProvider is used. The Metrics object will return null values.");
            h = true;
        }
        return this.c;
    }
}
