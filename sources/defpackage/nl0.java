package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nl0 implements vy {
    public final Executor a;
    public final vy b;

    public nl0(Executor executor, vy vyVar) {
        this.a = executor;
        this.b = vyVar;
    }

    @Override // defpackage.vy
    public final void b(bz bzVar) {
        this.b.b(new xg0(this, bzVar));
    }

    @Override // defpackage.vy
    public final void cancel() {
        this.b.cancel();
    }

    @Override // defpackage.vy
    public final vy clone() {
        return new nl0(this.a, this.b.clone());
    }

    @Override // defpackage.vy
    public final boolean d() {
        return this.b.d();
    }

    @Override // defpackage.vy
    public final s53 p() {
        return this.b.p();
    }
}
