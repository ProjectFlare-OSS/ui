package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gs1 {
    public static final xg0 a = xg0.M("k");

    public static ArrayList a(kq1 kq1Var, f12 f12Var, float f, z74 z74Var, boolean z) {
        kq1 kq1Var2;
        f12 f12Var2;
        float f2;
        z74 z74Var2;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        if (kq1Var.K() == 6) {
            f12Var.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        kq1Var.c();
        while (kq1Var.n()) {
            if (kq1Var.U(a) != 0) {
                kq1Var.W();
            } else if (kq1Var.K() == 1) {
                kq1Var.b();
                if (kq1Var.K() == 7) {
                    kq1 kq1Var3 = kq1Var;
                    f12 f12Var3 = f12Var;
                    float f3 = f;
                    z74 z74Var3 = z74Var;
                    boolean z3 = z;
                    ds1 ds1VarB = fs1.b(kq1Var3, f12Var3, f3, z74Var3, false, z3);
                    kq1Var2 = kq1Var3;
                    f12Var2 = f12Var3;
                    f2 = f3;
                    z74Var2 = z74Var3;
                    z2 = z3;
                    arrayList.add(ds1VarB);
                } else {
                    kq1Var2 = kq1Var;
                    f12Var2 = f12Var;
                    f2 = f;
                    z74Var2 = z74Var;
                    z2 = z;
                    while (kq1Var2.n()) {
                        arrayList.add(fs1.b(kq1Var2, f12Var2, f2, z74Var2, true, z2));
                    }
                }
                kq1Var2.d();
                kq1Var = kq1Var2;
                f12Var = f12Var2;
                f = f2;
                z74Var = z74Var2;
                z = z2;
            } else {
                kq1 kq1Var4 = kq1Var;
                arrayList.add(fs1.b(kq1Var4, f12Var, f, z74Var, false, z));
                kq1Var = kq1Var4;
            }
        }
        kq1Var.e();
        b(arrayList);
        return arrayList;
    }

    public static void b(ArrayList arrayList) {
        int i;
        Object obj;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            ds1 ds1Var = (ds1) arrayList.get(i2);
            i2++;
            ds1 ds1Var2 = (ds1) arrayList.get(i2);
            ds1Var.h = Float.valueOf(ds1Var2.g);
            if (ds1Var.c == null && (obj = ds1Var2.b) != null) {
                ds1Var.c = obj;
                if (ds1Var instanceof zq2) {
                    ((zq2) ds1Var).d();
                }
            }
        }
        ds1 ds1Var3 = (ds1) arrayList.get(i);
        if ((ds1Var3.b == null || ds1Var3.c == null) && arrayList.size() > 1) {
            arrayList.remove(ds1Var3);
        }
    }
}
