package defpackage;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ax5 {
    public static final ax5 c = new ax5();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final b93 a = new b93(4);

    public final gx5 a(Class cls) {
        gx5 yw5Var;
        Charset charset = tv5.a;
        if (cls == null) {
            ki4.q("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        gx5 gx5Var = (gx5) concurrentHashMap.get(cls);
        if (gx5Var != null) {
            return gx5Var;
        }
        b93 b93Var = this.a;
        b93Var.getClass();
        ba5 ba5Var = hx5.a;
        if (!lv5.class.isAssignableFrom(cls)) {
            int i = ot5.a;
        }
        cx5 cx5VarMo24b = ((tc4) b93Var.b).mo24b(cls);
        if ((cx5VarMo24b.d & 2) == 2) {
            int i2 = ot5.a;
            ba5 ba5Var2 = hx5.a;
            y95 y95Var = av5.a;
            yw5Var = new yw5(ba5Var2, cx5VarMo24b.a);
        } else {
            int i3 = ot5.a;
            int i4 = zw5.a;
            int i5 = gw5.a;
            ba5 ba5Var3 = hx5.a;
            y95 y95Var2 = cx5VarMo24b.a() + (-1) != 1 ? av5.a : null;
            int i6 = qw5.a;
            yw5Var = xw5.k(cx5VarMo24b, ba5Var3, y95Var2);
        }
        gx5 gx5Var2 = (gx5) concurrentHashMap.putIfAbsent(cls, yw5Var);
        return gx5Var2 != null ? gx5Var2 : yw5Var;
    }
}
