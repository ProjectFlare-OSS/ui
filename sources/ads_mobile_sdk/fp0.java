package ads_mobile_sdk;

import android.util.Log;
import defpackage.m51;
import defpackage.qp3;
import defpackage.sp3;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fp0 {
    public static final sp3 a = new sp3(new m51(26));

    public static void a(defpackage.o81 o81Var) {
        o81Var.getClass();
        if (un.a() == vn.PRODUCTION || !a("GoogleMobileAds", 2)) {
            return;
        }
        sp3 sp3Var = a;
        CharSequence charSequence = (CharSequence) o81Var.invoke();
        sp3Var.getClass();
        charSequence.getClass();
        Iterator itR = sp3Var.c.r(sp3Var, charSequence);
        while (true) {
            qp3 qp3Var = (qp3) itR;
            if (!qp3Var.hasNext()) {
                return;
            }
            String str = (String) qp3Var.next();
            Log.v("GoogleMobileAds", Thread.currentThread().getName() + ": " + str);
        }
    }

    public static void b(String str, Throwable th) {
        str.getClass();
        if (a("GoogleMobileAds", 2)) {
            sp3 sp3Var = a;
            sp3Var.getClass();
            Iterator itR = sp3Var.c.r(sp3Var, str);
            while (true) {
                qp3 qp3Var = (qp3) itR;
                if (!qp3Var.hasNext()) {
                    break;
                }
                String str2 = (String) qp3Var.next();
                Log.v("GoogleMobileAds", Thread.currentThread().getName() + ": " + str2);
            }
            if (th != null) {
                String stackTraceString = Log.getStackTraceString(th);
                stackTraceString.getClass();
                Log.v("GoogleMobileAds", stackTraceString);
            }
        }
    }

    public static void c(String str, Throwable th) {
        str.getClass();
        if (a("GoogleMobileAds", 5)) {
            sp3 sp3Var = a;
            sp3Var.getClass();
            Iterator itR = sp3Var.c.r(sp3Var, str);
            while (true) {
                qp3 qp3Var = (qp3) itR;
                if (!qp3Var.hasNext()) {
                    break;
                }
                String str2 = (String) qp3Var.next();
                Log.w("GoogleMobileAds", Thread.currentThread().getName() + ": " + str2);
            }
            if (th != null) {
                String stackTraceString = Log.getStackTraceString(th);
                stackTraceString.getClass();
                Log.w("GoogleMobileAds", stackTraceString);
            }
        }
    }

    public static void a(String str, Throwable th, String str2) {
        str.getClass();
        str2.getClass();
        if (a(str2, 4)) {
            sp3 sp3Var = a;
            sp3Var.getClass();
            Iterator itR = sp3Var.c.r(sp3Var, str);
            while (true) {
                qp3 qp3Var = (qp3) itR;
                if (!qp3Var.hasNext()) {
                    break;
                }
                String str3 = (String) qp3Var.next();
                Log.i(str2, Thread.currentThread().getName() + ": " + str3);
            }
            if (th != null) {
                String stackTraceString = Log.getStackTraceString(th);
                stackTraceString.getClass();
                Log.i(str2, stackTraceString);
            }
        }
    }

    public static /* synthetic */ void a(String str, RuntimeException runtimeException, String str2, int i) {
        if ((i & 2) != 0) {
            runtimeException = null;
        }
        if ((i & 4) != 0) {
            str2 = "GoogleMobileAds";
        }
        a(str, runtimeException, str2);
    }

    public static boolean a(String str, int i) {
        str.getClass();
        return i >= un.b || Log.isLoggable(str, i);
    }

    public static void a(String str, Throwable th) {
        str.getClass();
        if (a("GoogleMobileAds", 6)) {
            sp3 sp3Var = a;
            sp3Var.getClass();
            Iterator itR = sp3Var.c.r(sp3Var, str);
            while (true) {
                qp3 qp3Var = (qp3) itR;
                if (!qp3Var.hasNext()) {
                    break;
                }
                String str2 = (String) qp3Var.next();
                Log.e("GoogleMobileAds", Thread.currentThread().getName() + ": " + str2);
            }
            if (th != null) {
                String stackTraceString = Log.getStackTraceString(th);
                stackTraceString.getClass();
                Log.e("GoogleMobileAds", stackTraceString);
            }
        }
    }

    public static sp3 a() {
        return a;
    }
}
