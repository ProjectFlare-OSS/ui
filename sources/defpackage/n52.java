package defpackage;

import ads_mobile_sdk.fp0;
import ads_mobile_sdk.k7;
import ads_mobile_sdk.m7;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.res.Resources;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import android.util.DisplayMetrics;
import android.view.View;
import com.tombayley.volumepanel.R;
import java.security.GeneralSecurityException;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class n52 {
    public static final String[] b = {"vertical", "horizontal"};
    public static final String[] c = {"slide_fade", "slide_scale", "slide_bounce", "slide_scale_bounce"};
    public static final StackTraceElement[] d = new StackTraceElement[0];
    public static final ii4 e;
    public static final wv4 f;
    public final /* synthetic */ int a = 16;

    static {
        int i = 2;
        e = new ii4(i);
        f = new wv4(i);
    }

    public n52(byte[] bArr) throws GeneralSecurityException {
        if (!s82.f(1)) {
            ki4.s("Can not use ChaCha20Poly1305 in FIPS-mode.");
            throw null;
        }
        x(1, bArr);
        x(0, bArr);
    }

    public static int A(float f2) {
        if (!Float.isNaN(f2)) {
            return Math.round(f2);
        }
        xw.l("Cannot round NaN value.");
        return 0;
    }

    public static long B(double d2) {
        if (!Double.isNaN(d2)) {
            return Math.round(d2);
        }
        xw.l("Cannot round NaN value.");
        return 0L;
    }

    public static String C(ex0 ex0Var) throws GeneralSecurityException {
        int iOrdinal = ex0Var.ordinal();
        if (iOrdinal == 0) {
            return "SHA-1";
        }
        if (iOrdinal == 1) {
            return "SHA-224";
        }
        if (iOrdinal == 2) {
            return "SHA-256";
        }
        if (iOrdinal == 3) {
            return "SHA-384";
        }
        if (iOrdinal == 4) {
            return "SHA-512";
        }
        ms1.l(ex0Var, "Unsupported hash ");
        return null;
    }

    public static String D(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i) == Float.intBitsToFloat(i2)) {
            return "CornerRadius.circular(" + d55.E(Float.intBitsToFloat(i)) + ')';
        }
        return "CornerRadius.elliptical(" + d55.E(Float.intBitsToFloat(i)) + ", " + d55.E(Float.intBitsToFloat(i2)) + ')';
    }

    public static int E(byte[] bArr, int i, pl plVar) throws be5 {
        int iJ = J(bArr, i, plVar);
        int i2 = plVar.a;
        if (i2 < 0) {
            ki4.u("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i2 > bArr.length - iJ) {
            ki4.u("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        if (i2 == 0) {
            plVar.c = rb5.b;
            return iJ;
        }
        plVar.c = rb5.r(bArr, iJ, i2);
        return iJ + i2;
    }

    public static int F(int i, byte[] bArr) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public static int G(eh5 eh5Var, int i, byte[] bArr, int i2, int i3, pd5 pd5Var, pl plVar) throws be5 {
        gd5 gd5VarA = eh5Var.a();
        eh5 eh5Var2 = eh5Var;
        byte[] bArr2 = bArr;
        int i4 = i3;
        pl plVar2 = plVar;
        int iO = O(gd5VarA, eh5Var2, bArr2, i2, i4, plVar2);
        eh5Var2.c(gd5VarA);
        plVar2.c = gd5VarA;
        pd5Var.add(gd5VarA);
        while (iO < i4) {
            pl plVar3 = plVar2;
            int i5 = i4;
            int iJ = J(bArr2, iO, plVar3);
            if (i != plVar3.a) {
                break;
            }
            byte[] bArr3 = bArr2;
            eh5 eh5Var3 = eh5Var2;
            gd5 gd5VarA2 = eh5Var3.a();
            iO = O(gd5VarA2, eh5Var3, bArr3, iJ, i5, plVar3);
            eh5Var2 = eh5Var3;
            bArr2 = bArr3;
            i4 = i5;
            plVar2 = plVar3;
            eh5Var2.c(gd5VarA2);
            plVar2.c = gd5VarA2;
            pd5Var.add(gd5VarA2);
        }
        return iO;
    }

    public static int H(byte[] bArr, int i, pd5 pd5Var, pl plVar) throws be5 {
        id5 id5Var = (id5) pd5Var;
        int iJ = J(bArr, i, plVar);
        int i2 = plVar.a + iJ;
        while (iJ < i2) {
            iJ = J(bArr, iJ, plVar);
            id5Var.c(plVar.a);
        }
        if (iJ == i2) {
            return iJ;
        }
        ki4.u("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    public static int I(int i, byte[] bArr, int i2, int i3, ii5 ii5Var, pl plVar) throws be5 {
        if ((i >>> 3) == 0) {
            ki4.u("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iM = M(bArr, i2, plVar);
            ii5Var.c(i, Long.valueOf(plVar.b));
            return iM;
        }
        if (i4 == 1) {
            ii5Var.c(i, Long.valueOf(P(i2, bArr)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iJ = J(bArr, i2, plVar);
            int i5 = plVar.a;
            if (i5 < 0) {
                ki4.u("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return 0;
            }
            if (i5 > bArr.length - iJ) {
                ki4.u("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0;
            }
            if (i5 == 0) {
                ii5Var.c(i, rb5.b);
            } else {
                ii5Var.c(i, rb5.r(bArr, iJ, i5));
            }
            return iJ + i5;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                ii5Var.c(i, Integer.valueOf(F(i2, bArr)));
                return i2 + 4;
            }
            ki4.u("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i6 = (i & (-8)) | 4;
        ii5 ii5VarB = ii5.b();
        int i7 = plVar.d + 1;
        plVar.d = i7;
        if (i7 >= 100) {
            ki4.u("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int i8 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int iJ2 = J(bArr, i2, plVar);
            int i9 = plVar.a;
            if (i9 == i6) {
                i8 = i9;
                i2 = iJ2;
                break;
            }
            i2 = I(i9, bArr, iJ2, i3, ii5VarB, plVar);
            i8 = i9;
        }
        plVar.d--;
        if (i2 > i3 || i8 != i6) {
            ki4.u("Failed to parse the message.");
            return 0;
        }
        ii5Var.c(i, ii5VarB);
        return i2;
    }

    public static int J(byte[] bArr, int i, pl plVar) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        if (b2 < 0) {
            return K(b2, bArr, i2, plVar);
        }
        plVar.a = b2;
        return i2;
    }

    public static int K(int i, byte[] bArr, int i2, pl plVar) {
        byte b2 = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b2 >= 0) {
            plVar.a = i4 | (b2 << 7);
            return i3;
        }
        int i5 = i4 | ((b2 & 127) << 7);
        int i6 = i2 + 2;
        byte b3 = bArr[i3];
        if (b3 >= 0) {
            plVar.a = i5 | (b3 << 14);
            return i6;
        }
        int i7 = i5 | ((b3 & 127) << 14);
        int i8 = i2 + 3;
        byte b4 = bArr[i6];
        if (b4 >= 0) {
            plVar.a = i7 | (b4 << 21);
            return i8;
        }
        int i9 = i7 | ((b4 & 127) << 21);
        int i10 = i2 + 4;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            plVar.a = i9 | (b5 << 28);
            return i10;
        }
        int i11 = i9 | ((b5 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                plVar.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int L(int i, byte[] bArr, int i2, int i3, pd5 pd5Var, pl plVar) {
        id5 id5Var = (id5) pd5Var;
        int iJ = J(bArr, i2, plVar);
        id5Var.c(plVar.a);
        while (iJ < i3) {
            int iJ2 = J(bArr, iJ, plVar);
            if (i != plVar.a) {
                break;
            }
            iJ = J(bArr, iJ2, plVar);
            id5Var.c(plVar.a);
        }
        return iJ;
    }

    public static int M(byte[] bArr, int i, pl plVar) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            plVar.b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b2 = bArr[i2];
        long j2 = (j & 127) | (((long) (b2 & 127)) << 7);
        int i4 = 7;
        while (b2 < 0) {
            int i5 = i3 + 1;
            byte b3 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b3 & 127)) << i4;
            b2 = b3;
            i3 = i5;
        }
        plVar.b = j2;
        return i3;
    }

    public static int N(Object obj, eh5 eh5Var, byte[] bArr, int i, int i2, int i3, pl plVar) throws be5 {
        lg5 lg5Var = (lg5) eh5Var;
        int i4 = plVar.d + 1;
        plVar.d = i4;
        if (i4 >= 100) {
            ki4.u("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int iT = lg5Var.t(obj, bArr, i, i2, i3, plVar);
        plVar.d--;
        plVar.c = obj;
        return iT;
    }

    public static int O(Object obj, eh5 eh5Var, byte[] bArr, int i, int i2, pl plVar) throws be5 {
        int iK = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iK = K(i3, bArr, iK, plVar);
            i3 = plVar.a;
        }
        int i4 = iK;
        if (i3 < 0 || i3 > i2 - i4) {
            ki4.u("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        int i5 = plVar.d + 1;
        plVar.d = i5;
        if (i5 >= 100) {
            ki4.u("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int i6 = i4 + i3;
        eh5Var.g(obj, bArr, i4, i6, plVar);
        plVar.d--;
        plVar.c = obj;
        return i6;
    }

    public static long P(int i, byte[] bArr) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    public static final f23 a(long j, long j2) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new f23(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat(i2));
    }

    public static int b(Context context, int i) {
        Resources resources = context.getApplicationContext().getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        return (i == resources.getConfiguration().orientation || i == 0) ? A(displayMetrics.heightPixels / displayMetrics.density) : A(displayMetrics.widthPixels / displayMetrics.density);
    }

    public static k6 c(Context context, int i, int i2) {
        return new k6(i, Math.max(Math.min(i > 655 ? A((i / 728.0f) * 90.0f) : i > 632 ? 81 : i > 526 ? A((i / 468.0f) * 60.0f) : i > 432 ? 68 : A((i / 320.0f) * 50.0f), Math.min(90, z(((double) b(context, i2)) * 0.15d))), 50), 52, null);
    }

    public static k7 d(fq1 fq1Var) {
        try {
            fq4 fq4Var = m7.b;
            int iE = fq1Var.A("type_num").e();
            fq4Var.getClass();
            m7 m7VarA = fq4.a(iE);
            long jQ = fq1Var.A("value").q();
            int iE2 = fq1Var.A("precision_num").e();
            ou2 ou2Var = iE2 != 1 ? iE2 != 2 ? iE2 != 3 ? ou2.a : ou2.d : ou2.c : ou2.b;
            String strS = fq1Var.A("currency").s();
            strS.getClass();
            return new k7(m7VarA, jQ, ou2Var, strS);
        } catch (Exception e2) {
            List list = n95.a(e2, e2).s;
            String message = e2.getMessage();
            if (message == null) {
                message = e2.getClass().getName();
            }
            list.add(message);
            return null;
        }
    }

    public static Object e(String str, q81 q81Var) {
        str.getClass();
        if (bs3.U(str)) {
            return null;
        }
        return q81Var.invoke(str);
    }

    public static final boolean f(sq0 sq0Var, long j) {
        if (!sq0Var.b.o) {
            return false;
        }
        rk1 rk1Var = (rk1) jg0.x(sq0Var).F.d;
        if (!rk1Var.Q.o) {
            return false;
        }
        long jI0 = rk1Var.I0(0L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jI0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jI0 & 4294967295L));
        long j2 = sq0Var.r;
        float f2 = ((int) (j2 >> 32)) + fIntBitsToFloat;
        float f3 = ((int) (j2 & 4294967295L)) + fIntBitsToFloat2;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        if (fIntBitsToFloat > fIntBitsToFloat3 || fIntBitsToFloat3 > f2) {
            return false;
        }
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L));
        return fIntBitsToFloat2 <= fIntBitsToFloat4 && fIntBitsToFloat4 <= f3;
    }

    public static final Object[] g(Object[] objArr, int i, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        bm.b0(0, i, 6, objArr, objArr2);
        bm.X(i + 2, i, objArr.length, objArr, objArr2);
        objArr2[i] = obj;
        objArr2[i + 1] = obj2;
        return objArr2;
    }

    public static final Object[] h(int i, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 2];
        bm.b0(0, i, 6, objArr, objArr2);
        bm.X(i, i + 2, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public static final Object[] i(int i, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 1];
        bm.b0(0, i, 6, objArr, objArr2);
        bm.X(i, i + 1, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public static nm j() throws InterruptedException {
        nm nmVar = nm.l;
        nmVar.getClass();
        nm nmVar2 = nmVar.f;
        if (nmVar2 == null) {
            long jNanoTime = System.nanoTime();
            nm.i.await(nm.j, TimeUnit.MILLISECONDS);
            nm nmVar3 = nm.l;
            nmVar3.getClass();
            if (nmVar3.f != null || System.nanoTime() - jNanoTime < nm.k) {
                return null;
            }
            return nm.l;
        }
        long jNanoTime2 = nmVar2.g - System.nanoTime();
        if (jNanoTime2 > 0) {
            nm.i.await(jNanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        nm nmVar4 = nm.l;
        nmVar4.getClass();
        nmVar4.f = nmVar2.f;
        nmVar2.f = null;
        return nmVar2;
    }

    public static k6 k(Context context, int i, int i2) {
        return new k6(i, Math.max(Math.min(Math.max(100, A((i / 320.0f) * 100.0f)), Math.min(150, z(((double) b(context, i2)) * 0.2d))), 50), 28, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static ads_mobile_sdk.k7 l(defpackage.fq1 r10) {
        /*
            java.lang.String r0 = "type"
            java.lang.String r1 = ""
            java.lang.String r0 = ads_mobile_sdk.xc1.a(r10, r0, r1)
            java.lang.String r2 = "precision"
            java.lang.String r2 = ads_mobile_sdk.xc1.a(r10, r2, r1)
            java.lang.String r3 = "currency"
            java.lang.String r9 = ads_mobile_sdk.xc1.a(r10, r3, r1)
            java.lang.String r1 = "value"
            long r3 = ads_mobile_sdk.xc1.e(r10, r1)
            int r10 = r0.hashCode()
            r1 = 66934(0x10576, float:9.3795E-41)
            if (r10 == r1) goto L4b
            r1 = 66944(0x10580, float:9.3809E-41)
            if (r10 == r1) goto L3f
            r1 = 1349395245(0x506e232d, float:1.5981131E10)
            if (r10 == r1) goto L2e
            goto L53
        L2e:
            java.lang.String r10 = "ONE_PIXEL"
            boolean r10 = r0.equals(r10)
            if (r10 != 0) goto L37
            goto L53
        L37:
            r0 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 / r0
            ads_mobile_sdk.m7 r10 = ads_mobile_sdk.m7.ONE_PIXEL
        L3c:
            r5 = r10
            r6 = r3
            goto L59
        L3f:
            java.lang.String r10 = "CPM"
            boolean r10 = r0.equals(r10)
            if (r10 != 0) goto L48
            goto L53
        L48:
            ads_mobile_sdk.m7 r10 = ads_mobile_sdk.m7.CPM
            goto L3c
        L4b:
            java.lang.String r10 = "CPC"
            boolean r10 = r0.equals(r10)
            if (r10 != 0) goto L56
        L53:
            ads_mobile_sdk.m7 r10 = ads_mobile_sdk.m7.UNKNOWN
            goto L3c
        L56:
            ads_mobile_sdk.m7 r10 = ads_mobile_sdk.m7.CPC
            goto L3c
        L59:
            int r10 = r2.hashCode()
            r0 = -2131980260(0xffffffff80ec901c, float:-2.1724874E-38)
            if (r10 == r0) goto L86
            r0 = 399232571(0x17cbce3b, float:1.3170627E-24)
            if (r10 == r0) goto L7a
            r0 = 1271254246(0x4bc5cce6, float:2.5926092E7)
            if (r10 == r0) goto L6d
            goto L8e
        L6d:
            java.lang.String r10 = "PUBLISHER_PROVIDED"
            boolean r10 = r2.equals(r10)
            if (r10 != 0) goto L76
            goto L8e
        L76:
            ou2 r10 = defpackage.ou2.c
        L78:
            r8 = r10
            goto L94
        L7a:
            java.lang.String r10 = "PRECISE"
            boolean r10 = r2.equals(r10)
            if (r10 != 0) goto L83
            goto L8e
        L83:
            ou2 r10 = defpackage.ou2.d
            goto L78
        L86:
            java.lang.String r10 = "ESTIMATED"
            boolean r10 = r2.equals(r10)
            if (r10 != 0) goto L91
        L8e:
            ou2 r10 = defpackage.ou2.a
            goto L78
        L91:
            ou2 r10 = defpackage.ou2.b
            goto L78
        L94:
            ads_mobile_sdk.k7 r4 = new ads_mobile_sdk.k7
            r4.<init>(r5, r6, r8, r9)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n52.l(fq1):ads_mobile_sdk.k7");
    }

    public static void m(int i) {
        if (2 > i || i >= 37) {
            xw.n(pk4.r(i, "radix ", " was not in valid range "), new yl1(2, 36, 1));
        }
    }

    public static int n(Context context, String str) {
        int iNoteProxyOpNoThrow;
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) != -1) {
            String strPermissionToOp = AppOpsManager.permissionToOp(str);
            if (strPermissionToOp != null) {
                if (packageName == null) {
                    String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                    if (packagesForUid != null && packagesForUid.length > 0) {
                        packageName = packagesForUid[0];
                    }
                }
                int iMyUid2 = Process.myUid();
                String packageName2 = context.getPackageName();
                if (iMyUid2 == iMyUid && Objects.equals(packageName2, packageName) && Build.VERSION.SDK_INT >= 29) {
                    AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class);
                    iNoteProxyOpNoThrow = appOpsManager == null ? 1 : appOpsManager.checkOpNoThrow(strPermissionToOp, Binder.getCallingUid(), packageName);
                    if (iNoteProxyOpNoThrow == 0) {
                        iNoteProxyOpNoThrow = appOpsManager != null ? appOpsManager.checkOpNoThrow(strPermissionToOp, iMyUid, wk.b(context)) : 1;
                    }
                } else {
                    iNoteProxyOpNoThrow = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(strPermissionToOp, packageName);
                }
                if (iNoteProxyOpNoThrow != 0) {
                    return -2;
                }
            }
            return 0;
        }
        return -1;
    }

    public static final e51 o(Context context) {
        ul5 ul5Var = new ul5(11);
        context.getApplicationContext();
        return new e51(ul5Var, new le(Build.VERSION.SDK_INT >= 31 ? e61.a.a(context) : 0));
    }

    public static final boolean p(char c2, char c3, boolean z) {
        if (c2 == c3) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c2);
        char upperCase2 = Character.toUpperCase(c3);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static final boolean q(long j, long j2) {
        return j == j2;
    }

    public static final qc3 r(View view) {
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_saved_state_registry_owner);
            qc3 qc3Var = tag instanceof qc3 ? (qc3) tag : null;
            if (qc3Var != null) {
                return qc3Var;
            }
            Object objX = nl1.x(view);
            view = objX instanceof View ? (View) objX : null;
        }
        return null;
    }

    public static k6 s(int i, int i2) {
        if (i2 < 50) {
            sp3 sp3Var = fp0.a;
            fp0.c("The maximum height set for the inline adaptive ad size was " + i2 + " dp, which is below the minimum recommended value of 50 dp.", null);
        }
        if (i2 >= 1) {
            return new k6(i, i2, 44, null);
        }
        xw.o(pk4.k(i2, "Invalid maxHeight for inline adaptive banner: "));
        return null;
    }

    public static final int t(int i, int i2) {
        return (i >> i2) & 31;
    }

    public static boolean u(char c2) {
        return Character.isWhitespace(c2) || Character.isSpaceChar(c2);
    }

    public static ku1 v(su1 su1Var, o81 o81Var) {
        tx txVar = tx.F;
        int iOrdinal = su1Var.ordinal();
        if (iOrdinal == 0) {
            return new aw3(o81Var);
        }
        if (iOrdinal == 1) {
            bc3 bc3Var = new bc3();
            bc3Var.a = o81Var;
            bc3Var.b = txVar;
            return bc3Var;
        }
        if (iOrdinal != 2) {
            ki4.a();
            return null;
        }
        r54 r54Var = new r54();
        r54Var.a = o81Var;
        r54Var.b = txVar;
        return r54Var;
    }

    public static aw3 w(o81 o81Var) {
        o81Var.getClass();
        return new aw3(o81Var);
    }

    public static int z(double d2) {
        if (Double.isNaN(d2)) {
            xw.l("Cannot round NaN value.");
            return 0;
        }
        if (d2 > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d2 < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d2);
    }

    public int hashCode() {
        switch (this.a) {
            case 16:
                return toString().hashCode();
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        switch (this.a) {
            case 16:
                String strC = x33.a(getClass()).c();
                strC.getClass();
                return strC;
            default:
                return super.toString();
        }
    }

    public abstract um1 x(int i, byte[] bArr);

    public abstract void y(int i);

    public /* synthetic */ n52() {
    }
}
