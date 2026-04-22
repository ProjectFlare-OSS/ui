package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rm implements z64 {
    public final AtomicReference a;

    public rm() {
        this.a = new AtomicReference(null);
    }

    @Override // defpackage.z64
    public void c(o55 o55Var) {
        this.a.set(o55Var);
    }

    public /* synthetic */ rm(AtomicReference atomicReference) {
        this.a = atomicReference;
    }
}
