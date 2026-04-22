package defpackage;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vg5 {
    public static final vg5 c = new vg5();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final te2 a = new te2(2);

    public final eh5 a(Class cls) {
        eh5 og5Var;
        Charset charset = wd5.a;
        if (cls == null) {
            ki4.q("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        eh5 eh5Var = (eh5) concurrentHashMap.get(cls);
        if (eh5Var != null) {
            return eh5Var;
        }
        te2 te2Var = this.a;
        te2Var.getClass();
        ba5 ba5Var = gh5.a;
        if (!gd5.class.isAssignableFrom(cls)) {
            int i = fb5.a;
        }
        ah5 ah5VarB = ((tc4) te2Var.b).b(cls);
        if ((ah5VarB.d & 2) == 2) {
            int i2 = fb5.a;
            ba5 ba5Var2 = gh5.a;
            aa5 aa5Var = uc5.a;
            og5Var = new og5(ba5Var2, ah5VarB.a);
        } else {
            int i3 = fb5.a;
            int i4 = tg5.a;
            int i5 = te5.a;
            ba5 ba5Var3 = gh5.a;
            aa5 aa5Var2 = ah5VarB.a() + (-1) != 1 ? uc5.a : null;
            int i6 = qf5.a;
            og5Var = lg5.u(ah5VarB, ba5Var3, aa5Var2);
        }
        eh5 eh5Var2 = (eh5) concurrentHashMap.putIfAbsent(cls, og5Var);
        return eh5Var2 != null ? eh5Var2 : og5Var;
    }
}
