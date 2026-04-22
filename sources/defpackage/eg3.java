package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class eg3 extends cf3 {
    public final /* synthetic */ AtomicReferenceArray e;

    public eg3(long j, eg3 eg3Var, int i) {
        super(j, eg3Var, i);
        this.e = new AtomicReferenceArray(dg3.f);
    }

    @Override // defpackage.cf3
    public final int g() {
        return dg3.f;
    }

    @Override // defpackage.cf3
    public final void h(int i, ye0 ye0Var) {
        this.e.set(i, dg3.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.c + ", hashCode=" + hashCode() + ']';
    }
}
