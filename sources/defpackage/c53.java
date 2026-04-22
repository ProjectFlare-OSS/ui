package defpackage;

import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c53 implements vp {
    public static final AtomicReference a = new AtomicReference();

    @Override // defpackage.vp
    public final void a(boolean z) {
        Random random = d53.j;
        synchronized (d53.class) {
            Iterator it = d53.k.values().iterator();
            while (it.hasNext()) {
                ((k11) it.next()).c(z);
            }
        }
    }
}
