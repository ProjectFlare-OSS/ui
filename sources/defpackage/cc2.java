package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cc2 {
    public static final cc2 b = new cc2();
    public static final bc2 c = new bc2();
    public final AtomicReference a = new AtomicReference();

    public final bc2 a() {
        bc2 bc2Var = (bc2) this.a.get();
        return bc2Var == null ? c : bc2Var;
    }
}
