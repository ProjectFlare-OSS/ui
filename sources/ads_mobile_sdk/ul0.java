package ads_mobile_sdk;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ul0 {
    public static final /* synthetic */ ul0 a;
    public static final defpackage.fq1 b;

    static {
        Double dValueOf = Double.valueOf(0.5d);
        a = new ul0();
        defpackage.fq1 fq1Var = new defpackage.fq1();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            fq1Var.u(1, "4");
            fq1Var.u(1, "5");
            fq1Var.u(dValueOf, "6");
            fq1Var.u(dValueOf, "9");
            fq1Var.u(0, "0");
            fq1Var.u(0, "2");
            fq1Var.u(0, "3");
            fq1Var.u(0, "7");
            fq1Var.u(-1, "12");
            fq1Var.u(-1, "1");
            if (i >= 33) {
                fq1Var.u(-1, "14");
            }
            fq1Var.u(-1, "13");
            if (i >= 35) {
                fq1Var.u(-1, "15");
                fq1Var.u(-1, "16");
            }
            fq1Var.u(-1, "8");
            fq1Var.u(-1, "10");
            fq1Var.u(-1, "11");
        }
        b = fq1Var;
    }
}
