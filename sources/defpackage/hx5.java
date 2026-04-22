package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hx5 {
    public static final ba5 a;

    static {
        int i = ot5.a;
        a = new ba5(29);
    }

    public static void a(int i, List list, c65 c65Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        mu5 mu5Var = (mu5) c65Var.b;
        int i2 = 0;
        if (!(list instanceof mv5)) {
            if (!z) {
                while (i2 < list.size()) {
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    mu5Var.C0(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i2++;
                }
                return;
            }
            mu5Var.B0(i, 2);
            int iL0 = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iL0 += mu5.l0((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            mu5Var.D0(iL0);
            while (i2 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                mu5Var.D0((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i2++;
            }
            return;
        }
        mv5 mv5Var = (mv5) list;
        if (!z) {
            while (i2 < mv5Var.c) {
                int iB = mv5Var.b(i2);
                mu5Var.C0(i, (iB >> 31) ^ (iB + iB));
                i2++;
            }
            return;
        }
        mu5Var.B0(i, 2);
        int iL02 = 0;
        for (int i4 = 0; i4 < mv5Var.c; i4++) {
            int iB2 = mv5Var.b(i4);
            iL02 += mu5.l0((iB2 >> 31) ^ (iB2 + iB2));
        }
        mu5Var.D0(iL02);
        while (i2 < mv5Var.c) {
            int iB3 = mv5Var.b(i2);
            mu5Var.D0((iB3 >> 31) ^ (iB3 + iB3));
            i2++;
        }
    }

    public static void b(int i, List list, c65 c65Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        mu5 mu5Var = (mu5) c65Var.b;
        if (list instanceof iw5) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                mu5Var.E0(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i2++;
            }
            return;
        }
        mu5Var.B0(i, 2);
        int iM0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iM0 += mu5.m0((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        mu5Var.D0(iM0);
        while (i2 < list.size()) {
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            mu5Var.F0((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i2++;
        }
    }

    public static void c(int i, List list, c65 c65Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        mu5 mu5Var = (mu5) c65Var.b;
        int i2 = 0;
        if (!(list instanceof mv5)) {
            if (!z) {
                while (i2 < list.size()) {
                    mu5Var.C0(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            mu5Var.B0(i, 2);
            int iL0 = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iL0 += mu5.l0(((Integer) list.get(i3)).intValue());
            }
            mu5Var.D0(iL0);
            while (i2 < list.size()) {
                mu5Var.D0(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        mv5 mv5Var = (mv5) list;
        if (!z) {
            while (i2 < mv5Var.c) {
                mu5Var.C0(i, mv5Var.b(i2));
                i2++;
            }
            return;
        }
        mu5Var.B0(i, 2);
        int iL02 = 0;
        for (int i4 = 0; i4 < mv5Var.c; i4++) {
            iL02 += mu5.l0(mv5Var.b(i4));
        }
        mu5Var.D0(iL02);
        while (i2 < mv5Var.c) {
            mu5Var.D0(mv5Var.b(i2));
            i2++;
        }
    }

    public static void d(int i, List list, c65 c65Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        mu5 mu5Var = (mu5) c65Var.b;
        if (list instanceof iw5) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                mu5Var.E0(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        mu5Var.B0(i, 2);
        int iM0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM0 += mu5.m0(((Long) list.get(i3)).longValue());
        }
        mu5Var.D0(iM0);
        while (i2 < list.size()) {
            mu5Var.F0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int f(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof mv5)) {
            int iM0 = 0;
            while (i < size) {
                iM0 += mu5.m0(((Integer) list.get(i)).intValue());
                i++;
            }
            return iM0;
        }
        mv5 mv5Var = (mv5) list;
        int iM02 = 0;
        while (i < size) {
            iM02 += mu5.m0(mv5Var.b(i));
            i++;
        }
        return iM02;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (mu5.l0(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (mu5.l0(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof mv5)) {
            int iM0 = 0;
            while (i < size) {
                iM0 += mu5.m0(((Integer) list.get(i)).intValue());
                i++;
            }
            return iM0;
        }
        mv5 mv5Var = (mv5) list;
        int iM02 = 0;
        while (i < size) {
            iM02 += mu5.m0(mv5Var.b(i));
            i++;
        }
        return iM02;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof iw5) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iM0 = 0;
        for (int i = 0; i < size; i++) {
            iM0 += mu5.m0(((Long) list.get(i)).longValue());
        }
        return iM0;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof mv5)) {
            int iL0 = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iL0 += mu5.l0((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iL0;
        }
        mv5 mv5Var = (mv5) list;
        int iL02 = 0;
        while (i < size) {
            int iB = mv5Var.b(i);
            iL02 += mu5.l0((iB >> 31) ^ (iB + iB));
            i++;
        }
        return iL02;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof iw5) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iM0 = 0;
        for (int i = 0; i < size; i++) {
            long jLongValue = ((Long) list.get(i)).longValue();
            iM0 += mu5.m0((jLongValue >> 63) ^ (jLongValue + jLongValue));
        }
        return iM0;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof mv5)) {
            int iL0 = 0;
            while (i < size) {
                iL0 += mu5.l0(((Integer) list.get(i)).intValue());
                i++;
            }
            return iL0;
        }
        mv5 mv5Var = (mv5) list;
        int iL02 = 0;
        while (i < size) {
            iL02 += mu5.l0(mv5Var.b(i));
            i++;
        }
        return iL02;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof iw5) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iM0 = 0;
        for (int i = 0; i < size; i++) {
            iM0 += mu5.m0(((Long) list.get(i)).longValue());
        }
        return iM0;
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
    public static void o(Object obj, Object obj2) {
        lv5 lv5Var = (lv5) obj;
        lx5 lx5Var = lv5Var.zzc;
        lx5 lx5Var2 = ((lv5) obj2).zzc;
        lx5 lx5Var3 = lx5.e;
        if (!lx5Var3.equals(lx5Var2)) {
            if (lx5Var3.equals(lx5Var)) {
                lx5Var.getClass();
                lx5Var2.getClass();
                int[] iArrCopyOf = Arrays.copyOf(lx5Var.a, 0);
                System.arraycopy(lx5Var2.a, 0, iArrCopyOf, 0, 0);
                Object[] objArrCopyOf = Arrays.copyOf(lx5Var.b, 0);
                System.arraycopy(lx5Var2.b, 0, objArrCopyOf, 0, 0);
                lx5Var = new lx5(iArrCopyOf, objArrCopyOf, true);
            } else {
                lx5Var.getClass();
                if (!lx5Var2.equals(lx5Var3)) {
                    if (!lx5Var.d) {
                        ki4.r();
                        return;
                    } else {
                        System.arraycopy(lx5Var2.a, 0, lx5Var.a, 0, 0);
                        System.arraycopy(lx5Var2.b, 0, lx5Var.b, 0, 0);
                    }
                }
            }
        }
        lv5Var.zzc = lx5Var;
    }

    public static void p(int i, List list, c65 c65Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        mu5 mu5Var = (mu5) c65Var.b;
        if (list instanceof qt5) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                byte bBooleanValue = ((Boolean) list.get(i2)).booleanValue();
                mu5Var.o0(11);
                mu5Var.r0(i << 3);
                byte[] bArr = mu5Var.m;
                int i3 = mu5Var.o;
                bArr[i3] = bBooleanValue;
                mu5Var.o = i3 + 1;
                i2++;
            }
            return;
        }
        mu5Var.B0(i, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Boolean) list.get(i5)).getClass();
            i4++;
        }
        mu5Var.D0(i4);
        while (i2 < list.size()) {
            byte bBooleanValue2 = ((Boolean) list.get(i2)).booleanValue();
            if (mu5Var.o == mu5Var.n) {
                mu5Var.n0();
            }
            byte[] bArr2 = mu5Var.m;
            int i6 = mu5Var.o;
            bArr2[i6] = bBooleanValue2;
            mu5Var.o = i6 + 1;
            i2++;
        }
    }

    public static void q(int i, List list, c65 c65Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        mu5 mu5Var = (mu5) c65Var.b;
        if (list instanceof qu5) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                mu5Var.w0(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        mu5Var.B0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        mu5Var.D0(i3);
        while (i2 < list.size()) {
            mu5Var.x0(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, c65 c65Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        mu5 mu5Var = (mu5) c65Var.b;
        int i2 = 0;
        if (!(list instanceof mv5)) {
            if (!z) {
                while (i2 < list.size()) {
                    mu5Var.y0(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            mu5Var.B0(i, 2);
            int iM0 = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iM0 += mu5.m0(((Integer) list.get(i3)).intValue());
            }
            mu5Var.D0(iM0);
            while (i2 < list.size()) {
                mu5Var.z0(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        mv5 mv5Var = (mv5) list;
        if (!z) {
            while (i2 < mv5Var.c) {
                mu5Var.y0(i, mv5Var.b(i2));
                i2++;
            }
            return;
        }
        mu5Var.B0(i, 2);
        int iM02 = 0;
        for (int i4 = 0; i4 < mv5Var.c; i4++) {
            iM02 += mu5.m0(mv5Var.b(i4));
        }
        mu5Var.D0(iM02);
        while (i2 < mv5Var.c) {
            mu5Var.z0(mv5Var.b(i2));
            i2++;
        }
    }

    public static void s(int i, List list, c65 c65Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        mu5 mu5Var = (mu5) c65Var.b;
        int i2 = 0;
        if (!(list instanceof mv5)) {
            if (!z) {
                while (i2 < list.size()) {
                    mu5Var.u0(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            mu5Var.B0(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            mu5Var.D0(i3);
            while (i2 < list.size()) {
                mu5Var.v0(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        mv5 mv5Var = (mv5) list;
        if (!z) {
            while (i2 < mv5Var.c) {
                mu5Var.u0(i, mv5Var.b(i2));
                i2++;
            }
            return;
        }
        mu5Var.B0(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < mv5Var.c; i6++) {
            mv5Var.b(i6);
            i5 += 4;
        }
        mu5Var.D0(i5);
        while (i2 < mv5Var.c) {
            mu5Var.v0(mv5Var.b(i2));
            i2++;
        }
    }

    public static void t(int i, List list, c65 c65Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        mu5 mu5Var = (mu5) c65Var.b;
        if (list instanceof iw5) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                mu5Var.w0(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        mu5Var.B0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        mu5Var.D0(i3);
        while (i2 < list.size()) {
            mu5Var.x0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, c65 c65Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        mu5 mu5Var = (mu5) c65Var.b;
        if (list instanceof fv5) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                mu5Var.u0(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        mu5Var.B0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        mu5Var.D0(i3);
        while (i2 < list.size()) {
            mu5Var.v0(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, c65 c65Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        mu5 mu5Var = (mu5) c65Var.b;
        int i2 = 0;
        if (!(list instanceof mv5)) {
            if (!z) {
                while (i2 < list.size()) {
                    mu5Var.y0(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            mu5Var.B0(i, 2);
            int iM0 = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iM0 += mu5.m0(((Integer) list.get(i3)).intValue());
            }
            mu5Var.D0(iM0);
            while (i2 < list.size()) {
                mu5Var.z0(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        mv5 mv5Var = (mv5) list;
        if (!z) {
            while (i2 < mv5Var.c) {
                mu5Var.y0(i, mv5Var.b(i2));
                i2++;
            }
            return;
        }
        mu5Var.B0(i, 2);
        int iM02 = 0;
        for (int i4 = 0; i4 < mv5Var.c; i4++) {
            iM02 += mu5.m0(mv5Var.b(i4));
        }
        mu5Var.D0(iM02);
        while (i2 < mv5Var.c) {
            mu5Var.z0(mv5Var.b(i2));
            i2++;
        }
    }

    public static void w(int i, List list, c65 c65Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        mu5 mu5Var = (mu5) c65Var.b;
        if (list instanceof iw5) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                mu5Var.E0(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        mu5Var.B0(i, 2);
        int iM0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM0 += mu5.m0(((Long) list.get(i3)).longValue());
        }
        mu5Var.D0(iM0);
        while (i2 < list.size()) {
            mu5Var.F0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, c65 c65Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        mu5 mu5Var = (mu5) c65Var.b;
        int i2 = 0;
        if (!(list instanceof mv5)) {
            if (!z) {
                while (i2 < list.size()) {
                    mu5Var.u0(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            mu5Var.B0(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            mu5Var.D0(i3);
            while (i2 < list.size()) {
                mu5Var.v0(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        mv5 mv5Var = (mv5) list;
        if (!z) {
            while (i2 < mv5Var.c) {
                mu5Var.u0(i, mv5Var.b(i2));
                i2++;
            }
            return;
        }
        mu5Var.B0(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < mv5Var.c; i6++) {
            mv5Var.b(i6);
            i5 += 4;
        }
        mu5Var.D0(i5);
        while (i2 < mv5Var.c) {
            mu5Var.v0(mv5Var.b(i2));
            i2++;
        }
    }

    public static void y(int i, List list, c65 c65Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        mu5 mu5Var = (mu5) c65Var.b;
        if (list instanceof iw5) {
            ki4.p();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                mu5Var.w0(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        mu5Var.B0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        mu5Var.D0(i3);
        while (i2 < list.size()) {
            mu5Var.x0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}
