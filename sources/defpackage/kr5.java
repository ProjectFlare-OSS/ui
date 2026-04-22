package defpackage;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kr5 {
    public static final kr5 c = new kr5();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final ye2 a = new ye2(1);

    public final pr5 a(Class cls) {
        pr5 hr5Var;
        Charset charset = bq5.a;
        if (cls == null) {
            ki4.q("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        pr5 pr5Var = (pr5) concurrentHashMap.get(cls);
        if (pr5Var != null) {
            return pr5Var;
        }
        ye2 ye2Var = this.a;
        ye2Var.getClass();
        ba5 ba5Var = sr5.a;
        mp5.class.isAssignableFrom(cls);
        or5 or5VarC = ((tc4) ye2Var.b).c(cls);
        if ((or5VarC.d & 2) == 2) {
            ba5 ba5Var2 = sr5.a;
            ba5 ba5Var3 = so5.a;
            hr5Var = new hr5(ba5Var2, or5VarC.a);
        } else {
            int i = ir5.a;
            int i2 = jq5.a;
            ba5 ba5Var4 = sr5.a;
            ba5 ba5Var5 = or5VarC.a() + (-1) != 1 ? so5.a : null;
            int i3 = wq5.a;
            hr5Var = er5.u(or5VarC, ba5Var4, ba5Var5);
        }
        pr5 pr5Var2 = (pr5) concurrentHashMap.putIfAbsent(cls, hr5Var);
        return pr5Var2 != null ? pr5Var2 : hr5Var;
    }
}
