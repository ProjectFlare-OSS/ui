package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public interface s35 {
    static c45 c(s35 s35Var, m45 m45Var, k24 k24Var, ArrayList arrayList) {
        String str = m45Var.a;
        if (!s35Var.e(str)) {
            if ("hasOwnProperty".equals(str)) {
                q74.h0("hasOwnProperty", 1, arrayList);
                return s35Var.e(((ps3) k24Var.c).u(k24Var, (c45) arrayList.get(0)).h()) ? c45.uo : c45.vo;
            }
            xw.l(s82.p("Object has no function ", str));
            return null;
        }
        c45 c45VarB = s35Var.b(str);
        if (c45VarB instanceof p35) {
            return ((p35) c45VarB).f(k24Var, arrayList);
        }
        throw new IllegalArgumentException(str + " is not a function");
    }

    c45 b(String str);

    void d(String str, c45 c45Var);

    boolean e(String str);
}
