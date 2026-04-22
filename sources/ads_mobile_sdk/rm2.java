package ads_mobile_sdk;

import defpackage.bu4;
import defpackage.cz4;
import defpackage.ki4;
import defpackage.lo4;
import defpackage.lv4;
import defpackage.mk4;
import defpackage.ro4;
import defpackage.sr4;
import defpackage.uo4;
import defpackage.xm4;
import defpackage.xt4;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rm2 {
    public static final Class a;
    public static final bu4 b;
    public static final lv4 c;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0020 A[Catch: all -> 0x002b, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x002b, blocks: (B:9:0x0010, B:17:0x0020), top: B:24:0x0010 }] */
    static {
        /*
            boolean r0 = ads_mobile_sdk.jc.b
            r1 = 0
            if (r0 == 0) goto L6
            goto Ld
        L6:
            java.lang.String r0 = "com.google.protobuf.GeneratedMessage"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.Throwable -> Ld
            goto Le
        Ld:
            r0 = r1
        Le:
            ads_mobile_sdk.rm2.a = r0
            boolean r0 = ads_mobile_sdk.jc.b     // Catch: java.lang.Throwable -> L2b
            if (r0 == 0) goto L15
            goto L1c
        L15:
            java.lang.String r0 = "com.google.protobuf.UnknownFieldSetSchema"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.Throwable -> L1c
            goto L1d
        L1c:
            r0 = r1
        L1d:
            if (r0 != 0) goto L20
            goto L2b
        L20:
            java.lang.reflect.Constructor r0 = r0.getConstructor(r1)     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r0 = r0.newInstance(r1)     // Catch: java.lang.Throwable -> L2b
            bu4 r0 = (defpackage.bu4) r0     // Catch: java.lang.Throwable -> L2b
            r1 = r0
        L2b:
            ads_mobile_sdk.rm2.b = r1
            lv4 r0 = new lv4
            r0.<init>()
            ads_mobile_sdk.rm2.c = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.rm2.<clinit>():void");
    }

    public static void a(int i, List list, xm4 xm4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        js jsVar = (js) xm4Var;
        jsVar.getClass();
        int i2 = 0;
        if (list instanceof cz4) {
            if (z) {
                jsVar.a.g(i, 2);
                jsVar.a.m(0);
                return;
            }
            return;
        }
        if (!z) {
            while (i2 < list.size()) {
                jsVar.a.a(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        jsVar.a.g(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            boolean z2 = is.b;
            i3++;
        }
        jsVar.a.m(i3);
        while (i2 < list.size()) {
            jsVar.a.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void b(int i, List list, xm4 xm4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        js jsVar = (js) xm4Var;
        jsVar.getClass();
        int i2 = 0;
        if (list instanceof ro4) {
            if (z) {
                jsVar.a.g(i, 2);
                jsVar.a.m(0);
                return;
            }
            return;
        }
        if (!z) {
            while (i2 < list.size()) {
                is isVar = jsVar.a;
                double dDoubleValue = ((Double) list.get(i2)).doubleValue();
                isVar.getClass();
                isVar.d(i, Double.doubleToRawLongBits(dDoubleValue));
                i2++;
            }
            return;
        }
        jsVar.a.g(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            boolean z2 = is.b;
            i3 += 8;
        }
        jsVar.a.m(i3);
        while (i2 < list.size()) {
            is isVar2 = jsVar.a;
            double dDoubleValue2 = ((Double) list.get(i2)).doubleValue();
            isVar2.getClass();
            isVar2.c(Double.doubleToRawLongBits(dDoubleValue2));
            i2++;
        }
    }

    public static void c(int i, List list, xm4 xm4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        js jsVar = (js) xm4Var;
        jsVar.getClass();
        int i2 = 0;
        if (!(list instanceof g41)) {
            if (!z) {
                while (i2 < list.size()) {
                    jsVar.a.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            jsVar.a.g(i, 2);
            int iA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iA += is.a(((Integer) list.get(i3)).intValue());
            }
            jsVar.a.m(iA);
            while (i2 < list.size()) {
                jsVar.a.l(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        g41 g41Var = (g41) list;
        if (!z) {
            while (i2 < g41Var.c) {
                is isVar = jsVar.a;
                g41Var.d(i2);
                isVar.f(i, g41Var.b[i2]);
                i2++;
            }
            return;
        }
        jsVar.a.g(i, 2);
        int iA2 = 0;
        for (int i4 = 0; i4 < g41Var.c; i4++) {
            g41Var.d(i4);
            iA2 += is.a(g41Var.b[i4]);
        }
        jsVar.a.m(iA2);
        while (i2 < g41Var.c) {
            is isVar2 = jsVar.a;
            g41Var.d(i2);
            isVar2.l(g41Var.b[i2]);
            i2++;
        }
    }

    public static void d(int i, List list, xm4 xm4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        js jsVar = (js) xm4Var;
        jsVar.getClass();
        int i2 = 0;
        if (!(list instanceof g41)) {
            if (!z) {
                while (i2 < list.size()) {
                    jsVar.a.e(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            jsVar.a.g(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                boolean z2 = is.b;
                i3 += 4;
            }
            jsVar.a.m(i3);
            while (i2 < list.size()) {
                jsVar.a.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        g41 g41Var = (g41) list;
        if (!z) {
            while (i2 < g41Var.c) {
                is isVar = jsVar.a;
                g41Var.d(i2);
                isVar.e(i, g41Var.b[i2]);
                i2++;
            }
            return;
        }
        jsVar.a.g(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < g41Var.c; i6++) {
            g41Var.d(i6);
            int i7 = g41Var.b[i6];
            boolean z3 = is.b;
            i5 += 4;
        }
        jsVar.a.m(i5);
        while (i2 < g41Var.c) {
            is isVar2 = jsVar.a;
            g41Var.d(i2);
            isVar2.k(g41Var.b[i2]);
            i2++;
        }
    }

    public static void e(int i, List list, xm4 xm4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        js jsVar = (js) xm4Var;
        jsVar.getClass();
        int i2 = 0;
        if (!(list instanceof le1)) {
            if (!z) {
                while (i2 < list.size()) {
                    jsVar.a.d(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            jsVar.a.g(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                boolean z2 = is.b;
                i3 += 8;
            }
            jsVar.a.m(i3);
            while (i2 < list.size()) {
                jsVar.a.c(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        le1 le1Var = (le1) list;
        if (!z) {
            while (i2 < le1Var.c) {
                is isVar = jsVar.a;
                le1Var.c(i2);
                isVar.d(i, le1Var.b[i2]);
                i2++;
            }
            return;
        }
        jsVar.a.g(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < le1Var.c; i6++) {
            le1Var.c(i6);
            long j = le1Var.b[i6];
            boolean z3 = is.b;
            i5 += 8;
        }
        jsVar.a.m(i5);
        while (i2 < le1Var.c) {
            is isVar2 = jsVar.a;
            le1Var.c(i2);
            isVar2.c(le1Var.b[i2]);
            i2++;
        }
    }

    public static void f(int i, List list, xm4 xm4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        js jsVar = (js) xm4Var;
        jsVar.getClass();
        int i2 = 0;
        if (list instanceof uo4) {
            if (z) {
                jsVar.a.g(i, 2);
                jsVar.a.m(0);
                return;
            }
            return;
        }
        if (!z) {
            while (i2 < list.size()) {
                is isVar = jsVar.a;
                float fFloatValue = ((Float) list.get(i2)).floatValue();
                isVar.getClass();
                isVar.e(i, Float.floatToRawIntBits(fFloatValue));
                i2++;
            }
            return;
        }
        jsVar.a.g(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            boolean z2 = is.b;
            i3 += 4;
        }
        jsVar.a.m(i3);
        while (i2 < list.size()) {
            is isVar2 = jsVar.a;
            float fFloatValue2 = ((Float) list.get(i2)).floatValue();
            isVar2.getClass();
            isVar2.k(Float.floatToRawIntBits(fFloatValue2));
            i2++;
        }
    }

    public static void g(int i, List list, xm4 xm4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        js jsVar = (js) xm4Var;
        jsVar.getClass();
        int i2 = 0;
        if (!(list instanceof g41)) {
            if (!z) {
                while (i2 < list.size()) {
                    jsVar.a.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            jsVar.a.g(i, 2);
            int iA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iA += is.a(((Integer) list.get(i3)).intValue());
            }
            jsVar.a.m(iA);
            while (i2 < list.size()) {
                jsVar.a.l(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        g41 g41Var = (g41) list;
        if (!z) {
            while (i2 < g41Var.c) {
                is isVar = jsVar.a;
                g41Var.d(i2);
                isVar.f(i, g41Var.b[i2]);
                i2++;
            }
            return;
        }
        jsVar.a.g(i, 2);
        int iA2 = 0;
        for (int i4 = 0; i4 < g41Var.c; i4++) {
            g41Var.d(i4);
            iA2 += is.a(g41Var.b[i4]);
        }
        jsVar.a.m(iA2);
        while (i2 < g41Var.c) {
            is isVar2 = jsVar.a;
            g41Var.d(i2);
            isVar2.l(g41Var.b[i2]);
            i2++;
        }
    }

    public static void h(int i, List list, xm4 xm4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        js jsVar = (js) xm4Var;
        jsVar.getClass();
        int i2 = 0;
        if (!(list instanceof le1)) {
            if (!z) {
                while (i2 < list.size()) {
                    jsVar.a.e(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            jsVar.a.g(i, 2);
            int iA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iA += is.a(((Long) list.get(i3)).longValue());
            }
            jsVar.a.m(iA);
            while (i2 < list.size()) {
                jsVar.a.d(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        le1 le1Var = (le1) list;
        if (!z) {
            while (i2 < le1Var.c) {
                is isVar = jsVar.a;
                le1Var.c(i2);
                isVar.e(i, le1Var.b[i2]);
                i2++;
            }
            return;
        }
        jsVar.a.g(i, 2);
        int iA2 = 0;
        for (int i4 = 0; i4 < le1Var.c; i4++) {
            le1Var.c(i4);
            iA2 += is.a(le1Var.b[i4]);
        }
        jsVar.a.m(iA2);
        while (i2 < le1Var.c) {
            is isVar2 = jsVar.a;
            le1Var.c(i2);
            isVar2.d(le1Var.b[i2]);
            i2++;
        }
    }

    public static void i(int i, List list, xm4 xm4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        js jsVar = (js) xm4Var;
        jsVar.getClass();
        int i2 = 0;
        if (!(list instanceof g41)) {
            if (!z) {
                while (i2 < list.size()) {
                    jsVar.a.e(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            jsVar.a.g(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                boolean z2 = is.b;
                i3 += 4;
            }
            jsVar.a.m(i3);
            while (i2 < list.size()) {
                jsVar.a.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        g41 g41Var = (g41) list;
        if (!z) {
            while (i2 < g41Var.c) {
                is isVar = jsVar.a;
                g41Var.d(i2);
                isVar.e(i, g41Var.b[i2]);
                i2++;
            }
            return;
        }
        jsVar.a.g(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < g41Var.c; i6++) {
            g41Var.d(i6);
            int i7 = g41Var.b[i6];
            boolean z3 = is.b;
            i5 += 4;
        }
        jsVar.a.m(i5);
        while (i2 < g41Var.c) {
            is isVar2 = jsVar.a;
            g41Var.d(i2);
            isVar2.k(g41Var.b[i2]);
            i2++;
        }
    }

    public static void j(int i, List list, xm4 xm4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        js jsVar = (js) xm4Var;
        jsVar.getClass();
        int i2 = 0;
        if (!(list instanceof le1)) {
            if (!z) {
                while (i2 < list.size()) {
                    jsVar.a.d(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            jsVar.a.g(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                boolean z2 = is.b;
                i3 += 8;
            }
            jsVar.a.m(i3);
            while (i2 < list.size()) {
                jsVar.a.c(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        le1 le1Var = (le1) list;
        if (!z) {
            while (i2 < le1Var.c) {
                is isVar = jsVar.a;
                le1Var.c(i2);
                isVar.d(i, le1Var.b[i2]);
                i2++;
            }
            return;
        }
        jsVar.a.g(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < le1Var.c; i6++) {
            le1Var.c(i6);
            long j = le1Var.b[i6];
            boolean z3 = is.b;
            i5 += 8;
        }
        jsVar.a.m(i5);
        while (i2 < le1Var.c) {
            is isVar2 = jsVar.a;
            le1Var.c(i2);
            isVar2.c(le1Var.b[i2]);
            i2++;
        }
    }

    public static void k(int i, List list, xm4 xm4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        js jsVar = (js) xm4Var;
        jsVar.getClass();
        int i2 = 0;
        if (!(list instanceof g41)) {
            if (!z) {
                while (i2 < list.size()) {
                    jsVar.a.h(i, is.j(((Integer) list.get(i2)).intValue()));
                    i2++;
                }
                return;
            }
            jsVar.a.g(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += is.i(is.j(((Integer) list.get(i4)).intValue()));
            }
            jsVar.a.m(i3);
            while (i2 < list.size()) {
                jsVar.a.m(is.j(((Integer) list.get(i2)).intValue()));
                i2++;
            }
            return;
        }
        g41 g41Var = (g41) list;
        if (!z) {
            while (i2 < g41Var.c) {
                is isVar = jsVar.a;
                g41Var.d(i2);
                isVar.h(i, is.j(g41Var.b[i2]));
                i2++;
            }
            return;
        }
        jsVar.a.g(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < g41Var.c; i6++) {
            g41Var.d(i6);
            i5 += is.i(is.j(g41Var.b[i6]));
        }
        jsVar.a.m(i5);
        while (i2 < g41Var.c) {
            is isVar2 = jsVar.a;
            g41Var.d(i2);
            isVar2.m(is.j(g41Var.b[i2]));
            i2++;
        }
    }

    public static void l(int i, List list, xm4 xm4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        js jsVar = (js) xm4Var;
        jsVar.getClass();
        int i2 = 0;
        if (!(list instanceof le1)) {
            if (!z) {
                while (i2 < list.size()) {
                    jsVar.a.e(i, is.b(((Long) list.get(i2)).longValue()));
                    i2++;
                }
                return;
            }
            jsVar.a.g(i, 2);
            int iA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iA += is.a(is.b(((Long) list.get(i3)).longValue()));
            }
            jsVar.a.m(iA);
            while (i2 < list.size()) {
                jsVar.a.d(is.b(((Long) list.get(i2)).longValue()));
                i2++;
            }
            return;
        }
        le1 le1Var = (le1) list;
        if (!z) {
            while (i2 < le1Var.c) {
                is isVar = jsVar.a;
                le1Var.c(i2);
                isVar.e(i, is.b(le1Var.b[i2]));
                i2++;
            }
            return;
        }
        jsVar.a.g(i, 2);
        int iA2 = 0;
        for (int i4 = 0; i4 < le1Var.c; i4++) {
            le1Var.c(i4);
            iA2 += is.a(is.b(le1Var.b[i4]));
        }
        jsVar.a.m(iA2);
        while (i2 < le1Var.c) {
            is isVar2 = jsVar.a;
            le1Var.c(i2);
            isVar2.d(is.b(le1Var.b[i2]));
            i2++;
        }
    }

    public static void m(int i, List list, xm4 xm4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        js jsVar = (js) xm4Var;
        jsVar.getClass();
        int i2 = 0;
        if (!(list instanceof g41)) {
            if (!z) {
                while (i2 < list.size()) {
                    jsVar.a.h(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            jsVar.a.g(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += is.i(((Integer) list.get(i4)).intValue());
            }
            jsVar.a.m(i3);
            while (i2 < list.size()) {
                jsVar.a.m(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        g41 g41Var = (g41) list;
        if (!z) {
            while (i2 < g41Var.c) {
                is isVar = jsVar.a;
                g41Var.d(i2);
                isVar.h(i, g41Var.b[i2]);
                i2++;
            }
            return;
        }
        jsVar.a.g(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < g41Var.c; i6++) {
            g41Var.d(i6);
            i5 += is.i(g41Var.b[i6]);
        }
        jsVar.a.m(i5);
        while (i2 < g41Var.c) {
            is isVar2 = jsVar.a;
            g41Var.d(i2);
            isVar2.m(g41Var.b[i2]);
            i2++;
        }
    }

    public static void n(int i, List list, xm4 xm4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        js jsVar = (js) xm4Var;
        jsVar.getClass();
        int i2 = 0;
        if (!(list instanceof le1)) {
            if (!z) {
                while (i2 < list.size()) {
                    jsVar.a.e(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            jsVar.a.g(i, 2);
            int iA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iA += is.a(((Long) list.get(i3)).longValue());
            }
            jsVar.a.m(iA);
            while (i2 < list.size()) {
                jsVar.a.d(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        le1 le1Var = (le1) list;
        if (!z) {
            while (i2 < le1Var.c) {
                is isVar = jsVar.a;
                le1Var.c(i2);
                isVar.e(i, le1Var.b[i2]);
                i2++;
            }
            return;
        }
        jsVar.a.g(i, 2);
        int iA2 = 0;
        for (int i4 = 0; i4 < le1Var.c; i4++) {
            le1Var.c(i4);
            iA2 += is.a(le1Var.b[i4]);
        }
        jsVar.a.m(iA2);
        while (i2 < le1Var.c) {
            is isVar2 = jsVar.a;
            le1Var.c(i2);
            isVar2.d(le1Var.b[i2]);
            i2++;
        }
    }

    public static int a(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (is.h(i) + 1) * size;
    }

    public static int a(List list) {
        return list.size();
    }

    public static int a(int i, List list, xt4 xt4Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iA = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iA += a(i, (mk4) list.get(i2), xt4Var);
        }
        return iA;
    }

    public static int a(int i, xt4 xt4Var, Object obj) {
        int iH = is.h(i);
        int iA = ((g) obj).a(xt4Var);
        return is.i(iA) + iA + iH;
    }

    public static Object a(Object obj, int i, sr4 sr4Var, lo4 lo4Var, Object obj2, bu4 bu4Var) {
        if (lo4Var == null) {
            return obj2;
        }
        if (sr4Var instanceof RandomAccess) {
            int size = sr4Var.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Integer num = (Integer) sr4Var.get(i3);
                int iIntValue = num.intValue();
                if (lo4Var.a(iIntValue)) {
                    if (i3 != i2) {
                        sr4Var.set(i2, num);
                    }
                    i2++;
                } else {
                    obj2 = a(obj, i, iIntValue, obj2, bu4Var);
                }
            }
            if (i2 != size) {
                sr4Var.subList(i2, size).clear();
            }
            return obj2;
        }
        Iterator it = sr4Var.iterator();
        while (it.hasNext()) {
            int iIntValue2 = ((Integer) it.next()).intValue();
            if (!lo4Var.a(iIntValue2)) {
                obj2 = a(obj, i, iIntValue2, obj2, bu4Var);
                it.remove();
            }
        }
        return obj2;
    }

    public static int b(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof g41)) {
            int iA = 0;
            while (i < size) {
                iA += is.a(((Integer) list.get(i)).intValue());
                i++;
            }
            return iA;
        }
        g41 g41Var = (g41) list;
        int iA2 = 0;
        while (i < size) {
            g41Var.d(i);
            iA2 += is.a(g41Var.b[i]);
            i++;
        }
        return iA2;
    }

    public static int f(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof le1)) {
            int iA = 0;
            while (i < size) {
                iA += is.a(((Long) list.get(i)).longValue());
                i++;
            }
            return iA;
        }
        le1 le1Var = (le1) list;
        int iA2 = 0;
        while (i < size) {
            le1Var.c(i);
            iA2 += is.a(le1Var.b[i]);
            i++;
        }
        return iA2;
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
    public static void a(bu4 bu4Var, Object obj, Object obj2) {
        ((lv4) bu4Var).getClass();
        ro0 ro0Var = (ro0) obj;
        s63 s63VarA = ro0Var.b;
        s63 s63Var = ((ro0) obj2).b;
        s63 s63Var2 = s63.f;
        if (!s63Var2.equals(s63Var)) {
            if (s63Var2.equals(s63VarA)) {
                s63VarA = s63.a(s63VarA, s63Var);
            } else {
                s63VarA.getClass();
                if (!s63Var.equals(s63Var2)) {
                    if (s63VarA.e) {
                        int i = s63VarA.a + s63Var.a;
                        s63VarA.a(i);
                        System.arraycopy(s63Var.b, 0, s63VarA.b, s63VarA.a, s63Var.a);
                        System.arraycopy(s63Var.c, 0, s63VarA.c, s63VarA.a, s63Var.a);
                        s63VarA.a = i;
                    } else {
                        ki4.r();
                        return;
                    }
                }
            }
        }
        ro0Var.b = s63VarA;
    }

    public static int b(int i, List list, xt4 xt4Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iH = is.h(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            int iA = ((g) list.get(i2)).a(xt4Var);
            iH += is.i(iA) + iA;
        }
        return iH;
    }

    public static int f(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (is.h(i) * size) + e(list);
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iH = is.h(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            iH += is.a((go) list.get(i2));
        }
        return iH;
    }

    public static void b(int i, List list, xm4 xm4Var, xt4 xt4Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        js jsVar = (js) xm4Var;
        jsVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            jsVar.b(i, xt4Var, list.get(i2));
        }
    }

    public static void b(int i, List list, xm4 xm4Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        js jsVar = (js) xm4Var;
        jsVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            jsVar.a.b((String) list.get(i2), i);
        }
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static Object a(Object obj, int i, int i2, Object obj2, bu4 bu4Var) {
        if (obj2 == null) {
            obj2 = bu4Var.a(obj);
        }
        ((lv4) bu4Var).getClass();
        ((s63) obj2).a(i << 3, Long.valueOf(i2));
        return obj2;
    }

    public static int a(int i, mk4 mk4Var, xt4 xt4Var) {
        return ((g) mk4Var).a(xt4Var) + (is.h(i) * 2);
    }

    public static void a(int i, List list, xm4 xm4Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        js jsVar = (js) xm4Var;
        jsVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            jsVar.a.b(i, (go) list.get(i2));
        }
    }

    public static void a(int i, List list, xm4 xm4Var, xt4 xt4Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        js jsVar = (js) xm4Var;
        jsVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            jsVar.a(i, xt4Var, list.get(i2));
        }
    }

    public static int d(List list) {
        return list.size() * 8;
    }

    public static int e(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof g41)) {
            int iA = 0;
            while (i < size) {
                iA += is.a(((Integer) list.get(i)).intValue());
                i++;
            }
            return iA;
        }
        g41 g41Var = (g41) list;
        int iA2 = 0;
        while (i < size) {
            g41Var.d(i);
            iA2 += is.a(g41Var.b[i]);
            i++;
        }
        return iA2;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof g41)) {
            int i2 = 0;
            while (i < size) {
                i2 += is.i(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        g41 g41Var = (g41) list;
        int i3 = 0;
        while (i < size) {
            g41Var.d(i);
            i3 += is.i(g41Var.b[i]);
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof le1)) {
            int iA = 0;
            while (i < size) {
                iA += is.a(((Long) list.get(i)).longValue());
                i++;
            }
            return iA;
        }
        le1 le1Var = (le1) list;
        int iA2 = 0;
        while (i < size) {
            le1Var.c(i);
            iA2 += is.a(le1Var.b[i]);
            i++;
        }
        return iA2;
    }

    public static int d(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (is.h(i) + 4) * size;
    }

    public static int h(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof le1)) {
            int iA = 0;
            while (i < size) {
                iA += is.a(is.b(((Long) list.get(i)).longValue()));
                i++;
            }
            return iA;
        }
        le1 le1Var = (le1) list;
        int iA2 = 0;
        while (i < size) {
            le1Var.c(i);
            iA2 += is.a(is.b(le1Var.b[i]));
            i++;
        }
        return iA2;
    }

    public static int c(List list) {
        return list.size() * 4;
    }

    public static int g(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof g41)) {
            int i2 = 0;
            while (i < size) {
                i2 += is.i(is.j(((Integer) list.get(i)).intValue()));
                i++;
            }
            return i2;
        }
        g41 g41Var = (g41) list;
        int i3 = 0;
        while (i < size) {
            g41Var.d(i);
            i3 += is.i(is.j(g41Var.b[i]));
            i++;
        }
        return i3;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (is.h(i) * size) + b(list);
    }

    public static int i(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (is.h(i) * size) + h(list);
    }

    public static int j(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iH = is.h(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            if (obj instanceof go) {
                iH = is.a((go) obj) + iH;
            } else {
                int iA = m83.a((String) obj);
                iH = is.i(iA) + iA + iH;
            }
        }
        return iH;
    }

    public static int e(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (is.h(i) + 8) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (is.h(i) * size) + g(list);
    }

    public static int g(int i, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (is.h(i) * list.size()) + f(list);
    }

    public static int k(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (is.h(i) * size) + i(list);
    }

    public static int l(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (is.h(i) * size) + j(list);
    }
}
