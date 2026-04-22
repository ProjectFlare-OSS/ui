package defpackage;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ti3 implements z74 {
    public static final ti3 a = new ti3();
    public static final xg0 b = xg0.M("c", "v", "i", "o");

    @Override // defpackage.z74
    public final Object y(kq1 kq1Var, float f) {
        if (kq1Var.K() == 1) {
            kq1Var.b();
        }
        kq1Var.c();
        ArrayList arrayListC = null;
        ArrayList arrayListC2 = null;
        ArrayList arrayListC3 = null;
        boolean zP = false;
        while (kq1Var.n()) {
            int iU = kq1Var.U(b);
            if (iU == 0) {
                zP = kq1Var.p();
            } else if (iU == 1) {
                arrayListC = sq1.c(kq1Var, f);
            } else if (iU == 2) {
                arrayListC2 = sq1.c(kq1Var, f);
            } else if (iU != 3) {
                kq1Var.V();
                kq1Var.W();
            } else {
                arrayListC3 = sq1.c(kq1Var, f);
            }
        }
        kq1Var.e();
        if (kq1Var.K() == 2) {
            kq1Var.d();
        }
        if (arrayListC == null || arrayListC2 == null || arrayListC3 == null) {
            xw.l("Shape data was missing information.");
            return null;
        }
        if (arrayListC.isEmpty()) {
            return new si3(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = arrayListC.size();
        PointF pointF = (PointF) arrayListC.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i = 1; i < size; i++) {
            PointF pointF2 = (PointF) arrayListC.get(i);
            int i2 = i - 1;
            arrayList.add(new zg0(r92.a((PointF) arrayListC.get(i2), (PointF) arrayListC3.get(i2)), r92.a(pointF2, (PointF) arrayListC2.get(i)), pointF2));
        }
        if (zP) {
            PointF pointF3 = (PointF) arrayListC.get(0);
            int i3 = size - 1;
            arrayList.add(new zg0(r92.a((PointF) arrayListC.get(i3), (PointF) arrayListC3.get(i3)), r92.a(pointF3, (PointF) arrayListC2.get(0)), pointF3));
        }
        return new si3(pointF, zP, arrayList);
    }
}
