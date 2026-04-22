package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ln0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ nn0 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ b93 d;

    public /* synthetic */ ln0(nn0 nn0Var, Runnable runnable, b93 b93Var, int i) {
        this.a = i;
        this.b = nn0Var;
        this.c = runnable;
        this.d = b93Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        final b93 b93Var = this.d;
        final Runnable runnable = this.c;
        nn0 nn0Var = this.b;
        switch (i) {
            case 0:
                final int i2 = 0;
                nn0Var.a.execute(new Runnable() { // from class: jn0
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        int i3 = i2;
                        b93 b93Var2 = b93Var;
                        Runnable runnable2 = runnable;
                        switch (i3) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((pn0) b93Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((pn0) b93Var2.b).l(e2);
                                    return;
                                }
                            default:
                                pn0 pn0Var = (pn0) b93Var2.b;
                                try {
                                    runnable2.run();
                                    pn0Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    pn0Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                final int i3 = 2;
                nn0Var.a.execute(new Runnable() { // from class: jn0
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        int i32 = i3;
                        b93 b93Var2 = b93Var;
                        Runnable runnable2 = runnable;
                        switch (i32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((pn0) b93Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((pn0) b93Var2.b).l(e2);
                                    return;
                                }
                            default:
                                pn0 pn0Var = (pn0) b93Var2.b;
                                try {
                                    runnable2.run();
                                    pn0Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    pn0Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                final int i4 = 1;
                nn0Var.a.execute(new Runnable() { // from class: jn0
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        int i32 = i4;
                        b93 b93Var2 = b93Var;
                        Runnable runnable2 = runnable;
                        switch (i32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((pn0) b93Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((pn0) b93Var2.b).l(e2);
                                    return;
                                }
                            default:
                                pn0 pn0Var = (pn0) b93Var2.b;
                                try {
                                    runnable2.run();
                                    pn0Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    pn0Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
