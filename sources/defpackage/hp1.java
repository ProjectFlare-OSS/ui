package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hp1 extends uz1 implements vp0, yj1 {
    public lp1 d;

    @Override // defpackage.vp0
    public final void a() {
        lp1 lp1VarJ = j();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = lp1.a;
            Object obj = atomicReferenceFieldUpdater.get(lp1VarJ);
            if (obj instanceof hp1) {
                if (obj != this) {
                    return;
                }
                wv0 wv0Var = jw.h;
                while (!atomicReferenceFieldUpdater.compareAndSet(lp1VarJ, obj, wv0Var)) {
                    if (atomicReferenceFieldUpdater.get(lp1VarJ) != obj) {
                        break;
                    }
                }
                return;
            }
            if (!(obj instanceof yj1) || ((yj1) obj).d() == null) {
                return;
            }
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = uz1.a;
                Object obj2 = atomicReferenceFieldUpdater2.get(this);
                if (obj2 instanceof i53) {
                    return;
                }
                if (obj2 == this) {
                    return;
                }
                obj2.getClass();
                uz1 uz1Var = (uz1) obj2;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = uz1.c;
                i53 i53Var = (i53) atomicReferenceFieldUpdater3.get(uz1Var);
                if (i53Var == null) {
                    i53Var = new i53(uz1Var);
                    atomicReferenceFieldUpdater3.set(uz1Var, i53Var);
                }
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj2, i53Var)) {
                    if (atomicReferenceFieldUpdater2.get(this) != obj2) {
                        break;
                    }
                }
                uz1Var.f();
                return;
            }
        }
    }

    @Override // defpackage.yj1
    public final boolean b() {
        return true;
    }

    @Override // defpackage.yj1
    public final ag2 d() {
        return null;
    }

    public ep1 getParent() {
        return j();
    }

    public final lp1 j() {
        lp1 lp1Var = this.d;
        if (lp1Var != null) {
            return lp1Var;
        }
        um1.w("job");
        throw null;
    }

    public abstract boolean k();

    public abstract void l(Throwable th);

    @Override // defpackage.uz1
    public final String toString() {
        return getClass().getSimpleName() + '@' + ll0.w(this) + "[job@" + ll0.w(j()) + ']';
    }
}
