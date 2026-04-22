package defpackage;

import android.util.SparseArray;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fx2 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap map = new HashMap();
        b = map;
        map.put(dx2.a, 0);
        map.put(dx2.b, 1);
        map.put(dx2.c, 2);
        for (dx2 dx2Var : map.keySet()) {
            a.append(((Integer) b.get(dx2Var)).intValue(), dx2Var);
        }
    }

    public static int a(dx2 dx2Var) {
        Integer num = (Integer) b.get(dx2Var);
        if (num != null) {
            return num.intValue();
        }
        zz0.s(dx2Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static dx2 b(int i) {
        dx2 dx2Var = (dx2) a.get(i);
        if (dx2Var != null) {
            return dx2Var;
        }
        xw.l(pk4.k(i, "Unknown Priority for value "));
        return null;
    }
}
