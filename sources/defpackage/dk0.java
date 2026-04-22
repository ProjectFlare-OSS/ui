package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.Build;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dk0 {
    public static k40 c = null;
    public static Boolean f = null;
    public static Boolean g = null;
    public static Boolean h = null;
    public static Boolean i = null;
    public static volatile ye2 j = null;
    public static volatile te2 k = null;
    public static long l = 0;
    public static Method m = null;
    public static long n = -1;
    public static long o = -1;
    public static final h5 a = new h5(1);
    public static final k40 b = new k40(null, null, null);
    public static final k14 d = new k14(3);
    public static final ii4 e = new ii4(27);

    public static final pf A(ye0 ye0Var) {
        pf pfVar = (pf) ye0Var.get(tx.z);
        if (pfVar != null) {
            return pfVar;
        }
        xw.p("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
        return null;
    }

    public static final cf3 B(Object obj) {
        if (obj != yi1.a) {
            return (cf3) obj;
        }
        xw.p("Does not contain segment");
        return null;
    }

    public static final boolean C(Object obj) {
        return obj == yi1.a;
    }

    public static boolean D() {
        if (Build.VERSION.SDK_INT >= 29) {
            return l14.a();
        }
        try {
            if (m == null) {
                l = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                m = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) m.invoke(null, Long.valueOf(l))).booleanValue();
        } catch (Exception e2) {
            if (!(e2 instanceof InvocationTargetException)) {
                Log.v("Trace", "Unable to call isTagEnabled via reflection", e2);
                return false;
            }
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            zz0.m(cause);
            return false;
        }
    }

    public static boolean E(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f == null) {
            f = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        return f.booleanValue();
    }

    public static boolean F(Context context) {
        E(context);
        if (g == null) {
            g = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        if (g.booleanValue()) {
            return !z34.B() || Build.VERSION.SDK_INT >= 30;
        }
        return false;
    }

    public static int G(Object obj, ld3 ld3Var, byte[] bArr, int i2, int i3, int i4, pl plVar) throws cn1 {
        e92 e92Var = (e92) ld3Var;
        int i5 = plVar.d + 1;
        plVar.d = i5;
        if (i5 >= 100) {
            throw new cn1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iE = e92Var.E(obj, bArr, i2, i3, i4, plVar);
        plVar.d--;
        plVar.c = obj;
        return iE;
    }

    public static int H(Object obj, ld3 ld3Var, byte[] bArr, int i2, int i3, pl plVar) throws cn1 {
        int iT = i2 + 1;
        int i4 = bArr[i2];
        if (i4 < 0) {
            iT = t(i4, bArr, iT, plVar);
            i4 = plVar.a;
        }
        int i5 = iT;
        if (i4 < 0 || i4 > i3 - i5) {
            throw cn1.e();
        }
        int i6 = plVar.d + 1;
        plVar.d = i6;
        if (i6 >= 100) {
            throw new cn1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i7 = i5 + i4;
        ld3Var.h(obj, bArr, i5, i7, plVar);
        plVar.d--;
        plVar.c = obj;
        return i7;
    }

    public static String I(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            xw.l("Invalid input received");
            return null;
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i2 = 0; i2 < str.length(); i2++) {
            sb.append(str.charAt(i2));
            if (str2.length() > i2) {
                sb.append(str2.charAt(i2));
            }
        }
        return sb.toString();
    }

    public static String J(X509Certificate x509Certificate) throws NoSuchAlgorithmException {
        StringBuilder sb = new StringBuilder("sha256/");
        ly lyVar = ly.d;
        byte[] encoded = x509Certificate.getPublicKey().getEncoded();
        encoded.getClass();
        int length = encoded.length;
        jw.h(encoded.length, 0L, length);
        nl1.n(length, encoded.length);
        int i2 = 0;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(encoded, 0, length);
        bArrCopyOfRange.getClass();
        ly lyVar2 = new ly(bArrCopyOfRange);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(bArrCopyOfRange, 0, lyVar2.a());
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        new ly(bArrDigest);
        byte[] bArr = a.a;
        bArr.getClass();
        byte[] bArr2 = new byte[((bArrDigest.length + 2) / 3) * 4];
        int length2 = bArrDigest.length - (bArrDigest.length % 3);
        int i3 = 0;
        while (i2 < length2) {
            byte b2 = bArrDigest[i2];
            int i4 = i2 + 2;
            byte b3 = bArrDigest[i2 + 1];
            i2 += 3;
            byte b4 = bArrDigest[i4];
            bArr2[i3] = bArr[(b2 & 255) >> 2];
            bArr2[i3 + 1] = bArr[((b2 & 3) << 4) | ((b3 & 255) >> 4)];
            int i5 = i3 + 3;
            bArr2[i3 + 2] = bArr[((b3 & 15) << 2) | ((b4 & 255) >> 6)];
            i3 += 4;
            bArr2[i5] = bArr[b4 & 63];
        }
        int length3 = bArrDigest.length - length2;
        if (length3 == 1) {
            byte b5 = bArrDigest[i2];
            bArr2[i3] = bArr[(b5 & 255) >> 2];
            bArr2[i3 + 1] = bArr[(b5 & 3) << 4];
            bArr2[i3 + 2] = 61;
            bArr2[i3 + 3] = 61;
        } else if (length3 == 2) {
            int i6 = i2 + 1;
            byte b6 = bArrDigest[i2];
            byte b7 = bArrDigest[i6];
            bArr2[i3] = bArr[(b6 & 255) >> 2];
            bArr2[i3 + 1] = bArr[((b6 & 3) << 4) | ((b7 & 255) >> 4)];
            bArr2[i3 + 2] = bArr[(b7 & 15) << 2];
            bArr2[i3 + 3] = 61;
        }
        sb.append(new String(bArr2, e20.a));
        return sb.toString();
    }

    public static fc2 M(Context context, String str) {
        String strConcat;
        String str2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("/", -1);
        int length = strArrSplit.length;
        if (length == 1) {
            String strValueOf = String.valueOf(context.getPackageName());
            str2 = strArrSplit[0];
            strConcat = strValueOf.concat("_preferences");
        } else {
            if (length != 2) {
                return null;
            }
            strConcat = strArrSplit[0];
            str2 = strArrSplit[1];
        }
        if (TextUtils.isEmpty(strConcat) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return new fc2(strConcat, str2);
    }

    public static final fe a(String str) {
        return new fe(rj2.H(str));
    }

    public static final ci4 b(int i2) {
        int i3 = i2 >> 31;
        int i4 = ~i2;
        ci4 ci4Var = new ci4();
        ci4Var.b = i2;
        ci4Var.c = i3;
        ci4Var.d = 0;
        ci4Var.e = 0;
        ci4Var.f = i4;
        ci4Var.g = (i2 << 10) ^ (i3 >>> 4);
        if ((i2 | i3 | i4) == 0) {
            xw.l("Initial state must have at least one non-zero element.");
            return null;
        }
        for (int i5 = 0; i5 < 64; i5++) {
            ci4Var.f();
        }
        return ci4Var;
    }

    public static LinkedHashMap c(int i2) {
        return new LinkedHashMap(i2 < 3 ? i2 + 1 : i2 < 1073741824 ? (int) ((i2 / 0.75f) + 1.0f) : Integer.MAX_VALUE);
    }

    public static boolean d(List list) {
        if (list.size() < 2) {
            return false;
        }
        return list.size() != new HashSet(list).size();
    }

    public static final wc e(i0 i0Var, tv1 tv1Var) {
        if (((dw1) tv1Var).d.compareTo(sv1.a) <= 0) {
            ms1.m("Cannot configure ", i0Var, " to disposeComposition at Lifecycle ON_DESTROY: ", tv1Var, "is already destroyed");
            return null;
        }
        m01 m01Var = new m01(2, i0Var);
        tv1Var.a(m01Var);
        return new wc(9, tv1Var, m01Var);
    }

    public static final void f(List list, int i2, int i3) {
        int iX = x(i2, list);
        if (iX < 0) {
            iX = -(iX + 1);
        }
        while (iX < list.size() && ((hn1) list.get(iX)).b < i3) {
        }
    }

    public static ff0 g(i31 i31Var) {
        i5 i5Var = new i5(i31Var, null, 14);
        ff0 ff0Var = new ff0();
        ff0Var.l = new zb3();
        ju3 ju3Var = new ju3(null);
        nm0 nm0Var = pp0.a;
        ce0 ce0VarE = wx4.e(v22.a.f.plus(zv0.a).plus(ju3Var));
        b7 b7Var = new b7(3, ff0Var);
        q7 q7Var = new q7();
        q7Var.a = ff0Var;
        q7Var.b = i5Var;
        q7Var.c = ce0VarE;
        q7Var.d = b7Var;
        ff0Var.m = q7Var;
        if (i31Var instanceof xq3) {
            if (nl.E().F()) {
                ff0Var.j(((xq3) i31Var).getValue());
                return ff0Var;
            }
            ff0Var.h(((xq3) i31Var).getValue());
        }
        return ff0Var;
    }

    public static List h(int i2) {
        return i2 == 0 ? Collections.EMPTY_LIST : new ArrayList(i2);
    }

    public static void i(String str) {
        if (str.length() > 127) {
            str = str.substring(0, 127);
        }
        Trace.beginSection(str);
    }

    public static void m(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static final void n(nn3 nn3Var, ArrayList arrayList, int i2) {
        boolean zL = nn3Var.l(i2);
        int[] iArr = nn3Var.b;
        if (zL) {
            arrayList.add(nn3Var.n(i2));
            return;
        }
        int i3 = iArr[(i2 * 5) + 3] + i2;
        for (int i4 = i2 + 1; i4 < i3; i4 += iArr[(i4 * 5) + 3]) {
            n(nn3Var, arrayList, i4);
        }
    }

    public static int o(byte[] bArr, int i2, pl plVar) throws cn1 {
        int iU = u(bArr, i2, plVar);
        int i3 = plVar.a;
        if (i3 < 0) {
            throw cn1.c();
        }
        if (i3 > bArr.length - iU) {
            throw cn1.e();
        }
        if (i3 == 0) {
            plVar.c = ky.b;
            return iU;
        }
        plVar.c = ky.d(bArr, iU, i3);
        return iU + i3;
    }

    public static int p(int i2, byte[] bArr) {
        return ((bArr[i2 + 3] & 255) << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    public static long q(int i2, byte[] bArr) {
        return ((((long) bArr[i2 + 7]) & 255) << 56) | (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48);
    }

    public static int r(ld3 ld3Var, int i2, byte[] bArr, int i3, int i4, jm1 jm1Var, pl plVar) throws cn1 {
        Object objD = ld3Var.d();
        ld3 ld3Var2 = ld3Var;
        byte[] bArr2 = bArr;
        int i5 = i4;
        pl plVar2 = plVar;
        int iH = H(objD, ld3Var2, bArr2, i3, i5, plVar2);
        ld3Var2.b(objD);
        plVar2.c = objD;
        jm1Var.add(objD);
        while (iH < i5) {
            pl plVar3 = plVar2;
            int i6 = i5;
            int iU = u(bArr2, iH, plVar3);
            if (i2 != plVar3.a) {
                break;
            }
            byte[] bArr3 = bArr2;
            ld3 ld3Var3 = ld3Var2;
            Object objD2 = ld3Var3.d();
            iH = H(objD2, ld3Var3, bArr3, iU, i6, plVar3);
            ld3Var2 = ld3Var3;
            bArr2 = bArr3;
            i5 = i6;
            plVar2 = plVar3;
            ld3Var2.b(objD2);
            plVar2.c = objD2;
            jm1Var.add(objD2);
        }
        return iH;
    }

    public static int s(int i2, byte[] bArr, int i3, int i4, z44 z44Var, pl plVar) throws cn1 {
        if ((i2 >>> 3) == 0) {
            throw new cn1("Protocol message contained an invalid tag (zero).");
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            int iW = w(bArr, i3, plVar);
            z44Var.d(i2, Long.valueOf(plVar.b));
            return iW;
        }
        if (i5 == 1) {
            z44Var.d(i2, Long.valueOf(q(i3, bArr)));
            return i3 + 8;
        }
        if (i5 == 2) {
            int iU = u(bArr, i3, plVar);
            int i6 = plVar.a;
            if (i6 < 0) {
                throw cn1.c();
            }
            if (i6 > bArr.length - iU) {
                throw cn1.e();
            }
            if (i6 == 0) {
                z44Var.d(i2, ky.b);
            } else {
                z44Var.d(i2, ky.d(bArr, iU, i6));
            }
            return iU + i6;
        }
        if (i5 != 3) {
            if (i5 != 5) {
                throw new cn1("Protocol message contained an invalid tag (zero).");
            }
            z44Var.d(i2, Integer.valueOf(p(i3, bArr)));
            return i3 + 4;
        }
        z44 z44VarC = z44.c();
        int i7 = (i2 & (-8)) | 4;
        int i8 = plVar.d + 1;
        plVar.d = i8;
        if (i8 >= 100) {
            throw new cn1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i9 = 0;
        while (true) {
            if (i3 >= i4) {
                break;
            }
            int iU2 = u(bArr, i3, plVar);
            int i10 = plVar.a;
            if (i10 == i7) {
                i9 = i10;
                i3 = iU2;
                break;
            }
            i3 = s(i10, bArr, iU2, i4, z44VarC, plVar);
            i9 = i10;
        }
        plVar.d--;
        if (i3 > i4 || i9 != i7) {
            throw cn1.d();
        }
        z44Var.d(i2, z44VarC);
        return i3;
    }

    public static int t(int i2, byte[] bArr, int i3, pl plVar) {
        int i4 = i2 & 127;
        int i5 = i3 + 1;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            plVar.a = i4 | (b2 << 7);
            return i5;
        }
        int i6 = i4 | ((b2 & 127) << 7);
        int i7 = i3 + 2;
        byte b3 = bArr[i5];
        if (b3 >= 0) {
            plVar.a = i6 | (b3 << 14);
            return i7;
        }
        int i8 = i6 | ((b3 & 127) << 14);
        int i9 = i3 + 3;
        byte b4 = bArr[i7];
        if (b4 >= 0) {
            plVar.a = i8 | (b4 << 21);
            return i9;
        }
        int i10 = i8 | ((b4 & 127) << 21);
        int i11 = i3 + 4;
        byte b5 = bArr[i9];
        if (b5 >= 0) {
            plVar.a = i10 | (b5 << 28);
            return i11;
        }
        int i12 = i10 | ((b5 & 127) << 28);
        while (true) {
            int i13 = i11 + 1;
            if (bArr[i11] >= 0) {
                plVar.a = i12;
                return i13;
            }
            i11 = i13;
        }
    }

    public static int u(byte[] bArr, int i2, pl plVar) {
        int i3 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 < 0) {
            return t(b2, bArr, i3, plVar);
        }
        plVar.a = b2;
        return i3;
    }

    public static int v(int i2, byte[] bArr, int i3, int i4, jm1 jm1Var, pl plVar) {
        ol1 ol1Var = (ol1) jm1Var;
        int iU = u(bArr, i3, plVar);
        ol1Var.b(plVar.a);
        while (iU < i4) {
            int iU2 = u(bArr, iU, plVar);
            if (i2 != plVar.a) {
                break;
            }
            iU = u(bArr, iU2, plVar);
            ol1Var.b(plVar.a);
        }
        return iU;
    }

    public static int w(byte[] bArr, int i2, pl plVar) {
        int i3 = i2 + 1;
        long j2 = bArr[i2];
        if (j2 >= 0) {
            plVar.b = j2;
            return i3;
        }
        int i4 = i2 + 2;
        byte b2 = bArr[i3];
        long j3 = (j2 & 127) | (((long) (b2 & 127)) << 7);
        int i5 = 7;
        while (b2 < 0) {
            int i6 = i4 + 1;
            byte b3 = bArr[i4];
            i5 += 7;
            j3 |= ((long) (b3 & 127)) << i5;
            b2 = b3;
            i4 = i6;
        }
        plVar.b = j3;
        return i4;
    }

    public static final int x(int i2, List list) {
        int size = list.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            int iG = um1.g(((hn1) list.get(i4)).b, i2);
            if (iG < 0) {
                i3 = i4 + 1;
            } else {
                if (iG <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    public static final String[] y(yd0 yd0Var) {
        yd0Var.getClass();
        return (String[]) ((fe) yd0Var).b.toArray(new String[0]);
    }

    public static int z(int i2) {
        int iB = x60.c(i2) > 0.2d ? x60.b(i2, 0.7f, -16777216) : x60.b(i2, 0.7f, -1);
        return Build.VERSION.SDK_INT >= 26 ? Color.argb(1.0f, Color.red(iB) / 255.0f, Color.green(iB) / 255.0f, Color.blue(iB) / 255.0f) : Color.argb(255, Color.red(iB), Color.green(iB), Color.blue(iB));
    }

    public abstract void K(m2 m2Var, m2 m2Var2);

    public abstract void L(m2 m2Var, Thread thread);

    public abstract boolean j(n2 n2Var, j2 j2Var, j2 j2Var2);

    public abstract boolean k(n2 n2Var, Object obj, Object obj2);

    public abstract boolean l(n2 n2Var, m2 m2Var, m2 m2Var2);
}
