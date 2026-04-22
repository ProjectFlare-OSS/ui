package defpackage;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r61 extends h04 {
    public h04 e;

    public r61(h04 h04Var) {
        h04Var.getClass();
        this.e = h04Var;
    }

    @Override // defpackage.h04
    public final h04 a() {
        return this.e.a();
    }

    @Override // defpackage.h04
    public final h04 b() {
        return this.e.b();
    }

    @Override // defpackage.h04
    public final long c() {
        return this.e.c();
    }

    @Override // defpackage.h04
    public final h04 d(long j) {
        return this.e.d(j);
    }

    @Override // defpackage.h04
    public final boolean e() {
        return this.e.e();
    }

    @Override // defpackage.h04
    public final void f() throws InterruptedIOException {
        this.e.f();
    }

    @Override // defpackage.h04
    public final h04 g(long j) {
        TimeUnit.MILLISECONDS.getClass();
        return this.e.g(j);
    }
}
