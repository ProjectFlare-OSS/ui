package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fg {
    public static final xg0 a = xg0.M("k", "x", "y");

    public static eg a(rq1 rq1Var, f12 f12Var) {
        ArrayList arrayList = new ArrayList();
        if (rq1Var.K() == 1) {
            rq1Var.b();
            while (rq1Var.n()) {
                rq1 rq1Var2 = rq1Var;
                f12 f12Var2 = f12Var;
                arrayList.add(new zq2(f12Var2, fs1.b(rq1Var2, f12Var2, r74.c(), ke1.p, rq1Var.K() == 3, false)));
                rq1Var = rq1Var2;
                f12Var = f12Var2;
            }
            rq1Var.d();
            gs1.b(arrayList);
        } else {
            arrayList.add(new ds1(sq1.b(rq1Var, r74.c())));
        }
        return new eg(arrayList);
    }

    public static mg b(rq1 rq1Var, f12 f12Var) {
        rq1Var.c();
        eg egVarA = null;
        dg dgVarP = null;
        boolean z = false;
        dg dgVarP2 = null;
        while (rq1Var.K() != 4) {
            int iU = rq1Var.U(a);
            if (iU == 0) {
                egVarA = a(rq1Var, f12Var);
            } else if (iU != 1) {
                if (iU != 2) {
                    rq1Var.V();
                    rq1Var.W();
                } else if (rq1Var.K() == 6) {
                    rq1Var.W();
                    z = true;
                } else {
                    dgVarP = sg0.P(rq1Var, f12Var, true);
                }
            } else if (rq1Var.K() == 6) {
                rq1Var.W();
                z = true;
            } else {
                dgVarP2 = sg0.P(rq1Var, f12Var, true);
            }
        }
        rq1Var.e();
        if (z) {
            f12Var.a("Lottie doesn't support expressions.");
        }
        return egVarA != null ? egVarA : new gg(dgVarP2, dgVarP);
    }
}
