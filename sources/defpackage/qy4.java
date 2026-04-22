package defpackage;

import ads_mobile_sdk.b33;
import ads_mobile_sdk.c33;
import android.os.SystemClock;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qy4 extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        WeakHashMap weakHashMap = c33.a;
        b33 b33Var = new b33(null, SystemClock.currentThreadTimeMillis(), null);
        Thread threadCurrentThread = Thread.currentThread();
        WeakHashMap weakHashMap2 = c33.a;
        synchronized (weakHashMap2) {
        }
        return b33Var;
    }
}
