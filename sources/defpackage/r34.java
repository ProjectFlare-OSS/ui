package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r34 extends pm1 {
    public final Callable c;
    public final /* synthetic */ s34 d;

    public r34(s34 s34Var, Callable callable) {
        this.d = s34Var;
        callable.getClass();
        this.c = callable;
    }

    @Override // defpackage.pm1
    public final void a(Throwable th) {
        this.d.n(th);
    }

    @Override // defpackage.pm1
    public final void b(Object obj) {
        this.d.m(obj);
    }

    @Override // defpackage.pm1
    public final boolean d() {
        return this.d.isDone();
    }

    @Override // defpackage.pm1
    public final Object e() {
        return this.c.call();
    }

    @Override // defpackage.pm1
    public final String f() {
        return this.c.toString();
    }
}
