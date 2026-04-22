package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ta4 {
    public final ua4 a = new ua4();

    public final void a() {
        ua4 ua4Var = this.a;
        if (ua4Var != null && !ua4Var.d) {
            ua4Var.d = true;
            synchronized (ua4Var.a) {
                try {
                    Iterator it = ua4Var.b.values().iterator();
                    while (it.hasNext()) {
                        ua4.a((AutoCloseable) it.next());
                    }
                    Iterator it2 = ua4Var.c.iterator();
                    while (it2.hasNext()) {
                        ua4.a((AutoCloseable) it2.next());
                    }
                    ua4Var.c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        b();
    }

    public void b() {
    }
}
