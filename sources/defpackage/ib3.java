package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ib3 {
    public od4 a;
    public ArrayList b;

    public static long a(do0 do0Var, long j) {
        od4 od4Var = do0Var.d;
        ArrayList arrayList = do0Var.k;
        if (od4Var instanceof ve1) {
            return j;
        }
        int size = arrayList.size();
        long jMin = j;
        for (int i = 0; i < size; i++) {
            zn0 zn0Var = (zn0) arrayList.get(i);
            if (zn0Var instanceof do0) {
                do0 do0Var2 = (do0) zn0Var;
                if (do0Var2.d != od4Var) {
                    jMin = Math.min(jMin, a(do0Var2, ((long) do0Var2.f) + j));
                }
            }
        }
        do0 do0Var3 = od4Var.i;
        do0 do0Var4 = od4Var.h;
        if (do0Var != do0Var3) {
            return jMin;
        }
        long j2 = j - od4Var.j();
        return Math.min(Math.min(jMin, a(do0Var4, j2)), j2 - ((long) do0Var4.f));
    }

    public static long b(do0 do0Var, long j) {
        od4 od4Var = do0Var.d;
        ArrayList arrayList = do0Var.k;
        if (od4Var instanceof ve1) {
            return j;
        }
        int size = arrayList.size();
        long jMax = j;
        for (int i = 0; i < size; i++) {
            zn0 zn0Var = (zn0) arrayList.get(i);
            if (zn0Var instanceof do0) {
                do0 do0Var2 = (do0) zn0Var;
                if (do0Var2.d != od4Var) {
                    jMax = Math.max(jMax, b(do0Var2, ((long) do0Var2.f) + j));
                }
            }
        }
        do0 do0Var3 = od4Var.h;
        do0 do0Var4 = od4Var.i;
        if (do0Var != do0Var3) {
            return jMax;
        }
        long j2 = od4Var.j() + j;
        return Math.max(Math.max(jMax, b(do0Var4, j2)), j2 - ((long) do0Var4.f));
    }
}
