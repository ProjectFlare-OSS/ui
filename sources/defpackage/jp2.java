package defpackage;

import java.io.IOException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jp2 extends ll0 {
    public final Method e;
    public final int f;
    public final je0 g;

    public jp2(Method method, int i, je0 je0Var) {
        this.e = method;
        this.f = i;
        this.g = je0Var;
    }

    @Override // defpackage.ll0
    public final void d(y53 y53Var, Object obj) {
        int i = this.f;
        Method method = this.e;
        if (obj == null) {
            throw qg0.H(method, i, "Body parameter value must not be null.", new Object[0]);
        }
        try {
            y53Var.k = (v53) this.g.i(obj);
        } catch (IOException e) {
            throw qg0.I(method, e, i, "Unable to convert " + obj + " to RequestBody", new Object[0]);
        }
    }
}
