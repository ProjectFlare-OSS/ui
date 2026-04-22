package defpackage;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class np2 extends ll0 {
    public final /* synthetic */ int e = 0;
    public final Method f;
    public final int g;
    public final je0 h;
    public final Object i;

    public np2(Method method, int i, je0 je0Var, String str) {
        this.f = method;
        this.g = i;
        this.h = je0Var;
        this.i = str;
    }

    @Override // defpackage.ll0
    public final void d(y53 y53Var, Object obj) {
        int i = this.e;
        je0 je0Var = this.h;
        Object obj2 = this.i;
        Method method = this.f;
        int i2 = this.g;
        switch (i) {
            case 0:
                if (obj == null) {
                    return;
                }
                try {
                    y53Var.c((ge1) obj2, (v53) je0Var.i(obj));
                    return;
                } catch (IOException e) {
                    throw qg0.H(method, i2, "Unable to convert " + obj + " to RequestBody", e);
                }
            default:
                Map map = (Map) obj;
                if (map == null) {
                    throw qg0.H(method, i2, "Part map was null.", new Object[0]);
                }
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str == null) {
                        throw qg0.H(method, i2, "Part map contained null key.", new Object[0]);
                    }
                    Object value = entry.getValue();
                    if (value == null) {
                        throw qg0.H(method, i2, s82.q("Part map contained null value for key '", str, "'."), new Object[0]);
                    }
                    y53Var.c(sg0.N("Content-Disposition", s82.q("form-data; name=\"", str, "\""), "Content-Transfer-Encoding", (String) obj2), (v53) je0Var.i(value));
                }
                return;
        }
    }

    public np2(Method method, int i, ge1 ge1Var, je0 je0Var) {
        this.f = method;
        this.g = i;
        this.i = ge1Var;
        this.h = je0Var;
    }
}
