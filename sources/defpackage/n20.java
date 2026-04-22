package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n20 extends hp1 {
    public final /* synthetic */ int e;
    public final rz f;

    public /* synthetic */ n20(rz rzVar, int i) {
        this.e = i;
        this.f = rzVar;
    }

    @Override // defpackage.hp1
    public final boolean k() {
        switch (this.e) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // defpackage.hp1
    public final void l(Throwable th) {
        int i = this.e;
        rz rzVar = this.f;
        switch (i) {
            case 0:
                Throwable thR = rzVar.r(j());
                if (rzVar.x()) {
                    kp0 kp0Var = (kp0) rzVar.d;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kp0.h;
                    while (true) {
                        Object obj = atomicReferenceFieldUpdater.get(kp0Var);
                        n9 n9Var = z34.b;
                        if (um1.d(obj, n9Var)) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(kp0Var, n9Var, thR)) {
                                if (atomicReferenceFieldUpdater.get(kp0Var) != n9Var) {
                                }
                                break;
                            }
                        } else if (!(obj instanceof Throwable)) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(kp0Var, obj, null)) {
                                if (atomicReferenceFieldUpdater.get(kp0Var) != obj) {
                                }
                            }
                        }
                    }
                }
                rzVar.o(thR);
                if (!rzVar.x()) {
                    rzVar.p();
                }
                break;
            default:
                rzVar.resumeWith(y44.a);
                break;
        }
    }
}
