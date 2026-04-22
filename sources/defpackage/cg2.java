package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cg2 extends k0 implements ep1 {
    public static final cg2 b = new cg2(tx.y);

    @Override // defpackage.ep1
    public final boolean K() {
        return false;
    }

    @Override // defpackage.ep1
    public final vp0 M(q81 q81Var) {
        return dg2.a;
    }

    @Override // defpackage.ep1
    public final boolean b() {
        return true;
    }

    @Override // defpackage.ep1
    public final void c(CancellationException cancellationException) {
    }

    @Override // defpackage.ep1
    public final vp0 h(boolean z, boolean z2, jn1 jn1Var) {
        return dg2.a;
    }

    @Override // defpackage.ep1
    public final boolean isCancelled() {
        return false;
    }

    @Override // defpackage.ep1
    public final p20 n(lp1 lp1Var) {
        return dg2.a;
    }

    @Override // defpackage.ep1
    public final Object p(ee0 ee0Var) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // defpackage.ep1
    public final CancellationException q() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // defpackage.ep1
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }
}
