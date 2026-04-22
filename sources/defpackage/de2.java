package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class de2 {
    public o14 a;
    public boolean b;

    public final void a() {
        o14 o14Var = this.a;
        if (o14Var == null) {
            xw.p("This input is not added to any dispatcher.");
            return;
        }
        if (!this.b) {
            o14Var.q(this, null);
        }
        ee2 ee2Var = (ee2) o14Var.c;
        g7 g7Var = (g7) o14Var.b;
        ee2Var.getClass();
        if (equals(ee2Var.h) && -1 == ee2Var.g) {
            di2 di2VarC = ee2Var.f;
            if (di2VarC == null) {
                di2VarC = ee2Var.c(-1);
            }
            ee2Var.f = null;
            ee2Var.g = 0;
            ee2Var.h = null;
            if (di2VarC == null) {
                ((ii2) g7Var.b).a.run();
            } else {
                di2VarC.f.handleOnBackPressed();
            }
            zq3 zq3Var = ee2Var.a;
            fe2 fe2Var = fe2.k;
            zq3Var.getClass();
            zq3Var.j(null, fe2Var);
        }
        this.b = false;
    }

    public void b(boolean z) {
    }
}
