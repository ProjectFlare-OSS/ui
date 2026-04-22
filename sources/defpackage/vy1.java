package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vy1 {
    public final ch2 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ wb2 d;

    public vy1(wb2 wb2Var, ch2 ch2Var) {
        this.d = wb2Var;
        this.a = ch2Var;
    }

    public final void a(boolean z) {
        if (z == this.b) {
            return;
        }
        this.b = z;
        int i = z ? 1 : -1;
        wb2 wb2Var = this.d;
        int i2 = wb2Var.c;
        wb2Var.c = i + i2;
        if (!wb2Var.d) {
            wb2Var.d = true;
            while (true) {
                try {
                    int i3 = wb2Var.c;
                    if (i2 == i3) {
                        break;
                    }
                    boolean z2 = i2 == 0 && i3 > 0;
                    boolean z3 = i2 > 0 && i3 == 0;
                    if (z2) {
                        wb2Var.f();
                    } else if (z3) {
                        wb2Var.g();
                    }
                    i2 = i3;
                } catch (Throwable th) {
                    wb2Var.d = false;
                    throw th;
                }
            }
            wb2Var.d = false;
        }
        if (this.b) {
            wb2Var.c(this);
        }
    }

    public void f() {
    }

    public boolean g(bw1 bw1Var) {
        return false;
    }

    public abstract boolean h();
}
