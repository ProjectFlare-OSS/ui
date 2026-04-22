package defpackage;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oa extends z34 {
    public final AtomicReferenceFieldUpdater f;
    public final AtomicIntegerFieldUpdater g;

    public oa(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
        this.f = atomicReferenceFieldUpdater;
        this.g = atomicIntegerFieldUpdater;
    }

    @Override // defpackage.z34
    public final void k(na naVar, Set set) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f;
            if (atomicReferenceFieldUpdater.compareAndSet(naVar, null, set)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(naVar) == null);
    }

    @Override // defpackage.z34
    public final int p(na naVar) {
        return this.g.decrementAndGet(naVar);
    }
}
