package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a95 implements uu5, si2, oi2, ji2 {
    public final /* synthetic */ int a;
    public final Executor b;
    public final fe0 c;
    public final ey5 d;

    public /* synthetic */ a95(Executor executor, fe0 fe0Var, ey5 ey5Var, int i) {
        this.a = i;
        this.b = executor;
        this.c = fe0Var;
        this.d = ey5Var;
    }

    @Override // defpackage.uu5
    public final void a(gx3 gx3Var) {
        switch (this.a) {
            case 0:
                this.b.execute(new q85(20, this, gx3Var, false));
                break;
            default:
                this.b.execute(new t91(19, this, gx3Var, false));
                break;
        }
    }

    @Override // defpackage.ji2
    public void b() {
        this.d.p();
    }

    @Override // defpackage.oi2
    public void c(Exception exc) {
        this.d.o(exc);
    }

    @Override // defpackage.uu5
    public final void g() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // defpackage.si2
    public void onSuccess(Object obj) {
        this.d.m(obj);
    }
}
