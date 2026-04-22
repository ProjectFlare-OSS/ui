package ads_mobile_sdk;

import defpackage.a74;
import defpackage.bt4;
import defpackage.bu4;
import defpackage.dl4;
import defpackage.iu4;
import defpackage.ki4;
import defpackage.lv4;
import defpackage.rn4;
import defpackage.ui4;
import defpackage.vm4;
import defpackage.wy4;
import defpackage.xl4;
import defpackage.xt4;
import defpackage.xw;
import defpackage.y15;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r92 {
    public static final r92 c = new r92();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final se1 a = new se1();

    public final xt4 a(Class cls) {
        xt4 xt4Var;
        iu4 iu4Var;
        eh1 eh1VarA;
        xt4 fh1Var;
        bt4 bt4Var;
        Class cls2;
        Object obj = this.b.get(cls);
        if (obj != null) {
            return (xt4) obj;
        }
        se1 se1Var = this.a;
        se1Var.getClass();
        Class cls3 = rm2.a;
        if (!ro0.class.isAssignableFrom(cls) && !jc.b && (cls2 = rm2.a) != null && !cls2.isAssignableFrom(cls)) {
            xw.l("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        ui4 ui4VarB = se1Var.a.b(cls);
        fe2 fe2Var = (fe2) ui4VarB;
        if ((fe2Var.d & 2) != 2) {
            if (jc.b || ro0.class.isAssignableFrom(cls)) {
                xl4 xl4Var = i.b;
                rn4 rn4Var = n.b;
                lv4 lv4Var = rm2.c;
                if (a74.d(fe2Var.d()) != 1) {
                    iu4Var = s.a;
                    xt4Var = null;
                } else {
                    xt4Var = null;
                    iu4Var = null;
                }
                y15 y15Var = f.b;
                int[] iArr = eh1.n;
                if (!(ui4VarB instanceof fe2)) {
                    ui4VarB.getClass();
                    ki4.p();
                    return xt4Var;
                }
                eh1VarA = eh1.a((fe2) ui4VarB, xl4Var, rn4Var, lv4Var, iu4Var, y15Var);
            } else {
                dl4 dl4Var = i.a;
                vm4 vm4Var = n.a;
                bu4 bu4Var = rm2.b;
                if (a74.d(fe2Var.d()) != 1) {
                    bt4 bt4Var2 = s.b;
                    if (bt4Var2 == null) {
                        xw.p("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                    bt4Var = bt4Var2;
                } else {
                    bt4Var = null;
                }
                wy4 wy4Var = f.a;
                int[] iArr2 = eh1.n;
                if (!(ui4VarB instanceof fe2)) {
                    ui4VarB.getClass();
                    ki4.p();
                    return null;
                }
                eh1VarA = eh1.a((fe2) ui4VarB, dl4Var, vm4Var, bu4Var, bt4Var, wy4Var);
            }
            fh1Var = eh1VarA;
        } else if (jc.b || ro0.class.isAssignableFrom(cls)) {
            fh1Var = new fh1(rm2.c, s.a, fe2Var.a);
        } else {
            bu4 bu4Var2 = rm2.b;
            bt4 bt4Var3 = s.b;
            if (bt4Var3 == null) {
                xw.p("Protobuf runtime is not correctly loaded.");
                return null;
            }
            fh1Var = new fh1(bu4Var2, bt4Var3, fe2Var.a);
        }
        byte[] bArr = o41.a;
        xt4 xt4Var2 = (xt4) this.b.putIfAbsent(cls, fh1Var);
        return xt4Var2 != null ? xt4Var2 : fh1Var;
    }
}
