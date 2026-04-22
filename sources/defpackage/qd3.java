package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qd3 {
    public static final Class a;
    public static final c54 b;
    public static final c54 c;

    static {
        Class<?> cls;
        Class<?> cls2;
        ny2 ny2Var = ny2.c;
        c54 c54Var = null;
        try {
            cls = Class.forName("com.google.crypto.tink.shaded.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            ny2 ny2Var2 = ny2.c;
            try {
                cls2 = Class.forName("com.google.crypto.tink.shaded.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                c54Var = (c54) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = c54Var;
        c = new c54();
    }

    public static int a(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof ol1)) {
            int iG = 0;
            while (i < size) {
                iG += d50.g(((Integer) list.get(i)).intValue());
                i++;
            }
            return iG;
        }
        ol1 ol1Var = (ol1) list;
        int iG2 = 0;
        while (i < size) {
            iG2 += d50.g(ol1Var.c(i));
            i++;
        }
        return iG2;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (d50.e(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (d50.e(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof ol1)) {
            int iG = 0;
            while (i < size) {
                iG += d50.g(((Integer) list.get(i)).intValue());
                i++;
            }
            return iG;
        }
        ol1 ol1Var = (ol1) list;
        int iG2 = 0;
        while (i < size) {
            iG2 += d50.g(ol1Var.c(i));
            i++;
        }
        return iG2;
    }

    public static int e(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof i02)) {
            int iG = 0;
            while (i < size) {
                iG += d50.g(((Long) list.get(i)).longValue());
                i++;
            }
            return iG;
        }
        i02 i02Var = (i02) list;
        int iG2 = 0;
        while (i < size) {
            iG2 += d50.g(i02Var.c(i));
            i++;
        }
        return iG2;
    }

    public static int f(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof ol1)) {
            int iB = 0;
            while (i < size) {
                iB += d50.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return iB;
        }
        ol1 ol1Var = (ol1) list;
        int iB2 = 0;
        while (i < size) {
            iB2 += d50.b(ol1Var.c(i));
            i++;
        }
        return iB2;
    }

    public static int g(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof i02)) {
            int iC = 0;
            while (i < size) {
                iC += d50.c(((Long) list.get(i)).longValue());
                i++;
            }
            return iC;
        }
        i02 i02Var = (i02) list;
        int iC2 = 0;
        while (i < size) {
            iC2 += d50.c(i02Var.c(i));
            i++;
        }
        return iC2;
    }

    public static int h(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof ol1)) {
            int iF = 0;
            while (i < size) {
                iF += d50.f(((Integer) list.get(i)).intValue());
                i++;
            }
            return iF;
        }
        ol1 ol1Var = (ol1) list;
        int iF2 = 0;
        while (i < size) {
            iF2 += d50.f(ol1Var.c(i));
            i++;
        }
        return iF2;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof i02)) {
            int iG = 0;
            while (i < size) {
                iG += d50.g(((Long) list.get(i)).longValue());
                i++;
            }
            return iG;
        }
        i02 i02Var = (i02) list;
        int iG2 = 0;
        while (i < size) {
            iG2 += d50.g(i02Var.c(i));
            i++;
        }
        return iG2;
    }

    public static Object j(Object obj, int i, jm1 jm1Var, Object obj2, c54 c54Var) {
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
    public static void k(c54 c54Var, Object obj, Object obj2) {
        c54Var.getClass();
        ja1 ja1Var = (ja1) obj;
        z44 z44Var = ja1Var.unknownFields;
        z44 z44Var2 = ((ja1) obj2).unknownFields;
        z44 z44Var3 = z44.f;
        if (!z44Var3.equals(z44Var2)) {
            if (z44Var3.equals(z44Var)) {
                int i = z44Var.a + z44Var2.a;
                int[] iArrCopyOf = Arrays.copyOf(z44Var.b, i);
                System.arraycopy(z44Var2.b, 0, iArrCopyOf, z44Var.a, z44Var2.a);
                Object[] objArrCopyOf = Arrays.copyOf(z44Var.c, i);
                System.arraycopy(z44Var2.c, 0, objArrCopyOf, z44Var.a, z44Var2.a);
                z44Var = new z44(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                z44Var.getClass();
                if (!z44Var2.equals(z44Var3)) {
                    if (!z44Var.e) {
                        ki4.r();
                        return;
                    }
                    int i2 = z44Var.a + z44Var2.a;
                    z44Var.a(i2);
                    System.arraycopy(z44Var2.b, 0, z44Var.b, z44Var.a, z44Var2.a);
                    System.arraycopy(z44Var2.c, 0, z44Var.c, z44Var.a, z44Var2.a);
                    z44Var.a = i2;
                }
            }
        }
        ja1Var.unknownFields = z44Var;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void m(int i, List list, wa1 wa1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof vu;
        d50 d50Var = (d50) wa1Var.b;
        int i2 = 0;
        if (z2) {
            if (z) {
                d50Var.t(i, 2);
                d50Var.v(0);
                return;
            }
            return;
        }
        if (!z) {
            while (i2 < list.size()) {
                d50Var.j(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        d50Var.t(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            Logger logger = d50.b;
            i3++;
        }
        d50Var.v(i3);
        while (i2 < list.size()) {
            d50Var.i(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void n(int i, List list, wa1 wa1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof hq0;
        d50 d50Var = (d50) wa1Var.b;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    double dDoubleValue = ((Double) list.get(i2)).doubleValue();
                    d50Var.getClass();
                    d50Var.n(i, Double.doubleToRawLongBits(dDoubleValue));
                    i2++;
                }
                return;
            }
            d50Var.t(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Double) list.get(i4)).getClass();
                Logger logger = d50.b;
                i3 += 8;
            }
            d50Var.v(i3);
            while (i2 < list.size()) {
                d50Var.o(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        hq0 hq0Var = (hq0) list;
        if (!z) {
            while (i2 < 0) {
                hq0Var.c(i2);
                double d = hq0Var.b[i2];
                d50Var.getClass();
                d50Var.n(i, Double.doubleToRawLongBits(d));
                i2++;
            }
            return;
        }
        d50Var.t(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < 0; i6++) {
            hq0Var.c(i6);
            double d2 = hq0Var.b[i6];
            Logger logger2 = d50.b;
            i5 += 8;
        }
        d50Var.v(i5);
        while (i2 < 0) {
            hq0Var.c(i2);
            d50Var.o(Double.doubleToRawLongBits(hq0Var.b[i2]));
            i2++;
        }
    }

    public static void o(int i, List list, wa1 wa1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof ol1;
        d50 d50Var = (d50) wa1Var.b;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    d50Var.p(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            d50Var.t(i, 2);
            int iG = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iG += d50.g(((Integer) list.get(i3)).intValue());
            }
            d50Var.v(iG);
            while (i2 < list.size()) {
                d50Var.q(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ol1 ol1Var = (ol1) list;
        if (!z) {
            while (i2 < 0) {
                d50Var.p(i, ol1Var.c(i2));
                i2++;
            }
            return;
        }
        d50Var.t(i, 2);
        int iG2 = 0;
        for (int i4 = 0; i4 < 0; i4++) {
            iG2 += d50.g(ol1Var.c(i4));
        }
        d50Var.v(iG2);
        while (i2 < 0) {
            d50Var.q(ol1Var.c(i2));
            i2++;
        }
    }

    public static void p(int i, List list, wa1 wa1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof ol1;
        d50 d50Var = (d50) wa1Var.b;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    d50Var.l(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            d50Var.t(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                Logger logger = d50.b;
                i3 += 4;
            }
            d50Var.v(i3);
            while (i2 < list.size()) {
                d50Var.m(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ol1 ol1Var = (ol1) list;
        if (!z) {
            while (i2 < 0) {
                d50Var.l(i, ol1Var.c(i2));
                i2++;
            }
            return;
        }
        d50Var.t(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < 0; i6++) {
            ol1Var.c(i6);
            Logger logger2 = d50.b;
            i5 += 4;
        }
        d50Var.v(i5);
        while (i2 < 0) {
            d50Var.m(ol1Var.c(i2));
            i2++;
        }
    }

    public static void q(int i, List list, wa1 wa1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof i02;
        d50 d50Var = (d50) wa1Var.b;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    d50Var.n(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            d50Var.t(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                Logger logger = d50.b;
                i3 += 8;
            }
            d50Var.v(i3);
            while (i2 < list.size()) {
                d50Var.o(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        i02 i02Var = (i02) list;
        if (!z) {
            while (i2 < 0) {
                d50Var.n(i, i02Var.c(i2));
                i2++;
            }
            return;
        }
        d50Var.t(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < 0; i6++) {
            i02Var.c(i6);
            Logger logger2 = d50.b;
            i5 += 8;
        }
        d50Var.v(i5);
        while (i2 < 0) {
            d50Var.o(i02Var.c(i2));
            i2++;
        }
    }

    public static void r(int i, List list, wa1 wa1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof t21;
        d50 d50Var = (d50) wa1Var.b;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    float fFloatValue = ((Float) list.get(i2)).floatValue();
                    d50Var.getClass();
                    d50Var.l(i, Float.floatToRawIntBits(fFloatValue));
                    i2++;
                }
                return;
            }
            d50Var.t(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Float) list.get(i4)).getClass();
                Logger logger = d50.b;
                i3 += 4;
            }
            d50Var.v(i3);
            while (i2 < list.size()) {
                d50Var.m(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        t21 t21Var = (t21) list;
        if (!z) {
            while (i2 < 0) {
                t21Var.c(i2);
                float f = t21Var.b[i2];
                d50Var.getClass();
                d50Var.l(i, Float.floatToRawIntBits(f));
                i2++;
            }
            return;
        }
        d50Var.t(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < 0; i6++) {
            t21Var.c(i6);
            float f2 = t21Var.b[i6];
            Logger logger2 = d50.b;
            i5 += 4;
        }
        d50Var.v(i5);
        while (i2 < 0) {
            t21Var.c(i2);
            d50Var.m(Float.floatToRawIntBits(t21Var.b[i2]));
            i2++;
        }
    }

    public static void s(int i, List list, wa1 wa1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof ol1;
        d50 d50Var = (d50) wa1Var.b;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    d50Var.p(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            d50Var.t(i, 2);
            int iG = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iG += d50.g(((Integer) list.get(i3)).intValue());
            }
            d50Var.v(iG);
            while (i2 < list.size()) {
                d50Var.q(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ol1 ol1Var = (ol1) list;
        if (!z) {
            while (i2 < 0) {
                d50Var.p(i, ol1Var.c(i2));
                i2++;
            }
            return;
        }
        d50Var.t(i, 2);
        int iG2 = 0;
        for (int i4 = 0; i4 < 0; i4++) {
            iG2 += d50.g(ol1Var.c(i4));
        }
        d50Var.v(iG2);
        while (i2 < 0) {
            d50Var.q(ol1Var.c(i2));
            i2++;
        }
    }

    public static void t(int i, List list, wa1 wa1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof i02;
        d50 d50Var = (d50) wa1Var.b;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    d50Var.w(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            d50Var.t(i, 2);
            int iG = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iG += d50.g(((Long) list.get(i3)).longValue());
            }
            d50Var.v(iG);
            while (i2 < list.size()) {
                d50Var.x(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        i02 i02Var = (i02) list;
        if (!z) {
            while (i2 < 0) {
                d50Var.w(i, i02Var.c(i2));
                i2++;
            }
            return;
        }
        d50Var.t(i, 2);
        int iG2 = 0;
        for (int i4 = 0; i4 < 0; i4++) {
            iG2 += d50.g(i02Var.c(i4));
        }
        d50Var.v(iG2);
        while (i2 < 0) {
            d50Var.x(i02Var.c(i2));
            i2++;
        }
    }

    public static void u(int i, List list, wa1 wa1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof ol1;
        d50 d50Var = (d50) wa1Var.b;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    d50Var.l(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            d50Var.t(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                Logger logger = d50.b;
                i3 += 4;
            }
            d50Var.v(i3);
            while (i2 < list.size()) {
                d50Var.m(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ol1 ol1Var = (ol1) list;
        if (!z) {
            while (i2 < 0) {
                d50Var.l(i, ol1Var.c(i2));
                i2++;
            }
            return;
        }
        d50Var.t(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < 0; i6++) {
            ol1Var.c(i6);
            Logger logger2 = d50.b;
            i5 += 4;
        }
        d50Var.v(i5);
        while (i2 < 0) {
            d50Var.m(ol1Var.c(i2));
            i2++;
        }
    }

    public static void v(int i, List list, wa1 wa1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof i02;
        d50 d50Var = (d50) wa1Var.b;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    d50Var.n(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            d50Var.t(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                Logger logger = d50.b;
                i3 += 8;
            }
            d50Var.v(i3);
            while (i2 < list.size()) {
                d50Var.o(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        i02 i02Var = (i02) list;
        if (!z) {
            while (i2 < 0) {
                d50Var.n(i, i02Var.c(i2));
                i2++;
            }
            return;
        }
        d50Var.t(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < 0; i6++) {
            i02Var.c(i6);
            Logger logger2 = d50.b;
            i5 += 8;
        }
        d50Var.v(i5);
        while (i2 < 0) {
            d50Var.o(i02Var.c(i2));
            i2++;
        }
    }

    public static void w(int i, List list, wa1 wa1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof ol1;
        d50 d50Var = (d50) wa1Var.b;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    d50Var.u(i, (iIntValue >> 31) ^ (iIntValue << 1));
                    i2++;
                }
                return;
            }
            d50Var.t(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iB += d50.b(((Integer) list.get(i3)).intValue());
            }
            d50Var.v(iB);
            while (i2 < list.size()) {
                int iIntValue2 = ((Integer) list.get(i2)).intValue();
                d50Var.v((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                i2++;
            }
            return;
        }
        ol1 ol1Var = (ol1) list;
        if (!z) {
            while (i2 < 0) {
                int iC = ol1Var.c(i2);
                d50Var.u(i, (iC >> 31) ^ (iC << 1));
                i2++;
            }
            return;
        }
        d50Var.t(i, 2);
        int iB2 = 0;
        for (int i4 = 0; i4 < 0; i4++) {
            iB2 += d50.b(ol1Var.c(i4));
        }
        d50Var.v(iB2);
        while (i2 < 0) {
            int iC2 = ol1Var.c(i2);
            d50Var.v((iC2 >> 31) ^ (iC2 << 1));
            i2++;
        }
    }

    public static void x(int i, List list, wa1 wa1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof i02;
        d50 d50Var = (d50) wa1Var.b;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    long jLongValue = ((Long) list.get(i2)).longValue();
                    d50Var.w(i, (jLongValue >> 63) ^ (jLongValue << 1));
                    i2++;
                }
                return;
            }
            d50Var.t(i, 2);
            int iC = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iC += d50.c(((Long) list.get(i3)).longValue());
            }
            d50Var.v(iC);
            while (i2 < list.size()) {
                long jLongValue2 = ((Long) list.get(i2)).longValue();
                d50Var.x((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                i2++;
            }
            return;
        }
        i02 i02Var = (i02) list;
        if (!z) {
            while (i2 < 0) {
                long jC = i02Var.c(i2);
                d50Var.w(i, (jC >> 63) ^ (jC << 1));
                i2++;
            }
            return;
        }
        d50Var.t(i, 2);
        int iC2 = 0;
        for (int i4 = 0; i4 < 0; i4++) {
            iC2 += d50.c(i02Var.c(i4));
        }
        d50Var.v(iC2);
        while (i2 < 0) {
            long jC2 = i02Var.c(i2);
            d50Var.x((jC2 >> 63) ^ (jC2 << 1));
            i2++;
        }
    }

    public static void y(int i, List list, wa1 wa1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof ol1;
        d50 d50Var = (d50) wa1Var.b;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    d50Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            d50Var.t(i, 2);
            int iF = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iF += d50.f(((Integer) list.get(i3)).intValue());
            }
            d50Var.v(iF);
            while (i2 < list.size()) {
                d50Var.v(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ol1 ol1Var = (ol1) list;
        if (!z) {
            while (i2 < 0) {
                d50Var.u(i, ol1Var.c(i2));
                i2++;
            }
            return;
        }
        d50Var.t(i, 2);
        int iF2 = 0;
        for (int i4 = 0; i4 < 0; i4++) {
            iF2 += d50.f(ol1Var.c(i4));
        }
        d50Var.v(iF2);
        while (i2 < 0) {
            d50Var.v(ol1Var.c(i2));
            i2++;
        }
    }

    public static void z(int i, List list, wa1 wa1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof i02;
        d50 d50Var = (d50) wa1Var.b;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    d50Var.w(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            d50Var.t(i, 2);
            int iG = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iG += d50.g(((Long) list.get(i3)).longValue());
            }
            d50Var.v(iG);
            while (i2 < list.size()) {
                d50Var.x(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        i02 i02Var = (i02) list;
        if (!z) {
            while (i2 < 0) {
                d50Var.w(i, i02Var.c(i2));
                i2++;
            }
            return;
        }
        d50Var.t(i, 2);
        int iG2 = 0;
        for (int i4 = 0; i4 < 0; i4++) {
            iG2 += d50.g(i02Var.c(i4));
        }
        d50Var.v(iG2);
        while (i2 < 0) {
            d50Var.x(i02Var.c(i2));
            i2++;
        }
    }
}
