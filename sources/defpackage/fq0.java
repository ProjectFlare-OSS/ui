package defpackage;

import android.graphics.PointF;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fq0 implements z74 {
    public static final fq0 a = new fq0();
    public static final xg0 b = xg0.M("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    @Override // defpackage.z74
    public final Object y(kq1 kq1Var, float f) {
        kq1Var.c();
        String strE = null;
        float fQ = 0.0f;
        float fQ2 = 0.0f;
        float fQ3 = 0.0f;
        float fQ4 = 0.0f;
        int iU = 0;
        int iA = 0;
        int iA2 = 0;
        boolean zP = true;
        int i = 3;
        String strE2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        while (kq1Var.n()) {
            switch (kq1Var.U(b)) {
                case 0:
                    strE = kq1Var.E();
                    break;
                case 1:
                    strE2 = kq1Var.E();
                    break;
                case 2:
                    fQ = (float) kq1Var.q();
                    break;
                case 3:
                    int iU2 = kq1Var.u();
                    i = (iU2 <= 2 && iU2 >= 0) ? nm4.u(3)[iU2] : 3;
                    break;
                case 4:
                    iU = kq1Var.u();
                    break;
                case 5:
                    fQ2 = (float) kq1Var.q();
                    break;
                case 6:
                    fQ3 = (float) kq1Var.q();
                    break;
                case 7:
                    iA = sq1.a(kq1Var);
                    break;
                case 8:
                    iA2 = sq1.a(kq1Var);
                    break;
                case 9:
                    fQ4 = (float) kq1Var.q();
                    break;
                case 10:
                    zP = kq1Var.p();
                    break;
                case 11:
                    kq1Var.b();
                    pointF = new PointF(((float) kq1Var.q()) * f, ((float) kq1Var.q()) * f);
                    kq1Var.d();
                    break;
                case 12:
                    kq1Var.b();
                    pointF = pointF;
                    pointF2 = new PointF(((float) kq1Var.q()) * f, ((float) kq1Var.q()) * f);
                    kq1Var.d();
                    break;
                default:
                    kq1Var.V();
                    kq1Var.W();
                    break;
            }
        }
        kq1Var.e();
        eq0 eq0Var = new eq0();
        eq0Var.a = strE;
        eq0Var.b = strE2;
        eq0Var.c = fQ;
        eq0Var.d = i;
        eq0Var.e = iU;
        eq0Var.f = fQ2;
        eq0Var.g = fQ3;
        eq0Var.h = iA;
        eq0Var.i = iA2;
        eq0Var.j = fQ4;
        eq0Var.k = zP;
        eq0Var.l = pointF;
        eq0Var.m = pointF2;
        return eq0Var;
    }
}
