package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qx1 extends sx1 {
    public static final Class c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    public static List d(int i, long j, Object obj) {
        List list = (List) f64.c.i(obj, j);
        if (list.isEmpty()) {
            List ou1Var = list instanceof qu1 ? new ou1(i) : ((list instanceof yw2) && (list instanceof f2)) ? ((f2) list).b(i) : new ArrayList(i);
            f64.o(j, obj, ou1Var);
            return ou1Var;
        }
        if (c.isAssignableFrom(list.getClass())) {
            ArrayList arrayList = new ArrayList(list.size() + i);
            arrayList.addAll(list);
            f64.o(j, obj, arrayList);
            return arrayList;
        }
        if (list instanceof j54) {
            j54 j54Var = (j54) list;
            ou1 ou1Var2 = new ou1(j54Var.a.size() + i);
            ou1Var2.addAll(j54Var);
            f64.o(j, obj, ou1Var2);
            return ou1Var2;
        }
        if ((list instanceof yw2) && (list instanceof f2)) {
            f2 f2Var = (f2) list;
            if (!f2Var.a) {
                f2 f2VarB = f2Var.b(list.size() + i);
                f64.o(j, obj, f2VarB);
                return f2VarB;
            }
        }
        return list;
    }

    @Override // defpackage.sx1
    public final void a(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) f64.c.i(obj, j);
        if (list instanceof qu1) {
            objUnmodifiableList = ((qu1) list).x();
        } else {
            if (c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof yw2) && (list instanceof f2)) {
                f2 f2Var = (f2) list;
                if (f2Var.a) {
                    f2Var.a = false;
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        f64.o(j, obj, objUnmodifiableList);
    }

    @Override // defpackage.sx1
    public final void b(long j, Object obj, Object obj2) {
        List list = (List) f64.c.i(obj2, j);
        List listD = d(list.size(), j, obj);
        int size = listD.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listD.addAll(list);
        }
        if (size > 0) {
            list = listD;
        }
        f64.o(j, obj, list);
    }

    @Override // defpackage.sx1
    public final List c(Object obj, long j) {
        return d(10, j, obj);
    }
}
