package defpackage;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dy5 extends p35 {
    public final p63 c;
    public final HashMap d;

    public dy5(p63 p63Var) {
        super("require");
        this.d = new HashMap();
        this.c = p63Var;
    }

    @Override // defpackage.p35
    public final c45 f(k24 k24Var, List list) {
        c45 c45Var;
        q74.h0("require", 1, list);
        String strH = ((ps3) k24Var.c).u(k24Var, (c45) list.get(0)).h();
        HashMap map = this.d;
        if (map.containsKey(strH)) {
            return (c45) map.get(strH);
        }
        HashMap map2 = this.c.a;
        if (map2.containsKey(strH)) {
            try {
                c45Var = (c45) ((Callable) map2.get(strH)).call();
            } catch (Exception unused) {
                xw.p("Failed to create API implementation: ".concat(String.valueOf(strH)));
                return null;
            }
        } else {
            c45Var = c45.po;
        }
        if (c45Var instanceof p35) {
            map.put(strH, (p35) c45Var);
        }
        return c45Var;
    }
}
