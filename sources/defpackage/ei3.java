package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ei3 implements j31, n91 {
    public final /* synthetic */ AtomicReference a;

    public ei3(AtomicReference atomicReference) {
        this.a = atomicReference;
    }

    @Override // defpackage.n91
    public final a91 a() {
        return new r6(2, this.a, AtomicReference.class, "set", "set(Ljava/lang/Object;)V", 4);
    }

    @Override // defpackage.j31
    public final Object emit(Object obj, ee0 ee0Var) {
        this.a.set((dh3) obj);
        return y44.a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof j31) && (obj instanceof n91)) {
            return a().equals(((n91) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return a().hashCode();
    }
}
