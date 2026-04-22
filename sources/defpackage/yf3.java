package defpackage;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yf3 {
    public static final Comparator[] a;
    public static final d70 b;

    static {
        Comparator[] comparatorArr = new Comparator[2];
        int i = 0;
        while (i < 2) {
            comparatorArr[i] = new xf3(new xf3(i == 0 ? w41.f : w41.c));
            i++;
        }
        a = comparatorArr;
        b = d70.H;
    }

    public static final void a(of3 of3Var, ArrayList arrayList, eb ebVar, eb ebVar2, sb2 sb2Var) {
        kf3 kf3Var = of3Var.d;
        Object objG = kf3Var.a.g(sf3.l);
        if (objG == null) {
            objG = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) objG).booleanValue();
        if ((zBooleanValue || ((Boolean) ebVar2.invoke(of3Var)).booleanValue()) && ((Boolean) ebVar.invoke(of3Var)).booleanValue()) {
            arrayList.add(of3Var);
        }
        if (zBooleanValue) {
            sb2Var.g(of3Var.g, b(of3Var, ebVar, ebVar2, of3Var.i((4 & 1) != 0 ? !of3Var.b : false, (4 & 2) == 0)));
            return;
        }
        List listI = of3Var.i((4 & 1) != 0 ? !of3Var.b : false, (4 & 2) == 0);
        int size = listI.size();
        for (int i = 0; i < size; i++) {
            a((of3) listI.get(i), arrayList, ebVar, ebVar2, sb2Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.ArrayList b(defpackage.of3 r17, defpackage.eb r18, defpackage.eb r19, java.util.List r20) {
        /*
            Method dump skipped, instruction units count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf3.b(of3, eb, eb, java.util.List):java.util.ArrayList");
    }
}
