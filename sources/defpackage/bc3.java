package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bc3 implements ku1, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(bc3.class, Object.class, "b");
    public volatile o81 a;
    public volatile Object b;

    @Override // defpackage.ku1
    public final boolean a() {
        return this.b != tx.F;
    }

    @Override // defpackage.ku1
    public final Object getValue() {
        Object obj = this.b;
        tx txVar = tx.F;
        if (obj != txVar) {
            return obj;
        }
        o81 o81Var = this.a;
        if (o81Var != null) {
            Object objInvoke = o81Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, txVar, objInvoke)) {
                if (atomicReferenceFieldUpdater.get(this) != txVar) {
                }
            }
            this.a = null;
            return objInvoke;
        }
        return this.b;
    }

    public final String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
