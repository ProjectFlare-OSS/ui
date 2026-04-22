package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mp2 extends ll0 {
    public final /* synthetic */ int e;
    public final Method f;
    public final int g;

    public /* synthetic */ mp2(Method method, int i, int i2) {
        this.e = i2;
        this.f = method;
        this.g = i;
    }

    @Override // defpackage.ll0
    public final void d(y53 y53Var, Object obj) {
        int i = this.e;
        int i2 = this.g;
        Method method = this.f;
        switch (i) {
            case 0:
                ge1 ge1Var = (ge1) obj;
                if (ge1Var == null) {
                    throw qg0.H(method, i2, "Headers parameter must not be null.", new Object[0]);
                }
                te2 te2Var = y53Var.f;
                te2Var.getClass();
                int size = ge1Var.size();
                for (int i3 = 0; i3 < size; i3++) {
                    te2Var.o(ge1Var.b(i3), ge1Var.d(i3));
                }
                return;
            default:
                if (obj == null) {
                    throw qg0.H(method, i2, "@Url parameter is null.", new Object[0]);
                }
                y53Var.c = obj.toString();
                return;
        }
    }
}
