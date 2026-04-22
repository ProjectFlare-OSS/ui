package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hc0 implements hg3 {
    public final AtomicReference a;

    public hc0(hg3 hg3Var) {
        this.a = new AtomicReference(hg3Var);
    }

    @Override // defpackage.hg3
    public final Iterator iterator() {
        hg3 hg3Var = (hg3) this.a.getAndSet(null);
        if (hg3Var != null) {
            return hg3Var.iterator();
        }
        xw.p("This sequence can be consumed only once.");
        return null;
    }
}
