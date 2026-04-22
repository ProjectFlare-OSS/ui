package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nq5 extends uj5 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nq5(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // defpackage.uj5
    public final void a() {
        switch (this.b) {
            case 0:
                synchronized (((ux5) this.c).f) {
                    try {
                        if (((ux5) this.c).k.get() > 0 && ((ux5) this.c).k.decrementAndGet() > 0) {
                            ((ux5) this.c).b.a("Leaving the connection open for other ongoing calls.", new Object[0]);
                            return;
                        }
                        ux5 ux5Var = (ux5) this.c;
                        if (ux5Var.m != null) {
                            ux5Var.b.a("Unbind from service.", new Object[0]);
                            ux5 ux5Var2 = (ux5) this.c;
                            ux5Var2.a.unbindService(ux5Var2.l);
                            ux5 ux5Var3 = (ux5) this.c;
                            ux5Var3.g = false;
                            ux5Var3.m = null;
                            ux5Var3.l = null;
                        }
                        ((ux5) this.c).c();
                        return;
                    } finally {
                    }
                }
            default:
                ux5 ux5Var4 = (ux5) ((n85) this.c).b;
                ux5Var4.b.a("unlinkToDeath", new Object[0]);
                ((b95) ux5Var4.m).a.unlinkToDeath(ux5Var4.j, 0);
                ux5Var4.m = null;
                ux5Var4.g = false;
                return;
        }
    }
}
