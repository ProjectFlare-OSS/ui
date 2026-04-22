package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mn1 extends hp1 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(mn1.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;
    public final jn1 e;

    public mn1(jn1 jn1Var) {
        this.e = jn1Var;
    }

    @Override // defpackage.hp1
    public final boolean k() {
        return true;
    }

    @Override // defpackage.hp1
    public final void l(Throwable th) {
        if (f.compareAndSet(this, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
