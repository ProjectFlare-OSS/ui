package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class cz1 extends ta4 {
    public static final p71 d = new p71(1);
    public final jp3 b = new jp3(0);
    public boolean c = false;

    @Override // defpackage.ta4
    public final void b() {
        jp3 jp3Var = this.b;
        int i = jp3Var.c;
        for (int i2 = 0; i2 < i; i2++) {
            az1 az1Var = (az1) jp3Var.f(i2);
            g15 g15Var = az1Var.l;
            g15Var.a();
            g15Var.c = true;
            bz1 bz1Var = az1Var.n;
            if (bz1Var != null) {
                az1Var.i(bz1Var);
            }
            az1 az1Var2 = g15Var.a;
            if (az1Var2 == null) {
                xw.p("No listener register");
                return;
            }
            if (az1Var2 != az1Var) {
                xw.l("Attempting to unregister the wrong listener");
                return;
            }
            g15Var.a = null;
            if (bz1Var != null) {
                boolean z = bz1Var.b;
            }
            g15Var.d = true;
            g15Var.b = false;
            g15Var.c = false;
            g15Var.e = false;
        }
        int i3 = jp3Var.c;
        Object[] objArr = jp3Var.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        jp3Var.c = 0;
    }
}
