package defpackage;

import ads_mobile_sdk.cm0;
import ads_mobile_sdk.oq0;
import ads_mobile_sdk.su2;
import ads_mobile_sdk.un;
import ads_mobile_sdk.vl;
import ads_mobile_sdk.vn;
import android.R;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wx4 {
    public static final String[] a = {"standard", "accelerate", "decelerate", "linear"};
    public static final k23 b = new k23();
    public static final ii4 c;
    public static final wv4 d;

    static {
        int i = 9;
        c = new ii4(i);
        d = new wv4(i);
    }

    public static ey5 A(Object obj) {
        ey5 ey5Var = new ey5();
        ey5Var.m(obj);
        return ey5Var;
    }

    public static BigInteger B(byte[] bArr) {
        return new BigInteger(1, bArr);
    }

    public static float C(TypedArray typedArray, int i, float f) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        return (typedValuePeekValue != null && typedValuePeekValue.type == 5) ? TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()) : f;
    }

    public static Object D(Future future) {
        Object obj;
        if (!future.isDone()) {
            xw.p(ll0.C("Future was expected to be done: %s", future));
            return null;
        }
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static String E(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return "TRuntime.".concat(str);
        }
        String strConcat = "TRuntime.".concat(str);
        return strConcat.length() > 23 ? strConcat.substring(0, 23) : strConcat;
    }

    public static String F(int i) {
        List listD0 = bs3.d0("0,0,1,1,25\n5,-4,1.2,1.2,15\n10,-8,1.1,1,-10\n15,-10,1.7,1.4,20\n20,-12,1,1,-15\n25,-13,1.4,1.4,-28\n30,-14,1.1,1.1,28\n35,-15,1,1,-20\n40,-16,1.8,1.4,12\n45,-17,1.2,1.2,-12", 6, new String[]{"\n"});
        if (i < 0 || i > listD0.size()) {
            RuntimeException runtimeException = new RuntimeException(pk4.k(i, "Number of waves not in range: "));
            Log.e("VolumeStyles", "", runtimeException);
            FirebaseCrashlytics.getInstance().recordException(runtimeException);
            i = listD0.size() / 2;
        }
        return l50.T(listD0.subList(0, i), "\n", null, null, 0, null, 62);
    }

    public static kj1 G(Object obj) {
        return obj == null ? kj1.b : new kj1(obj);
    }

    public static final boolean H(kf0 kf0Var) {
        ep1 ep1Var = (ep1) kf0Var.j().get(tx.y);
        if (ep1Var != null) {
            return ep1Var.b();
        }
        return true;
    }

    public static boolean I(Context context, int i) {
        if (S(i, context, "com.google.android.gms")) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.google.android.gms", 64);
                yb1 yb1VarA = yb1.a(context);
                yb1VarA.getClass();
                if (packageInfo != null) {
                    if (!yb1.c(packageInfo, false)) {
                        if (yb1.c(packageInfo, true)) {
                            if (!tb1.a((Context) yb1VarA.a)) {
                                Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
                            }
                        }
                    }
                    return true;
                }
                return false;
            } catch (PackageManager.NameNotFoundException unused) {
                if (Log.isLoggable("UidVerifier", 3)) {
                    Log.d("UidVerifier", "Package manager can't find google play services package, defaulting to false");
                }
            }
        }
        return false;
    }

    public static boolean J(double d2, int i, int i2) {
        return d2 >= ((double) i) && d2 < ((double) i2);
    }

    public static s34 K(Callable callable, Executor executor) {
        s34 s34Var = new s34(callable);
        executor.execute(s34Var);
        return s34Var;
    }

    public static final void L(Object obj) throws Throwable {
        if (obj instanceof i73) {
            throw ((i73) obj).a;
        }
    }

    public static final int M(long j) {
        float[] fArr = u60.a;
        return (int) (s50.a(j, u60.e) >>> 32);
    }

    public static byte[] N(BigInteger bigInteger, int i) throws GeneralSecurityException {
        if (bigInteger.signum() == -1) {
            xw.l("integer must be nonnegative");
            return null;
        }
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length == i) {
            return byteArray;
        }
        int i2 = i + 1;
        if (byteArray.length > i2) {
            ki4.s("integer too large");
            return null;
        }
        if (byteArray.length != i2) {
            byte[] bArr = new byte[i];
            System.arraycopy(byteArray, 0, bArr, i - byteArray.length, byteArray.length);
            return bArr;
        }
        if (byteArray[0] == 0) {
            return Arrays.copyOfRange(byteArray, 1, byteArray.length);
        }
        ki4.s("integer too large");
        return null;
    }

    public static final long O(long j) {
        return (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (j >> 32)) << 32);
    }

    public static String P(long j) {
        return "PointerId(value=" + j + ')';
    }

    public static t2 Q(my1 my1Var, m91 m91Var, Executor executor) {
        int i = u2.j;
        t2 t2Var = new t2(my1Var, m91Var);
        my1Var.a(t2Var, ll0.K(executor, t2Var));
        return t2Var;
    }

    public static s2 R(my1 my1Var, dm dmVar, Executor executor) {
        int i = u2.j;
        executor.getClass();
        s2 s2Var = new s2(my1Var, dmVar);
        my1Var.a(s2Var, ll0.K(executor, s2Var));
        return s2Var;
    }

    public static boolean S(int i, Context context, String str) {
        tu tuVarA = jh4.a(context);
        tuVarA.getClass();
        try {
            AppOpsManager appOpsManager = (AppOpsManager) tuVarA.a.getSystemService("appops");
            if (appOpsManager == null) {
                throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
            }
            appOpsManager.checkPackage(i, str);
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }

    public static ey5 T(List list) {
        if (list == null || list.isEmpty()) {
            return A(null);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((gx3) it.next()) == null) {
                ki4.q("null tasks are not accepted");
                return null;
            }
        }
        ey5 ey5Var = new ey5();
        b35 b35Var = new b35(list.size(), ey5Var);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            gx3 gx3Var = (gx3) it2.next();
            fp0 fp0Var = ix3.b;
            gx3Var.c(fp0Var, b35Var);
            gx3Var.b(fp0Var, b35Var);
            gx3Var.a(fp0Var, b35Var);
        }
        return ey5Var;
    }

    public static ey5 U(gx3... gx3VarArr) {
        if (gx3VarArr.length == 0) {
            return A(Collections.EMPTY_LIST);
        }
        List listAsList = Arrays.asList(gx3VarArr);
        jg4 jg4Var = ix3.a;
        if (listAsList == null || listAsList.isEmpty()) {
            return A(Collections.EMPTY_LIST);
        }
        List list = listAsList;
        return T(list).e(jg4Var, new la5(list));
    }

    public static Object V(gx3 gx3Var) throws ExecutionException {
        if (gx3Var.i()) {
            return gx3Var.g();
        }
        if (((ey5) gx3Var).d) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(gx3Var.f());
    }

    public static c45 W(Object obj) {
        if (obj == null) {
            return c45.qo;
        }
        if (obj instanceof String) {
            return new m45((String) obj);
        }
        if (obj instanceof Double) {
            return new m35((Double) obj);
        }
        if (obj instanceof Long) {
            return new m35(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new m35(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new e35((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                xw.l("Invalid value type");
                return null;
            }
            a35 a35Var = new a35();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                a35Var.v(a35Var.t(), W(it.next()));
            }
            return a35Var;
        }
        v35 v35Var = new v35();
        Map map = (Map) obj;
        for (Object string : map.keySet()) {
            c45 c45VarW = W(map.get(string));
            if (string != null) {
                if (!(string instanceof String)) {
                    string = string.toString();
                }
                v35Var.d((String) string, c45VarW);
            }
        }
        return v35Var;
    }

    public static c45 X(fk5 fk5Var) {
        if (fk5Var == null) {
            return c45.po;
        }
        int iW = fk5Var.w() - 1;
        if (iW == 1) {
            return fk5Var.q() ? new m45(fk5Var.r()) : c45.wo;
        }
        if (iW == 2) {
            return fk5Var.u() ? new m35(Double.valueOf(fk5Var.v())) : new m35(null);
        }
        if (iW == 3) {
            return fk5Var.s() ? new e35(Boolean.valueOf(fk5Var.t())) : new e35(null);
        }
        if (iW != 4) {
            xw.l("Unknown type found. Cannot convert entity");
            return null;
        }
        List listO = fk5Var.o();
        ArrayList arrayList = new ArrayList();
        Iterator it = listO.iterator();
        while (it.hasNext()) {
            arrayList.add(X((fk5) it.next()));
        }
        return new f45(fk5Var.p(), arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long a(float r21, float r22, float r23, float r24, defpackage.t60 r25) {
        /*
            Method dump skipped, instruction units count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wx4.a(float, float, float, float, t60):long");
    }

    public static final long b(int i) {
        long j = ((long) i) << 32;
        int i2 = s50.g;
        return j;
    }

    public static final long c(long j) {
        long j2 = j << 32;
        int i = s50.g;
        return j2;
    }

    public static long d(float f, float f2, float f3, float f4, int i) {
        if ((i & 8) != 0) {
            f4 = 1.0f;
        }
        return a(f, f2, f3, f4, u60.e);
    }

    public static final ce0 e(ye0 ye0Var) {
        if (ye0Var.get(tx.y) == null) {
            ye0Var = ye0Var.plus(vl5.b());
        }
        return new ce0(ye0Var);
    }

    public static long f(fq1 fq1Var, fq1 fq1Var2, oq0 oq0Var, long j) throws Exception {
        gs0 gs0Var = gs0.MILLISECONDS;
        try {
            try {
                int i = es0.d;
                xp1 xp1VarA = fq1Var.A(String.valueOf(oq0Var.getNumber()));
                xp1VarA.getClass();
                return as4.H(xp1VarA.q(), gs0Var);
            } catch (Exception unused) {
                int i2 = es0.d;
                xp1 xp1VarA2 = fq1Var2.A(String.valueOf(oq0Var.getNumber()));
                xp1VarA2.getClass();
                return as4.H(xp1VarA2.q(), gs0Var);
            }
        } catch (Exception unused2) {
            if (un.a() == vn.PRODUCTION) {
                return j;
            }
            ki4.k(oq0Var, "No default value for signal: ");
            return 0L;
        }
    }

    public static long g(cm0 cm0Var, oq0 oq0Var) {
        oq0Var.getClass();
        fq1 fq1Var = cm0.A;
        fq1Var.getClass();
        return f((fq1) cm0Var.a("gads:signal_source_timeouts_ms", fq1Var, vl.i), fq1Var, oq0Var, su2.c.a);
    }

    public static File h(String str, File file, String str2) {
        File file2 = null;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        if (!TextUtils.isEmpty(str)) {
            file2 = new File(file, str);
            i(file2, false);
        }
        return new File(file2, str2);
    }

    public static void i(File file, boolean z) {
        if (z && file.exists() && !file.isDirectory()) {
            file.delete();
        }
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    public static boolean j(fq1 fq1Var, fq1 fq1Var2, oq0 oq0Var) throws Exception {
        try {
            try {
                xp1 xp1VarA = fq1Var.A(String.valueOf(oq0Var.getNumber()));
                xp1VarA.getClass();
                return xp1VarA.b();
            } catch (Exception unused) {
                if (un.a() == vn.PRODUCTION) {
                    return false;
                }
                ki4.k(oq0Var, "No default value for signal: ");
                return false;
            }
        } catch (Exception unused2) {
            xp1 xp1VarA2 = fq1Var2.A(String.valueOf(oq0Var.getNumber()));
            xp1VarA2.getClass();
            return xp1VarA2.b();
        }
    }

    public static boolean k(File file) {
        boolean z;
        if (!file.exists()) {
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            int length = fileArrListFiles.length;
            z = true;
            for (int i = 0; i < length; i++) {
                File file2 = fileArrListFiles[i];
                z = file2 != null && k(file2) && z;
            }
        } else {
            z = true;
        }
        return file.delete() && z;
    }

    public static boolean l(File file, byte[] bArr) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                if (Build.VERSION.SDK_INT >= 34) {
                    file.setReadOnly();
                }
                fileOutputStream2.write(bArr);
                fileOutputStream2.flush();
                dk0.m(fileOutputStream2);
                return true;
            } catch (IOException unused) {
                fileOutputStream = fileOutputStream2;
                dk0.m(fileOutputStream);
                return false;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                dk0.m(fileOutputStream);
                throw th;
            }
        } catch (IOException unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static final void m(v3 v3Var, of3 of3Var) {
        kf3 kf3Var = of3Var.d;
        lc2 lc2Var = kf3Var.a;
        Object objG = kf3Var.a.g(sf3.v);
        if (objG == null) {
            objG = null;
        }
        if (y25.e(of3Var)) {
            Object objG2 = lc2Var.g(jf3.w);
            if (objG2 == null) {
                objG2 = null;
            }
            a3 a3Var = (a3) objG2;
            if (a3Var != null) {
                v3Var.b(new p3(R.id.accessibilityActionPageUp, a3Var.a));
            }
            Object objG3 = lc2Var.g(jf3.y);
            if (objG3 == null) {
                objG3 = null;
            }
            a3 a3Var2 = (a3) objG3;
            if (a3Var2 != null) {
                v3Var.b(new p3(R.id.accessibilityActionPageDown, a3Var2.a));
            }
            Object objG4 = lc2Var.g(jf3.x);
            if (objG4 == null) {
                objG4 = null;
            }
            a3 a3Var3 = (a3) objG4;
            if (a3Var3 != null) {
                v3Var.b(new p3(R.id.accessibilityActionPageLeft, a3Var3.a));
            }
            Object objG5 = lc2Var.g(jf3.z);
            a3 a3Var4 = (a3) (objG5 != null ? objG5 : null);
            if (a3Var4 != null) {
                v3Var.b(new p3(R.id.accessibilityActionPageRight, a3Var4.a));
            }
        }
    }

    public static j50 n(my1... my1VarArr) {
        o43 o43VarP;
        nj1 nj1Var = qj1.b;
        if (my1VarArr.length == 0) {
            o43VarP = o43.e;
        } else {
            Object[] objArr = (Object[]) my1VarArr.clone();
            k85.d(objArr.length, objArr);
            o43VarP = qj1.p(objArr.length, objArr);
        }
        return new j50(o43VarP);
    }

    public static Object o(gx3 gx3Var, long j, TimeUnit timeUnit) throws TimeoutException {
        n95.i("Must not be called on the main application thread");
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null && Objects.equals(looperMyLooper.getThread().getName(), "GoogleApiHandler")) {
            xw.p("Must not be called on GoogleApiHandler thread.");
            return null;
        }
        n95.k(gx3Var, "Task must not be null");
        n95.k(timeUnit, "TimeUnit must not be null");
        if (gx3Var.h()) {
            return V(gx3Var);
        }
        qa0 qa0Var = new qa0(1);
        Executor executor = ix3.b;
        gx3Var.c(executor, qa0Var);
        gx3Var.b(executor, qa0Var);
        gx3Var.a(executor, qa0Var);
        if (qa0Var.b.await(j, timeUnit)) {
            return V(gx3Var);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static Object p(ey5 ey5Var) throws InterruptedException {
        n95.i("Must not be called on the main application thread");
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null && Objects.equals(looperMyLooper.getThread().getName(), "GoogleApiHandler")) {
            xw.p("Must not be called on GoogleApiHandler thread.");
            return null;
        }
        if (ey5Var.h()) {
            return V(ey5Var);
        }
        qa0 qa0Var = new qa0(1);
        Executor executor = ix3.b;
        ey5Var.c(executor, qa0Var);
        ey5Var.b(executor, qa0Var);
        ey5Var.a(executor, qa0Var);
        qa0Var.b.await();
        return V(ey5Var);
    }

    public static ey5 q(Callable callable, Executor executor) {
        n95.k(executor, "Executor must not be null");
        ey5 ey5Var = new ey5();
        executor.execute(new zv5(1, ey5Var, callable));
        return ey5Var;
    }

    public static final void r(kf0 kf0Var, CancellationException cancellationException) {
        ep1 ep1Var = (ep1) kf0Var.j().get(tx.y);
        if (ep1Var != null) {
            ep1Var.c(cancellationException);
        } else {
            zz0.r(kf0Var, "Scope cannot be cancelled because it does not have a job: ");
        }
    }

    public static void s(long j, String str) {
        if (j >= 0) {
            return;
        }
        xw.l(str);
    }

    public static final double t(double d2, gs0 gs0Var, gs0 gs0Var2) {
        long jConvert = gs0Var2.a.convert(1L, gs0Var.a);
        return jConvert > 0 ? d2 * jConvert : d2 / r8.convert(1L, r9);
    }

    public static final Object u(e91 e91Var, ee0 ee0Var) {
        td3 td3Var = new td3(ee0Var, ee0Var.getContext());
        return y25.z(td3Var, true, td3Var, e91Var);
    }

    public static final i73 v(Throwable th) {
        th.getClass();
        return new i73(th);
    }

    public static void w(String str, String str2, Object obj) {
        String strE = E(str);
        if (Log.isLoggable(strE, 3)) {
            Log.d(strE, String.format(str2, obj));
        }
    }

    public static void x(String str, String str2, Exception exc) {
        String strE = E(str);
        if (Log.isLoggable(strE, 6)) {
            Log.e(strE, str2, exc);
        }
    }

    public static final boolean y(long j, long j2) {
        return j == j2;
    }

    public static ey5 z(Exception exc) {
        ey5 ey5Var = new ey5();
        ey5Var.o(exc);
        return ey5Var;
    }
}
