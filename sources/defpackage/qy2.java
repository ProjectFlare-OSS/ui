package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qy2 {
    public static final qy2 c = new qy2();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final te2 a = new te2(1);

    public final nd3 a(Class cls) {
        oy0 oy0Var;
        nd3 nd3VarW;
        Class cls2;
        nm1.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        nd3 nd3Var = (nd3) concurrentHashMap.get(cls);
        if (nd3Var != null) {
            return nd3Var;
        }
        te2 te2Var = this.a;
        te2Var.getClass();
        Class cls3 = sd3.a;
        if (!la1.class.isAssignableFrom(cls) && (cls2 = sd3.a) != null && !cls2.isAssignableFrom(cls)) {
            xw.l("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        f13 f13VarA = ((b32) te2Var.b).a(cls);
        if ((f13VarA.d & 2) == 2) {
            if (la1.class.isAssignableFrom(cls)) {
                nd3VarW = new j92(sd3.c, ry0.a, f13VarA.a);
            } else {
                e54 e54Var = sd3.b;
                oy0 oy0Var2 = ry0.b;
                if (oy0Var2 == null) {
                    xw.p("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                nd3VarW = new j92(e54Var, oy0Var2, f13VarA.a);
            }
        } else if (la1.class.isAssignableFrom(cls)) {
            kf2 kf2Var = nf2.b;
            ux1 ux1Var = wx1.b;
            e54 e54Var2 = sd3.c;
            oy0 oy0Var3 = nm4.q(f13VarA.a()) != 1 ? ry0.a : null;
            s32 s32Var = v32.b;
            if (!(f13VarA instanceof f13)) {
                int[] iArr = g92.n;
                ki4.p();
                return null;
            }
            nd3VarW = g92.w(f13VarA, kf2Var, ux1Var, e54Var2, oy0Var3, s32Var);
        } else {
            kf2 kf2Var2 = nf2.a;
            ux1 ux1Var2 = wx1.a;
            e54 e54Var3 = sd3.b;
            if (nm4.q(f13VarA.a()) != 1) {
                oy0 oy0Var4 = ry0.b;
                if (oy0Var4 == null) {
                    xw.p("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                oy0Var = oy0Var4;
            } else {
                oy0Var = null;
            }
            s32 s32Var2 = v32.a;
            if (!(f13VarA instanceof f13)) {
                int[] iArr2 = g92.n;
                ki4.p();
                return null;
            }
            nd3VarW = g92.w(f13VarA, kf2Var2, ux1Var2, e54Var3, oy0Var, s32Var2);
        }
        nd3 nd3Var2 = (nd3) concurrentHashMap.putIfAbsent(cls, nd3VarW);
        return nd3Var2 != null ? nd3Var2 : nd3VarW;
    }
}
