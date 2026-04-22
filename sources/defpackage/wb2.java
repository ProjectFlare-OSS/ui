package defpackage;

import android.os.Looper;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class wb2 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final zb3 b = new zb3();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final cd j;

    public wb2() {
        Object obj = k;
        this.f = obj;
        this.j = new cd(17, this);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        if (nl.E().F()) {
            return;
        }
        xw.p(s82.q("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(vy1 vy1Var) {
        if (vy1Var.b) {
            if (!vy1Var.h()) {
                vy1Var.a(false);
                return;
            }
            int i = vy1Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            vy1Var.c = i2;
            vy1Var.a.b(this.e);
        }
    }

    public final void c(vy1 vy1Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (vy1Var != null) {
                b(vy1Var);
                vy1Var = null;
            } else {
                zb3 zb3Var = this.b;
                zb3Var.getClass();
                xb3 xb3Var = new xb3(zb3Var);
                zb3Var.c.put(xb3Var, Boolean.FALSE);
                while (xb3Var.hasNext()) {
                    b((vy1) ((Map.Entry) xb3Var.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final Object d() {
        Object obj = this.e;
        if (obj != k) {
            return obj;
        }
        return null;
    }

    public final void e(bw1 bw1Var, ch2 ch2Var) {
        Object obj;
        a("observe");
        if (((dw1) bw1Var.getLifecycle()).d == sv1.a) {
            return;
        }
        uy1 uy1Var = new uy1(this, bw1Var, ch2Var);
        zb3 zb3Var = this.b;
        wb3 wb3VarA = zb3Var.a(ch2Var);
        if (wb3VarA != null) {
            obj = wb3VarA.b;
        } else {
            wb3 wb3Var = new wb3(ch2Var, uy1Var);
            zb3Var.d++;
            wb3 wb3Var2 = zb3Var.b;
            if (wb3Var2 == null) {
                zb3Var.a = wb3Var;
                zb3Var.b = wb3Var;
            } else {
                wb3Var2.c = wb3Var;
                wb3Var.d = wb3Var2;
                zb3Var.b = wb3Var;
            }
            obj = null;
        }
        vy1 vy1Var = (vy1) obj;
        if (vy1Var != null && !vy1Var.g(bw1Var)) {
            xw.l("Cannot add the same observer with different lifecycles");
        } else {
            if (vy1Var != null) {
                return;
            }
            bw1Var.getLifecycle().a(uy1Var);
        }
    }

    public void f() {
    }

    public void g() {
    }

    public final void h(Object obj) {
        boolean z;
        synchronized (this.a) {
            z = this.f == k;
            this.f = obj;
        }
        if (z) {
            nl nlVarE = nl.E();
            cd cdVar = this.j;
            vm0 vm0Var = nlVarE.k;
            if (vm0Var.m == null) {
                synchronized (vm0Var.k) {
                    try {
                        if (vm0Var.m == null) {
                            vm0Var.m = vm0.E(Looper.getMainLooper());
                        }
                    } finally {
                    }
                }
            }
            vm0Var.m.post(cdVar);
        }
    }

    public void i(ch2 ch2Var) {
        a("removeObserver");
        vy1 vy1Var = (vy1) this.b.b(ch2Var);
        if (vy1Var == null) {
            return;
        }
        vy1Var.f();
        vy1Var.a(false);
    }

    public void j(Object obj) {
        a("setValue");
        this.g++;
        this.e = obj;
        c(null);
    }
}
