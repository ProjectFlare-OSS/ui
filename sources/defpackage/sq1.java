package defpackage;

import android.graphics.Color;
import android.graphics.PointF;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sq1 {
    public static final xg0 a = xg0.M("x", "y");

    public static int a(kq1 kq1Var) {
        kq1Var.b();
        int iQ = (int) (kq1Var.q() * 255.0d);
        int iQ2 = (int) (kq1Var.q() * 255.0d);
        int iQ3 = (int) (kq1Var.q() * 255.0d);
        while (kq1Var.n()) {
            kq1Var.W();
        }
        kq1Var.d();
        return Color.argb(255, iQ, iQ2, iQ3);
    }

    public static PointF b(kq1 kq1Var, float f) {
        int iQ = nm4.q(kq1Var.K());
        if (iQ == 0) {
            kq1Var.b();
            float fQ = (float) kq1Var.q();
            float fQ2 = (float) kq1Var.q();
            while (kq1Var.K() != 2) {
                kq1Var.W();
            }
            kq1Var.d();
            return new PointF(fQ * f, fQ2 * f);
        }
        if (iQ != 2) {
            if (iQ != 6) {
                xw.l("Unknown point starts with ".concat(nm4.s(kq1Var.K())));
                return null;
            }
            float fQ3 = (float) kq1Var.q();
            float fQ4 = (float) kq1Var.q();
            while (kq1Var.n()) {
                kq1Var.W();
            }
            return new PointF(fQ3 * f, fQ4 * f);
        }
        kq1Var.c();
        float fD = 0.0f;
        float fD2 = 0.0f;
        while (kq1Var.n()) {
            int iU = kq1Var.U(a);
            if (iU == 0) {
                fD = d(kq1Var);
            } else if (iU != 1) {
                kq1Var.V();
                kq1Var.W();
            } else {
                fD2 = d(kq1Var);
            }
        }
        kq1Var.e();
        return new PointF(fD * f, fD2 * f);
    }

    public static ArrayList c(kq1 kq1Var, float f) {
        ArrayList arrayList = new ArrayList();
        kq1Var.b();
        while (kq1Var.K() == 1) {
            kq1Var.b();
            arrayList.add(b(kq1Var, f));
            kq1Var.d();
        }
        kq1Var.d();
        return arrayList;
    }

    public static float d(kq1 kq1Var) {
        int iK = kq1Var.K();
        int iQ = nm4.q(iK);
        if (iQ != 0) {
            if (iQ == 6) {
                return (float) kq1Var.q();
            }
            xw.l("Unknown value for token of type ".concat(nm4.s(iK)));
            return 0.0f;
        }
        kq1Var.b();
        float fQ = (float) kq1Var.q();
        while (kq1Var.n()) {
            kq1Var.W();
        }
        kq1Var.d();
        return fQ;
    }
}
