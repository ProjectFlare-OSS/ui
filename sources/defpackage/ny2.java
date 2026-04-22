package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ny2 {
    public static final ny2 c = new ny2();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final b93 a = new b93(3);

    public final ld3 a(Class cls) {
        my0 my0Var;
        ld3 ld3VarZ;
        Class cls2;
        lm1.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        ld3 ld3Var = (ld3) concurrentHashMap.get(cls);
        if (ld3Var != null) {
            return ld3Var;
        }
        b93 b93Var = this.a;
        b93Var.getClass();
        Class cls3 = qd3.a;
        if (!ja1.class.isAssignableFrom(cls) && (cls2 = qd3.a) != null && !cls2.isAssignableFrom(cls)) {
            xw.l("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        d13 d13VarA = ((z22) b93Var.b).a(cls);
        if ((d13VarA.d & 2) == 2) {
            if (ja1.class.isAssignableFrom(cls)) {
                ld3VarZ = new h92(qd3.c, py0.a, d13VarA.a);
            } else {
                c54 c54Var = qd3.b;
                my0 my0Var2 = py0.b;
                if (my0Var2 == null) {
                    xw.p("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                ld3VarZ = new h92(c54Var, my0Var2, d13VarA.a);
            }
        } else if (ja1.class.isAssignableFrom(cls)) {
            if2 if2Var = lf2.b;
            tx1 tx1Var = vx1.b;
            c54 c54Var2 = qd3.c;
            my0 my0Var3 = nm4.q(d13VarA.a()) != 1 ? py0.a : null;
            q32 q32Var = t32.b;
            if (!(d13VarA instanceof d13)) {
                int[] iArr = e92.n;
                ki4.p();
                return null;
            }
            ld3VarZ = e92.z(d13VarA, if2Var, tx1Var, c54Var2, my0Var3, q32Var);
        } else {
            if2 if2Var2 = lf2.a;
            tx1 tx1Var2 = vx1.a;
            c54 c54Var3 = qd3.b;
            if (nm4.q(d13VarA.a()) != 1) {
                my0 my0Var4 = py0.b;
                if (my0Var4 == null) {
                    xw.p("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                my0Var = my0Var4;
            } else {
                my0Var = null;
            }
            q32 q32Var2 = t32.a;
            if (!(d13VarA instanceof d13)) {
                int[] iArr2 = e92.n;
                ki4.p();
                return null;
            }
            ld3VarZ = e92.z(d13VarA, if2Var2, tx1Var2, c54Var3, my0Var, q32Var2);
        }
        ld3 ld3Var2 = (ld3) concurrentHashMap.putIfAbsent(cls, ld3VarZ);
        return ld3Var2 != null ? ld3Var2 : ld3VarZ;
    }
}
