package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bg5 implements uu5, si2, oi2, ji2 {
    public final /* synthetic */ int a;
    public final Executor b;
    public final Object c;
    public Object d;

    public bg5(Executor executor, ji2 ji2Var) {
        this.a = 0;
        this.c = new Object();
        this.b = executor;
        this.d = ji2Var;
    }

    @Override // defpackage.uu5
    public final void a(gx3 gx3Var) {
        boolean z = false;
        switch (this.a) {
            case 0:
                if (((ey5) gx3Var).d) {
                    synchronized (this.c) {
                        try {
                            if (((ji2) this.d) != null) {
                                this.b.execute(new wz4(8, this));
                            }
                        } finally {
                        }
                    }
                    return;
                }
                return;
            case 1:
                synchronized (this.c) {
                    try {
                        if (((ki2) this.d) == null) {
                            return;
                        }
                        this.b.execute(new t91(21, this, gx3Var, z));
                        return;
                    } finally {
                    }
                }
            case 2:
                if (gx3Var.i() || ((ey5) gx3Var).d) {
                    return;
                }
                synchronized (this.c) {
                    try {
                        if (((oi2) this.d) != null) {
                            this.b.execute(new t91(23, this, gx3Var, z));
                        }
                    } finally {
                    }
                }
                return;
            case 3:
                if (gx3Var.i()) {
                    synchronized (this.c) {
                        try {
                            if (((si2) this.d) != null) {
                                this.b.execute(new q85(29, this, gx3Var, z));
                            }
                        } finally {
                        }
                    }
                    return;
                }
                return;
            default:
                this.b.execute(new yp5(4, this, gx3Var));
                return;
        }
    }

    @Override // defpackage.ji2
    public void b() {
        ((ey5) this.d).p();
    }

    @Override // defpackage.oi2
    public void c(Exception exc) {
        ((ey5) this.d).o(exc);
    }

    @Override // defpackage.uu5
    public final void g() {
        switch (this.a) {
            case 0:
                synchronized (this.c) {
                    this.d = null;
                    break;
                }
                return;
            case 1:
                synchronized (this.c) {
                    this.d = null;
                    break;
                }
                return;
            case 2:
                synchronized (this.c) {
                    this.d = null;
                    break;
                }
                return;
            case 3:
                synchronized (this.c) {
                    this.d = null;
                    break;
                }
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // defpackage.si2
    public void onSuccess(Object obj) {
        ((ey5) this.d).m(obj);
    }

    public bg5(Executor executor, ki2 ki2Var) {
        this.a = 1;
        this.c = new Object();
        this.b = executor;
        this.d = ki2Var;
    }

    public bg5(Executor executor, oi2 oi2Var) {
        this.a = 2;
        this.c = new Object();
        this.b = executor;
        this.d = oi2Var;
    }

    public bg5(Executor executor, si2 si2Var) {
        this.a = 3;
        this.c = new Object();
        this.b = executor;
        this.d = si2Var;
    }

    public bg5(Executor executor, du3 du3Var, ey5 ey5Var) {
        this.a = 4;
        this.b = executor;
        this.c = du3Var;
        this.d = ey5Var;
    }
}
