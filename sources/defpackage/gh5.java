package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gh5 {
    public static final ba5 a;

    static {
        int i = fb5.a;
        a = new ba5(24);
    }

    public static void a(int i, List list, c65 c65Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yb5 yb5Var = (yb5) c65Var.b;
        if (list instanceof ze5) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                yb5Var.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        yb5Var.j(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        yb5Var.l(i3);
        while (i2 < list.size()) {
            yb5Var.g(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void b(int i, List list, c65 c65Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yb5 yb5Var = (yb5) c65Var.b;
        int i2 = 0;
        if (!(list instanceof id5)) {
            if (!z) {
                while (i2 < list.size()) {
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    yb5Var.k(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i2++;
                }
                return;
            }
            yb5Var.j(i, 2);
            int iO = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iO += yb5.o((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            yb5Var.l(iO);
            while (i2 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                yb5Var.l((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i2++;
            }
            return;
        }
        id5 id5Var = (id5) list;
        if (!z) {
            while (i2 < id5Var.c) {
                int iB = id5Var.b(i2);
                yb5Var.k(i, (iB >> 31) ^ (iB + iB));
                i2++;
            }
            return;
        }
        yb5Var.j(i, 2);
        int iO2 = 0;
        for (int i4 = 0; i4 < id5Var.c; i4++) {
            int iB2 = id5Var.b(i4);
            iO2 += yb5.o((iB2 >> 31) ^ (iB2 + iB2));
        }
        yb5Var.l(iO2);
        while (i2 < id5Var.c) {
            int iB3 = id5Var.b(i2);
            yb5Var.l((iB3 >> 31) ^ (iB3 + iB3));
            i2++;
        }
    }

    public static void c(int i, List list, c65 c65Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yb5 yb5Var = (yb5) c65Var.b;
        if (list instanceof ze5) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                yb5Var.m(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i2++;
            }
            return;
        }
        yb5Var.j(i, 2);
        int iP = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iP += yb5.p((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        yb5Var.l(iP);
        while (i2 < list.size()) {
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            yb5Var.n((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i2++;
        }
    }

    public static void d(int i, List list, c65 c65Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yb5 yb5Var = (yb5) c65Var.b;
        int i2 = 0;
        if (!(list instanceof id5)) {
            if (!z) {
                while (i2 < list.size()) {
                    yb5Var.k(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            yb5Var.j(i, 2);
            int iO = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iO += yb5.o(((Integer) list.get(i3)).intValue());
            }
            yb5Var.l(iO);
            while (i2 < list.size()) {
                yb5Var.l(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        id5 id5Var = (id5) list;
        if (!z) {
            while (i2 < id5Var.c) {
                yb5Var.k(i, id5Var.b(i2));
                i2++;
            }
            return;
        }
        yb5Var.j(i, 2);
        int iO2 = 0;
        for (int i4 = 0; i4 < id5Var.c; i4++) {
            iO2 += yb5.o(id5Var.b(i4));
        }
        yb5Var.l(iO2);
        while (i2 < id5Var.c) {
            yb5Var.l(id5Var.b(i2));
            i2++;
        }
    }

    public static void e(int i, List list, c65 c65Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yb5 yb5Var = (yb5) c65Var.b;
        if (list instanceof ze5) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                yb5Var.m(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        yb5Var.j(i, 2);
        int iP = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iP += yb5.p(((Long) list.get(i3)).longValue());
        }
        yb5Var.l(iP);
        while (i2 < list.size()) {
            yb5Var.n(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static boolean f(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int g(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof id5)) {
            int iP = 0;
            while (i < size) {
                iP += yb5.p(((Integer) list.get(i)).intValue());
                i++;
            }
            return iP;
        }
        id5 id5Var = (id5) list;
        int iP2 = 0;
        while (i < size) {
            iP2 += yb5.p(id5Var.b(i));
            i++;
        }
        return iP2;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (yb5.o(i << 3) + 4) * size;
    }

    public static int i(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (yb5.o(i << 3) + 8) * size;
    }

    public static int j(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof id5)) {
            int iP = 0;
            while (i < size) {
                iP += yb5.p(((Integer) list.get(i)).intValue());
                i++;
            }
            return iP;
        }
        id5 id5Var = (id5) list;
        int iP2 = 0;
        while (i < size) {
            iP2 += yb5.p(id5Var.b(i));
            i++;
        }
        return iP2;
    }

    public static int k(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ze5) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iP = 0;
        for (int i = 0; i < size; i++) {
            iP += yb5.p(((Long) list.get(i)).longValue());
        }
        return iP;
    }

    public static int l(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof id5)) {
            int iO = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iO += yb5.o((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iO;
        }
        id5 id5Var = (id5) list;
        int iO2 = 0;
        while (i < size) {
            int iB = id5Var.b(i);
            iO2 += yb5.o((iB >> 31) ^ (iB + iB));
            i++;
        }
        return iO2;
    }

    public static int m(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ze5) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iP = 0;
        for (int i = 0; i < size; i++) {
            long jLongValue = ((Long) list.get(i)).longValue();
            iP += yb5.p((jLongValue >> 63) ^ (jLongValue + jLongValue));
        }
        return iP;
    }

    public static int n(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof id5)) {
            int iO = 0;
            while (i < size) {
                iO += yb5.o(((Integer) list.get(i)).intValue());
                i++;
            }
            return iO;
        }
        id5 id5Var = (id5) list;
        int iO2 = 0;
        while (i < size) {
            iO2 += yb5.o(id5Var.b(i));
            i++;
        }
        return iO2;
    }

    public static int o(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ze5) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iP = 0;
        for (int i = 0; i < size; i++) {
            iP += yb5.p(((Long) list.get(i)).longValue());
        }
        return iP;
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
    public static void p(Object obj, Object obj2) {
        gd5 gd5Var = (gd5) obj;
        ii5 ii5Var = gd5Var.zzc;
        ii5 ii5Var2 = ((gd5) obj2).zzc;
        ii5 ii5Var3 = ii5.f;
        if (!ii5Var3.equals(ii5Var2)) {
            if (ii5Var3.equals(ii5Var)) {
                int i = ii5Var.a + ii5Var2.a;
                int[] iArrCopyOf = Arrays.copyOf(ii5Var.b, i);
                System.arraycopy(ii5Var2.b, 0, iArrCopyOf, ii5Var.a, ii5Var2.a);
                Object[] objArrCopyOf = Arrays.copyOf(ii5Var.c, i);
                System.arraycopy(ii5Var2.c, 0, objArrCopyOf, ii5Var.a, ii5Var2.a);
                ii5Var = new ii5(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                ii5Var.getClass();
                if (!ii5Var2.equals(ii5Var3)) {
                    if (!ii5Var.e) {
                        ki4.r();
                        return;
                    }
                    int i2 = ii5Var.a + ii5Var2.a;
                    ii5Var.e(i2);
                    System.arraycopy(ii5Var2.b, 0, ii5Var.b, ii5Var.a, ii5Var2.a);
                    System.arraycopy(ii5Var2.c, 0, ii5Var.c, ii5Var.a, ii5Var2.a);
                    ii5Var.a = i2;
                }
            }
        }
        gd5Var.zzc = ii5Var;
    }

    public static void q(int i, List list, c65 c65Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yb5 yb5Var = (yb5) c65Var.b;
        if (list instanceof ib5) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                boolean zBooleanValue = ((Boolean) list.get(i2)).booleanValue();
                yb5Var.l(i << 3);
                yb5Var.a(zBooleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        yb5Var.j(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        yb5Var.l(i3);
        while (i2 < list.size()) {
            yb5Var.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void r(int i, List list, c65 c65Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yb5 yb5Var = (yb5) c65Var.b;
        if (list instanceof kc5) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                yb5Var.f(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        yb5Var.j(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        yb5Var.l(i3);
        while (i2 < list.size()) {
            yb5Var.g(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void s(int i, List list, c65 c65Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yb5 yb5Var = (yb5) c65Var.b;
        int i2 = 0;
        if (!(list instanceof id5)) {
            if (!z) {
                while (i2 < list.size()) {
                    yb5Var.h(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            yb5Var.j(i, 2);
            int iP = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iP += yb5.p(((Integer) list.get(i3)).intValue());
            }
            yb5Var.l(iP);
            while (i2 < list.size()) {
                yb5Var.i(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        id5 id5Var = (id5) list;
        if (!z) {
            while (i2 < id5Var.c) {
                yb5Var.h(i, id5Var.b(i2));
                i2++;
            }
            return;
        }
        yb5Var.j(i, 2);
        int iP2 = 0;
        for (int i4 = 0; i4 < id5Var.c; i4++) {
            iP2 += yb5.p(id5Var.b(i4));
        }
        yb5Var.l(iP2);
        while (i2 < id5Var.c) {
            yb5Var.i(id5Var.b(i2));
            i2++;
        }
    }

    public static void t(int i, List list, c65 c65Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yb5 yb5Var = (yb5) c65Var.b;
        int i2 = 0;
        if (!(list instanceof id5)) {
            if (!z) {
                while (i2 < list.size()) {
                    yb5Var.d(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            yb5Var.j(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            yb5Var.l(i3);
            while (i2 < list.size()) {
                yb5Var.e(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        id5 id5Var = (id5) list;
        if (!z) {
            while (i2 < id5Var.c) {
                yb5Var.d(i, id5Var.b(i2));
                i2++;
            }
            return;
        }
        yb5Var.j(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < id5Var.c; i6++) {
            id5Var.b(i6);
            i5 += 4;
        }
        yb5Var.l(i5);
        while (i2 < id5Var.c) {
            yb5Var.e(id5Var.b(i2));
            i2++;
        }
    }

    public static void u(int i, List list, c65 c65Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yb5 yb5Var = (yb5) c65Var.b;
        if (list instanceof ze5) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                yb5Var.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        yb5Var.j(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        yb5Var.l(i3);
        while (i2 < list.size()) {
            yb5Var.g(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void v(int i, List list, c65 c65Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yb5 yb5Var = (yb5) c65Var.b;
        if (list instanceof bd5) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                yb5Var.d(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        yb5Var.j(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        yb5Var.l(i3);
        while (i2 < list.size()) {
            yb5Var.e(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void w(int i, List list, c65 c65Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yb5 yb5Var = (yb5) c65Var.b;
        int i2 = 0;
        if (!(list instanceof id5)) {
            if (!z) {
                while (i2 < list.size()) {
                    yb5Var.h(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            yb5Var.j(i, 2);
            int iP = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iP += yb5.p(((Integer) list.get(i3)).intValue());
            }
            yb5Var.l(iP);
            while (i2 < list.size()) {
                yb5Var.i(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        id5 id5Var = (id5) list;
        if (!z) {
            while (i2 < id5Var.c) {
                yb5Var.h(i, id5Var.b(i2));
                i2++;
            }
            return;
        }
        yb5Var.j(i, 2);
        int iP2 = 0;
        for (int i4 = 0; i4 < id5Var.c; i4++) {
            iP2 += yb5.p(id5Var.b(i4));
        }
        yb5Var.l(iP2);
        while (i2 < id5Var.c) {
            yb5Var.i(id5Var.b(i2));
            i2++;
        }
    }

    public static void x(int i, List list, c65 c65Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yb5 yb5Var = (yb5) c65Var.b;
        if (list instanceof ze5) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                yb5Var.m(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        yb5Var.j(i, 2);
        int iP = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iP += yb5.p(((Long) list.get(i3)).longValue());
        }
        yb5Var.l(iP);
        while (i2 < list.size()) {
            yb5Var.n(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void y(int i, List list, c65 c65Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yb5 yb5Var = (yb5) c65Var.b;
        int i2 = 0;
        if (!(list instanceof id5)) {
            if (!z) {
                while (i2 < list.size()) {
                    yb5Var.d(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            yb5Var.j(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            yb5Var.l(i3);
            while (i2 < list.size()) {
                yb5Var.e(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        id5 id5Var = (id5) list;
        if (!z) {
            while (i2 < id5Var.c) {
                yb5Var.d(i, id5Var.b(i2));
                i2++;
            }
            return;
        }
        yb5Var.j(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < id5Var.c; i6++) {
            id5Var.b(i6);
            i5 += 4;
        }
        yb5Var.l(i5);
        while (i2 < id5Var.c) {
            yb5Var.e(id5Var.b(i2));
            i2++;
        }
    }
}
