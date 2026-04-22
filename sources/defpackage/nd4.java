package defpackage;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nd4 {
    public static int f;
    public ArrayList a;
    public int b;
    public int c;
    public ArrayList d;
    public int e;

    public final void a(ArrayList arrayList) {
        int size = this.a.size();
        if (this.e != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                nd4 nd4Var = (nd4) arrayList.get(i);
                if (this.e == nd4Var.b) {
                    c(this.c, nd4Var);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int b(zw1 zw1Var, int i) {
        int iN;
        int iN2;
        ArrayList arrayList = this.a;
        if (arrayList.size() == 0) {
            return 0;
        }
        bd0 bd0Var = (bd0) ((ad0) arrayList.get(0)).S;
        zw1Var.t();
        bd0Var.b(zw1Var, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((ad0) arrayList.get(i2)).b(zw1Var, false);
        }
        if (i == 0 && bd0Var.y0 > 0) {
            ll0.e(bd0Var, zw1Var, arrayList, 0);
        }
        if (i == 1 && bd0Var.z0 > 0) {
            ll0.e(bd0Var, zw1Var, arrayList, 1);
        }
        try {
            zw1Var.p();
        } catch (Exception e) {
            System.err.println(e.toString() + "\n" + Arrays.toString(e.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.d = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ad0 ad0Var = (ad0) arrayList.get(i3);
            k14 k14Var = new k14(4);
            new WeakReference(ad0Var);
            zw1.n(ad0Var.H);
            zw1.n(ad0Var.I);
            zw1.n(ad0Var.J);
            zw1.n(ad0Var.K);
            zw1.n(ad0Var.L);
            this.d.add(k14Var);
        }
        if (i == 0) {
            iN = zw1.n(bd0Var.H);
            iN2 = zw1.n(bd0Var.J);
            zw1Var.t();
        } else {
            iN = zw1.n(bd0Var.I);
            iN2 = zw1.n(bd0Var.K);
            zw1Var.t();
        }
        return iN2 - iN;
    }

    public final void c(int i, nd4 nd4Var) {
        int i2 = nd4Var.b;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ad0 ad0Var = (ad0) obj;
            ArrayList arrayList2 = nd4Var.a;
            if (!arrayList2.contains(ad0Var)) {
                arrayList2.add(ad0Var);
            }
            if (i == 0) {
                ad0Var.m0 = i2;
            } else {
                ad0Var.n0 = i2;
            }
        }
        this.e = i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i = this.c;
        sb.append(i == 0 ? "Horizontal" : i == 1 ? "Vertical" : i == 2 ? "Both" : "Unknown");
        sb.append(" [");
        String strN = pk4.n(sb, this.b, "] <");
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            strN = strN + " " + ((ad0) obj).g0;
        }
        return strN.concat(" >");
    }
}
