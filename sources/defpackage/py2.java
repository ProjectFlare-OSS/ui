package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class py2 {
    public static final py2 c = new py2();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final wa1 a = new wa1(1);

    public final md3 a(Class cls) {
        md3 md3VarU;
        Class cls2;
        mm1.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        md3 md3Var = (md3) concurrentHashMap.get(cls);
        if (md3Var != null) {
            return md3Var;
        }
        wa1 wa1Var = this.a;
        wa1Var.getClass();
        Class cls3 = rd3.a;
        if (!ka1.class.isAssignableFrom(cls) && (cls2 = rd3.a) != null && !cls2.isAssignableFrom(cls)) {
            xw.l("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
            return null;
        }
        e13 e13VarA = ((a32) wa1Var.b).a(cls);
        if ((e13VarA.d & 2) == 2) {
            if (ka1.class.isAssignableFrom(cls)) {
                md3VarU = new i92(rd3.d, qy0.a, e13VarA.a);
            } else {
                d54 d54Var = rd3.b;
                ny0 ny0Var = qy0.b;
                if (ny0Var == null) {
                    xw.p("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                md3VarU = new i92(d54Var, ny0Var, e13VarA.a);
            }
        } else if (ka1.class.isAssignableFrom(cls)) {
            md3VarU = (e13VarA.d & 1) == 1 ? f92.u(e13VarA, mf2.b, sx1.b, rd3.d, qy0.a, u32.b) : f92.u(e13VarA, mf2.b, sx1.b, rd3.d, null, u32.b);
        } else if ((e13VarA.d & 1) == 1) {
            jf2 jf2Var = mf2.a;
            qx1 qx1Var = sx1.a;
            d54 d54Var2 = rd3.b;
            ny0 ny0Var2 = qy0.b;
            if (ny0Var2 == null) {
                xw.p("Protobuf runtime is not correctly loaded.");
                return null;
            }
            md3VarU = f92.u(e13VarA, jf2Var, qx1Var, d54Var2, ny0Var2, u32.a);
        } else {
            md3VarU = f92.u(e13VarA, mf2.a, sx1.a, rd3.c, null, u32.a);
        }
        md3 md3Var2 = (md3) concurrentHashMap.putIfAbsent(cls, md3VarU);
        return md3Var2 != null ? md3Var2 : md3VarU;
    }
}
