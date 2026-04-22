package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y01 implements vp {
    public static final AtomicReference a = new AtomicReference();

    @Override // defpackage.vp
    public final void a(boolean z) {
        synchronized (a11.k) {
            try {
                ArrayList arrayList = new ArrayList(a11.l.values());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    a11 a11Var = (a11) obj;
                    if (a11Var.e.get()) {
                        Log.d("FirebaseApp", "Notifying background state change listeners.");
                        Iterator it = a11Var.i.iterator();
                        while (it.hasNext()) {
                            a11 a11Var2 = ((x01) it.next()).a;
                            if (!z) {
                                ((zl0) a11Var2.h.get()).b();
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
