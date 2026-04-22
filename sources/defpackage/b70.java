package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b70 extends pm1 {
    public final ep0 c = ep0.a;
    public final /* synthetic */ c70 d;
    public final mw4 e;
    public final /* synthetic */ c70 f;

    public b70(c70 c70Var, mw4 mw4Var) {
        this.f = c70Var;
        this.d = c70Var;
        this.e = mw4Var;
    }

    @Override // defpackage.pm1
    public final void a(Throwable th) {
        c70 c70Var = this.d;
        c70Var.p = null;
        if (th instanceof ExecutionException) {
            c70Var.n(((ExecutionException) th).getCause());
        } else if (th instanceof CancellationException) {
            c70Var.cancel(false);
        } else {
            c70Var.n(th);
        }
    }

    @Override // defpackage.pm1
    public final void b(Object obj) {
        this.d.p = null;
        this.f.m(obj);
    }

    @Override // defpackage.pm1
    public final boolean d() {
        return this.d.isDone();
    }

    @Override // defpackage.pm1
    public final Object e() {
        return this.e.call();
    }

    @Override // defpackage.pm1
    public final String f() {
        return this.e.toString();
    }
}
