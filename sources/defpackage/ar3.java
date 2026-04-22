package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ar3 extends r2 {
    public final AtomicReference a = new AtomicReference(null);

    @Override // defpackage.r2
    public final boolean a(q2 q2Var) {
        AtomicReference atomicReference = this.a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(rd.l);
        return true;
    }

    @Override // defpackage.r2
    public final ee0[] b(q2 q2Var) {
        this.a.set(null);
        return w22.d;
    }
}
