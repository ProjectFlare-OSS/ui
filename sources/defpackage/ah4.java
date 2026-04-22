package defpackage;

import android.os.Trace;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ah4 implements u90, yv1 {
    public final ed a;
    public final ca0 b;
    public boolean c;
    public tv1 d;
    public e91 e = a90.a;

    public ah4(ed edVar, ca0 ca0Var) {
        this.a = edVar;
        this.b = ca0Var;
    }

    public final void a() {
        if (!this.c) {
            this.c = true;
            this.a.getView().setTag(R.id.wrapped_composition_tag, null);
            tv1 tv1Var = this.d;
            if (tv1Var != null) {
                tv1Var.b(this);
            }
        }
        ca0 ca0Var = this.b;
        synchronized (ca0Var.d) {
            try {
                if (ca0Var.t.F) {
                    su2.b("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (ca0Var.u != 3) {
                    ca0Var.u = 3;
                    h10 h10Var = ca0Var.t.L;
                    if (h10Var != null) {
                        ca0Var.e(h10Var);
                    }
                    int i = 0;
                    boolean z = ca0Var.f.b > 0;
                    if (z || !ca0Var.e.a.g()) {
                        x43 x43Var = ca0Var.s;
                        try {
                            x43Var.g(ca0Var.e, ca0Var.t.s());
                            if (z) {
                                rn3 rn3VarD = ca0Var.f.d();
                                try {
                                    rn3VarD.n(rn3VarD.t, new r90(i, ca0Var.s));
                                    rn3VarD.G();
                                    rn3VarD.e(true);
                                    ca0Var.b.n();
                                    ca0Var.b.l();
                                    x43Var.e();
                                } catch (Throwable th) {
                                    rn3VarD.e(false);
                                    throw th;
                                }
                            }
                            x43Var.d();
                            x43Var.c();
                        } catch (Throwable th2) {
                            x43Var.c();
                            throw th2;
                        }
                    }
                    q90 q90Var = ca0Var.t;
                    q90Var.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        q90Var.b.getClass();
                        q90Var.E.clear();
                        q90Var.s.clear();
                        q90Var.e.o.G();
                        q90Var.v = null;
                        q90Var.a.n();
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        ca0Var.a.r(ca0Var);
    }

    @Override // defpackage.yv1
    public final void d(bw1 bw1Var, rv1 rv1Var) {
        if (rv1Var == rv1.ON_DESTROY) {
            a();
        } else {
            if (rv1Var != rv1.ON_CREATE || this.c) {
                return;
            }
            f(this.e);
        }
    }

    public final void f(e91 e91Var) {
        this.a.setOnViewTreeOwnersAvailable(new xd(7, this, e91Var));
    }
}
