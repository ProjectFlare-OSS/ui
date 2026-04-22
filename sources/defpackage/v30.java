package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v30 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public v30(HashMap map) {
        this.b = map;
        for (Map.Entry entry : map.entrySet()) {
            rv1 rv1Var = (rv1) entry.getValue();
            List arrayList = (List) this.a.get(rv1Var);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.a.put(rv1Var, arrayList);
            }
            arrayList.add((w30) entry.getKey());
        }
    }

    public static void a(List list, bw1 bw1Var, rv1 rv1Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                w30 w30Var = (w30) list.get(size);
                Method method = w30Var.b;
                try {
                    int i = w30Var.a;
                    if (i == 0) {
                        method.invoke(obj, null);
                    } else if (i == 1) {
                        method.invoke(obj, bw1Var);
                    } else if (i == 2) {
                        method.invoke(obj, bw1Var, rv1Var);
                    }
                } catch (IllegalAccessException e) {
                    zz0.m(e);
                    return;
                } catch (InvocationTargetException e2) {
                    ki4.m("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
