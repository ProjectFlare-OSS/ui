package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sr5 {
    public static final ba5 a;

    static {
        kr5 kr5Var = kr5.c;
        a = new ba5(27);
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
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
    public static void b(Object obj, Object obj2) {
        mp5 mp5Var = (mp5) obj;
        ks5 ks5Var = mp5Var.zzc;
        ks5 ks5Var2 = ((mp5) obj2).zzc;
        ks5 ks5Var3 = ks5.f;
        if (!ks5Var3.equals(ks5Var2)) {
            if (ks5Var3.equals(ks5Var)) {
                int i = ks5Var.a + ks5Var2.a;
                int[] iArrCopyOf = Arrays.copyOf(ks5Var.b, i);
                System.arraycopy(ks5Var2.b, 0, iArrCopyOf, ks5Var.a, ks5Var2.a);
                Object[] objArrCopyOf = Arrays.copyOf(ks5Var.c, i);
                System.arraycopy(ks5Var2.c, 0, objArrCopyOf, ks5Var.a, ks5Var2.a);
                ks5Var = new ks5(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                ks5Var.getClass();
                if (!ks5Var2.equals(ks5Var3)) {
                    if (!ks5Var.e) {
                        ki4.r();
                        return;
                    }
                    int i2 = ks5Var.a + ks5Var2.a;
                    ks5Var.e(i2);
                    System.arraycopy(ks5Var2.b, 0, ks5Var.b, ks5Var.a, ks5Var2.a);
                    System.arraycopy(ks5Var2.c, 0, ks5Var.c, ks5Var.a, ks5Var2.a);
                    ks5Var.a = i2;
                }
            }
        }
        mp5Var.zzc = ks5Var;
    }

    public static void c(int i, List list, v15 v15Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fo5 fo5Var = (fo5) v15Var.a;
        if (list instanceof ko5) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                fo5Var.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        fo5Var.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        fo5Var.m(i3);
        while (i2 < list.size()) {
            fo5Var.p(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void d(int i, List list, v15 v15Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fo5 fo5Var = (fo5) v15Var.a;
        if (list instanceof bp5) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                fo5Var.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        fo5Var.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        fo5Var.m(i3);
        while (i2 < list.size()) {
            fo5Var.n(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void e(int i, List list, v15 v15Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fo5 fo5Var = (fo5) v15Var.a;
        int i2 = 0;
        if (!(list instanceof pq5)) {
            if (!z) {
                while (i2 < list.size()) {
                    fo5Var.g(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            fo5Var.c(i, 2);
            int iA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iA += fo5.a(((Long) list.get(i3)).longValue());
            }
            fo5Var.m(iA);
            while (i2 < list.size()) {
                fo5Var.o(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        pq5 pq5Var = (pq5) list;
        if (!z) {
            while (i2 < pq5Var.c) {
                fo5Var.g(i, pq5Var.b(i2));
                i2++;
            }
            return;
        }
        fo5Var.c(i, 2);
        int iA2 = 0;
        for (int i4 = 0; i4 < pq5Var.c; i4++) {
            iA2 += fo5.a(pq5Var.b(i4));
        }
        fo5Var.m(iA2);
        while (i2 < pq5Var.c) {
            fo5Var.o(pq5Var.b(i2));
            i2++;
        }
    }

    public static void f(int i, List list, v15 v15Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fo5 fo5Var = (fo5) v15Var.a;
        int i2 = 0;
        if (!(list instanceof pq5)) {
            if (!z) {
                while (i2 < list.size()) {
                    fo5Var.g(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            fo5Var.c(i, 2);
            int iA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iA += fo5.a(((Long) list.get(i3)).longValue());
            }
            fo5Var.m(iA);
            while (i2 < list.size()) {
                fo5Var.o(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        pq5 pq5Var = (pq5) list;
        if (!z) {
            while (i2 < pq5Var.c) {
                fo5Var.g(i, pq5Var.b(i2));
                i2++;
            }
            return;
        }
        fo5Var.c(i, 2);
        int iA2 = 0;
        for (int i4 = 0; i4 < pq5Var.c; i4++) {
            iA2 += fo5.a(pq5Var.b(i4));
        }
        fo5Var.m(iA2);
        while (i2 < pq5Var.c) {
            fo5Var.o(pq5Var.b(i2));
            i2++;
        }
    }

    public static void g(int i, List list, v15 v15Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fo5 fo5Var = (fo5) v15Var.a;
        int i2 = 0;
        if (!(list instanceof pq5)) {
            if (!z) {
                while (i2 < list.size()) {
                    long jLongValue = ((Long) list.get(i2)).longValue();
                    fo5Var.g(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i2++;
                }
                return;
            }
            fo5Var.c(i, 2);
            int iA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                long jLongValue2 = ((Long) list.get(i3)).longValue();
                iA += fo5.a((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            fo5Var.m(iA);
            while (i2 < list.size()) {
                long jLongValue3 = ((Long) list.get(i2)).longValue();
                fo5Var.o((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i2++;
            }
            return;
        }
        pq5 pq5Var = (pq5) list;
        if (!z) {
            while (i2 < pq5Var.c) {
                long jB = pq5Var.b(i2);
                fo5Var.g(i, (jB >> 63) ^ (jB + jB));
                i2++;
            }
            return;
        }
        fo5Var.c(i, 2);
        int iA2 = 0;
        for (int i4 = 0; i4 < pq5Var.c; i4++) {
            long jB2 = pq5Var.b(i4);
            iA2 += fo5.a((jB2 >> 63) ^ (jB2 + jB2));
        }
        fo5Var.m(iA2);
        while (i2 < pq5Var.c) {
            long jB3 = pq5Var.b(i2);
            fo5Var.o((jB3 >> 63) ^ (jB3 + jB3));
            i2++;
        }
    }

    public static void h(int i, List list, v15 v15Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fo5 fo5Var = (fo5) v15Var.a;
        int i2 = 0;
        if (!(list instanceof pq5)) {
            if (!z) {
                while (i2 < list.size()) {
                    fo5Var.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            fo5Var.c(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            fo5Var.m(i3);
            while (i2 < list.size()) {
                fo5Var.p(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        pq5 pq5Var = (pq5) list;
        if (!z) {
            while (i2 < pq5Var.c) {
                fo5Var.h(i, pq5Var.b(i2));
                i2++;
            }
            return;
        }
        fo5Var.c(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < pq5Var.c; i6++) {
            pq5Var.b(i6);
            i5 += 8;
        }
        fo5Var.m(i5);
        while (i2 < pq5Var.c) {
            fo5Var.p(pq5Var.b(i2));
            i2++;
        }
    }

    public static void i(int i, List list, v15 v15Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fo5 fo5Var = (fo5) v15Var.a;
        int i2 = 0;
        if (!(list instanceof pq5)) {
            if (!z) {
                while (i2 < list.size()) {
                    fo5Var.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            fo5Var.c(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            fo5Var.m(i3);
            while (i2 < list.size()) {
                fo5Var.p(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        pq5 pq5Var = (pq5) list;
        if (!z) {
            while (i2 < pq5Var.c) {
                fo5Var.h(i, pq5Var.b(i2));
                i2++;
            }
            return;
        }
        fo5Var.c(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < pq5Var.c; i6++) {
            pq5Var.b(i6);
            i5 += 8;
        }
        fo5Var.m(i5);
        while (i2 < pq5Var.c) {
            fo5Var.p(pq5Var.b(i2));
            i2++;
        }
    }

    public static void j(int i, List list, v15 v15Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fo5 fo5Var = (fo5) v15Var.a;
        int i2 = 0;
        if (!(list instanceof op5)) {
            if (!z) {
                while (i2 < list.size()) {
                    fo5Var.d(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            fo5Var.c(i, 2);
            int iA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iA += fo5.a(((Integer) list.get(i3)).intValue());
            }
            fo5Var.m(iA);
            while (i2 < list.size()) {
                fo5Var.l(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        op5 op5Var = (op5) list;
        if (!z) {
            while (i2 < op5Var.c) {
                fo5Var.d(i, op5Var.c(i2));
                i2++;
            }
            return;
        }
        fo5Var.c(i, 2);
        int iA2 = 0;
        for (int i4 = 0; i4 < op5Var.c; i4++) {
            iA2 += fo5.a(op5Var.c(i4));
        }
        fo5Var.m(iA2);
        while (i2 < op5Var.c) {
            fo5Var.l(op5Var.c(i2));
            i2++;
        }
    }

    public static void k(int i, List list, v15 v15Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fo5 fo5Var = (fo5) v15Var.a;
        int i2 = 0;
        if (!(list instanceof op5)) {
            if (!z) {
                while (i2 < list.size()) {
                    fo5Var.e(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            fo5Var.c(i, 2);
            int iS = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iS += fo5.s(((Integer) list.get(i3)).intValue());
            }
            fo5Var.m(iS);
            while (i2 < list.size()) {
                fo5Var.m(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        op5 op5Var = (op5) list;
        if (!z) {
            while (i2 < op5Var.c) {
                fo5Var.e(i, op5Var.c(i2));
                i2++;
            }
            return;
        }
        fo5Var.c(i, 2);
        int iS2 = 0;
        for (int i4 = 0; i4 < op5Var.c; i4++) {
            iS2 += fo5.s(op5Var.c(i4));
        }
        fo5Var.m(iS2);
        while (i2 < op5Var.c) {
            fo5Var.m(op5Var.c(i2));
            i2++;
        }
    }

    public static void l(int i, List list, v15 v15Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fo5 fo5Var = (fo5) v15Var.a;
        int i2 = 0;
        if (!(list instanceof op5)) {
            if (!z) {
                while (i2 < list.size()) {
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    fo5Var.e(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i2++;
                }
                return;
            }
            fo5Var.c(i, 2);
            int iS = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iS += fo5.s((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            fo5Var.m(iS);
            while (i2 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                fo5Var.m((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i2++;
            }
            return;
        }
        op5 op5Var = (op5) list;
        if (!z) {
            while (i2 < op5Var.c) {
                int iC = op5Var.c(i2);
                fo5Var.e(i, (iC >> 31) ^ (iC + iC));
                i2++;
            }
            return;
        }
        fo5Var.c(i, 2);
        int iS2 = 0;
        for (int i4 = 0; i4 < op5Var.c; i4++) {
            int iC2 = op5Var.c(i4);
            iS2 += fo5.s((iC2 >> 31) ^ (iC2 + iC2));
        }
        fo5Var.m(iS2);
        while (i2 < op5Var.c) {
            int iC3 = op5Var.c(i2);
            fo5Var.m((iC3 >> 31) ^ (iC3 + iC3));
            i2++;
        }
    }

    public static void m(int i, List list, v15 v15Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fo5 fo5Var = (fo5) v15Var.a;
        int i2 = 0;
        if (!(list instanceof op5)) {
            if (!z) {
                while (i2 < list.size()) {
                    fo5Var.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            fo5Var.c(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            fo5Var.m(i3);
            while (i2 < list.size()) {
                fo5Var.n(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        op5 op5Var = (op5) list;
        if (!z) {
            while (i2 < op5Var.c) {
                fo5Var.f(i, op5Var.c(i2));
                i2++;
            }
            return;
        }
        fo5Var.c(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < op5Var.c; i6++) {
            op5Var.c(i6);
            i5 += 4;
        }
        fo5Var.m(i5);
        while (i2 < op5Var.c) {
            fo5Var.n(op5Var.c(i2));
            i2++;
        }
    }

    public static void n(int i, List list, v15 v15Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fo5 fo5Var = (fo5) v15Var.a;
        int i2 = 0;
        if (!(list instanceof op5)) {
            if (!z) {
                while (i2 < list.size()) {
                    fo5Var.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            fo5Var.c(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            fo5Var.m(i3);
            while (i2 < list.size()) {
                fo5Var.n(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        op5 op5Var = (op5) list;
        if (!z) {
            while (i2 < op5Var.c) {
                fo5Var.f(i, op5Var.c(i2));
                i2++;
            }
            return;
        }
        fo5Var.c(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < op5Var.c; i6++) {
            op5Var.c(i6);
            i5 += 4;
        }
        fo5Var.m(i5);
        while (i2 < op5Var.c) {
            fo5Var.n(op5Var.c(i2));
            i2++;
        }
    }

    public static void o(int i, List list, v15 v15Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fo5 fo5Var = (fo5) v15Var.a;
        int i2 = 0;
        if (!(list instanceof op5)) {
            if (!z) {
                while (i2 < list.size()) {
                    fo5Var.d(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            fo5Var.c(i, 2);
            int iA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iA += fo5.a(((Integer) list.get(i3)).intValue());
            }
            fo5Var.m(iA);
            while (i2 < list.size()) {
                fo5Var.l(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        op5 op5Var = (op5) list;
        if (!z) {
            while (i2 < op5Var.c) {
                fo5Var.d(i, op5Var.c(i2));
                i2++;
            }
            return;
        }
        fo5Var.c(i, 2);
        int iA2 = 0;
        for (int i4 = 0; i4 < op5Var.c; i4++) {
            iA2 += fo5.a(op5Var.c(i4));
        }
        fo5Var.m(iA2);
        while (i2 < op5Var.c) {
            fo5Var.l(op5Var.c(i2));
            i2++;
        }
    }

    public static void p(int i, List list, v15 v15Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fo5 fo5Var = (fo5) v15Var.a;
        if (list instanceof nn5) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                boolean zBooleanValue = ((Boolean) list.get(i2)).booleanValue();
                fo5Var.m(i << 3);
                fo5Var.k(zBooleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        fo5Var.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        fo5Var.m(i3);
        while (i2 < list.size()) {
            fo5Var.k(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static int q(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof pq5)) {
            int iA = 0;
            while (i < size) {
                iA += fo5.a(((Long) list.get(i)).longValue());
                i++;
            }
            return iA;
        }
        pq5 pq5Var = (pq5) list;
        int iA2 = 0;
        while (i < size) {
            iA2 += fo5.a(pq5Var.b(i));
            i++;
        }
        return iA2;
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof pq5)) {
            int iA = 0;
            while (i < size) {
                iA += fo5.a(((Long) list.get(i)).longValue());
                i++;
            }
            return iA;
        }
        pq5 pq5Var = (pq5) list;
        int iA2 = 0;
        while (i < size) {
            iA2 += fo5.a(pq5Var.b(i));
            i++;
        }
        return iA2;
    }

    public static int s(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof pq5)) {
            int iA = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iA += fo5.a((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
            return iA;
        }
        pq5 pq5Var = (pq5) list;
        int iA2 = 0;
        while (i < size) {
            long jB = pq5Var.b(i);
            iA2 += fo5.a((jB >> 63) ^ (jB + jB));
            i++;
        }
        return iA2;
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof op5)) {
            int iA = 0;
            while (i < size) {
                iA += fo5.a(((Integer) list.get(i)).intValue());
                i++;
            }
            return iA;
        }
        op5 op5Var = (op5) list;
        int iA2 = 0;
        while (i < size) {
            iA2 += fo5.a(op5Var.c(i));
            i++;
        }
        return iA2;
    }

    public static int u(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof op5)) {
            int iA = 0;
            while (i < size) {
                iA += fo5.a(((Integer) list.get(i)).intValue());
                i++;
            }
            return iA;
        }
        op5 op5Var = (op5) list;
        int iA2 = 0;
        while (i < size) {
            iA2 += fo5.a(op5Var.c(i));
            i++;
        }
        return iA2;
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof op5)) {
            int iS = 0;
            while (i < size) {
                iS += fo5.s(((Integer) list.get(i)).intValue());
                i++;
            }
            return iS;
        }
        op5 op5Var = (op5) list;
        int iS2 = 0;
        while (i < size) {
            iS2 += fo5.s(op5Var.c(i));
            i++;
        }
        return iS2;
    }

    public static int w(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof op5)) {
            int iS = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iS += fo5.s((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iS;
        }
        op5 op5Var = (op5) list;
        int iS2 = 0;
        while (i < size) {
            int iC = op5Var.c(i);
            iS2 += fo5.s((iC >> 31) ^ (iC + iC));
            i++;
        }
        return iS2;
    }

    public static int x(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (fo5.s(i << 3) + 4) * size;
    }

    public static int y(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (fo5.s(i << 3) + 8) * size;
    }
}
