package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sd3 {
    public static final Class a;
    public static final e54 b;
    public static final e54 c;

    static {
        Class<?> cls;
        Class<?> cls2;
        qy2 qy2Var = qy2.c;
        e54 e54Var = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            qy2 qy2Var2 = qy2.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                e54Var = (e54) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = e54Var;
        c = new e54();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ql1) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += c50.j(((Integer) list.get(i)).intValue());
        }
        return iJ;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (c50.h(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (c50.h(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ql1) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += c50.j(((Integer) list.get(i)).intValue());
        }
        return iJ;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof k02) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += c50.j(((Long) list.get(i)).longValue());
        }
        return iJ;
    }

    public static int f(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof ql1)) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    i += c50.i((iIntValue >> 31) ^ (iIntValue << 1));
                }
                return i;
            }
            nm4.m(list);
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    public static int g(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof k02)) {
                int iJ = 0;
                for (int i = 0; i < size; i++) {
                    long jLongValue = ((Long) list.get(i)).longValue();
                    iJ += c50.j((jLongValue >> 63) ^ (jLongValue << 1));
                }
                return iJ;
            }
            nm4.m(list);
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    public static int h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ql1) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += c50.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof k02) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += c50.j(((Long) list.get(i)).longValue());
        }
        return iJ;
    }

    public static Object j(Object obj, int i, km1 km1Var, Object obj2, e54 e54Var) {
        return obj2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void k(e54 e54Var, Object obj, Object obj2) {
        e54Var.getClass();
        la1 la1Var = (la1) obj;
        b54 b54Var = la1Var.unknownFields;
        b54 b54Var2 = ((la1) obj2).unknownFields;
        b54 b54Var3 = b54.f;
        if (!b54Var3.equals(b54Var2)) {
            if (b54Var3.equals(b54Var)) {
                int i = b54Var.a + b54Var2.a;
                int[] iArrCopyOf = Arrays.copyOf(b54Var.b, i);
                System.arraycopy(b54Var2.b, 0, iArrCopyOf, b54Var.a, b54Var2.a);
                Object[] objArrCopyOf = Arrays.copyOf(b54Var.c, i);
                System.arraycopy(b54Var2.c, 0, objArrCopyOf, b54Var.a, b54Var2.a);
                b54Var = new b54(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                b54Var.getClass();
                if (!b54Var2.equals(b54Var3)) {
                    if (!b54Var.e) {
                        ki4.r();
                        return;
                    }
                    int i2 = b54Var.a + b54Var2.a;
                    b54Var.a(i2);
                    System.arraycopy(b54Var2.b, 0, b54Var.b, b54Var.a, b54Var2.a);
                    System.arraycopy(b54Var2.c, 0, b54Var.c, b54Var.a, b54Var2.a);
                    b54Var.a = i2;
                }
            }
        }
        la1Var.unknownFields = b54Var;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void m(int i, List list, te2 te2Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c50 c50Var = (c50) te2Var.b;
        if (list instanceof xu) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c50Var.o(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        c50Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            Logger logger = c50.f;
            i3++;
        }
        c50Var.D(i3);
        while (i2 < list.size()) {
            c50Var.m(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void n(int i, List list, te2 te2Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c50 c50Var = (c50) te2Var.b;
        if (list instanceof jq0) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                double dDoubleValue = ((Double) list.get(i2)).doubleValue();
                c50Var.getClass();
                c50Var.t(i, Double.doubleToRawLongBits(dDoubleValue));
                i2++;
            }
            return;
        }
        c50Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            Logger logger = c50.f;
            i3 += 8;
        }
        c50Var.D(i3);
        while (i2 < list.size()) {
            c50Var.u(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void o(int i, List list, te2 te2Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c50 c50Var = (c50) te2Var.b;
        if (list instanceof ql1) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c50Var.v(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c50Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += c50.j(((Integer) list.get(i3)).intValue());
        }
        c50Var.D(iJ);
        while (i2 < list.size()) {
            c50Var.w(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void p(int i, List list, te2 te2Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c50 c50Var = (c50) te2Var.b;
        if (list instanceof ql1) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c50Var.r(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c50Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            Logger logger = c50.f;
            i3 += 4;
        }
        c50Var.D(i3);
        while (i2 < list.size()) {
            c50Var.s(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void q(int i, List list, te2 te2Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c50 c50Var = (c50) te2Var.b;
        if (list instanceof k02) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c50Var.t(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c50Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            Logger logger = c50.f;
            i3 += 8;
        }
        c50Var.D(i3);
        while (i2 < list.size()) {
            c50Var.u(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void r(int i, List list, te2 te2Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c50 c50Var = (c50) te2Var.b;
        if (list instanceof v21) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                float fFloatValue = ((Float) list.get(i2)).floatValue();
                c50Var.getClass();
                c50Var.r(i, Float.floatToRawIntBits(fFloatValue));
                i2++;
            }
            return;
        }
        c50Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            Logger logger = c50.f;
            i3 += 4;
        }
        c50Var.D(i3);
        while (i2 < list.size()) {
            c50Var.s(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void s(int i, List list, te2 te2Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c50 c50Var = (c50) te2Var.b;
        if (list instanceof ql1) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c50Var.v(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c50Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += c50.j(((Integer) list.get(i3)).intValue());
        }
        c50Var.D(iJ);
        while (i2 < list.size()) {
            c50Var.w(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void t(int i, List list, te2 te2Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c50 c50Var = (c50) te2Var.b;
        if (list instanceof k02) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c50Var.E(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c50Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += c50.j(((Long) list.get(i3)).longValue());
        }
        c50Var.D(iJ);
        while (i2 < list.size()) {
            c50Var.F(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, te2 te2Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c50 c50Var = (c50) te2Var.b;
        if (list instanceof ql1) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c50Var.r(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c50Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            Logger logger = c50.f;
            i3 += 4;
        }
        c50Var.D(i3);
        while (i2 < list.size()) {
            c50Var.s(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void v(int i, List list, te2 te2Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c50 c50Var = (c50) te2Var.b;
        if (list instanceof k02) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c50Var.t(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c50Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            Logger logger = c50.f;
            i3 += 8;
        }
        c50Var.D(i3);
        while (i2 < list.size()) {
            c50Var.u(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void w(int i, List list, te2 te2Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c50 c50Var = (c50) te2Var.b;
        if (list instanceof ql1) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                c50Var.C(i, (iIntValue >> 31) ^ (iIntValue << 1));
                i2++;
            }
            return;
        }
        c50Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int iIntValue2 = ((Integer) list.get(i4)).intValue();
            i3 += c50.i((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        c50Var.D(i3);
        while (i2 < list.size()) {
            int iIntValue3 = ((Integer) list.get(i2)).intValue();
            c50Var.D((iIntValue3 >> 31) ^ (iIntValue3 << 1));
            i2++;
        }
    }

    public static void x(int i, List list, te2 te2Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c50 c50Var = (c50) te2Var.b;
        if (list instanceof k02) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                c50Var.E(i, (jLongValue >> 63) ^ (jLongValue << 1));
                i2++;
            }
            return;
        }
        c50Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iJ += c50.j((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        c50Var.D(iJ);
        while (i2 < list.size()) {
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            c50Var.F((jLongValue3 >> 63) ^ (jLongValue3 << 1));
            i2++;
        }
    }

    public static void y(int i, List list, te2 te2Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c50 c50Var = (c50) te2Var.b;
        if (list instanceof ql1) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c50Var.C(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c50Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += c50.i(((Integer) list.get(i4)).intValue());
        }
        c50Var.D(i3);
        while (i2 < list.size()) {
            c50Var.D(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void z(int i, List list, te2 te2Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c50 c50Var = (c50) te2Var.b;
        if (list instanceof k02) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c50Var.E(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c50Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += c50.j(((Long) list.get(i3)).longValue());
        }
        c50Var.D(iJ);
        while (i2 < list.size()) {
            c50Var.F(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}
