package defpackage;

import ads_mobile_sdk.ib;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.util.Log;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class nm4 {
    public static final /* synthetic */ int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100, ib.T0, ib.U0, ib.K0, ib.V0, ib.W0, ib.g1, ib.h1, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 123, 124, 125, 126, 127, UserMetadata.MAX_ROLLOUT_ASSIGNMENTS, 129, 130, 131, 132, 133, 134, 135, 136, 137, 138, 139, 140, 141};

    public static String a(String str, char c) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isUpperCase(cCharAt) && sb.length() != 0) {
                sb.append(c);
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static String b(String str) {
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            char cCharAt = str.charAt(i);
            if (!Character.isLetter(cCharAt)) {
                i++;
            } else if (!Character.isUpperCase(cCharAt)) {
                char upperCase = Character.toUpperCase(cCharAt);
                if (i == 0) {
                    return upperCase + str.substring(1);
                }
                return str.substring(0, i) + upperCase + str.substring(i + 1);
            }
        }
        return str;
    }

    public static /* synthetic */ boolean c(int i, int i2) {
        if (i != 0) {
            return i == i2;
        }
        throw null;
    }

    public static float d(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    public static int e(int i, int i2, boolean z) {
        return (Boolean.hashCode(z) + i) * i2;
    }

    public static int f(Context context, int i, Context context2) {
        context.getClass();
        return d55.o(context2, Integer.valueOf(i));
    }

    public static x70 g(String str) {
        mk1.c(str);
        return new x70();
    }

    public static Exception h(String str, String str2, String str3) {
        Exception exc = new Exception(str);
        Log.e(str2, str3, exc);
        return exc;
    }

    public static String i(String str, w61 w61Var, String str2) {
        return str + w61Var + str2;
    }

    public static String j(String str, StringBuilder sb) {
        return str + ((Object) sb);
    }

    public static void k(int i, int i2, int i3, int i4, int i5) {
        jg0.a(i);
        jg0.a(i2);
        jg0.a(i3);
        jg0.a(i4);
        jg0.a(i5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void l(rb3 rb3Var) throws Exception {
        boolean zIsTerminated;
        if (rb3Var instanceof AutoCloseable) {
            rb3Var.close();
            return;
        }
        if (!(rb3Var instanceof ExecutorService)) {
            if (rb3Var instanceof TypedArray) {
                ((TypedArray) rb3Var).recycle();
                return;
            }
            if (rb3Var instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) rb3Var).release();
                return;
            } else if (rb3Var instanceof MediaDrm) {
                ((MediaDrm) rb3Var).release();
                return;
            } else {
                m23.h();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) rb3Var;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    executorService.shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public static /* synthetic */ void m(Object obj) {
        if (obj == null) {
            return;
        }
        ki4.p();
    }

    public static void n(String str, String str2, Exception exc, Exception exc2) {
        Log.e(str, str2, exc);
        FirebaseCrashlytics.getInstance().recordException(exc2);
    }

    public static boolean o(Context context, int i, SharedPreferences sharedPreferences, String str) {
        return sharedPreferences.getBoolean(str, context.getResources().getBoolean(i));
    }

    public static /* synthetic */ String p(int i) {
        switch (i) {
            case 1:
                return "NONE";
            case 2:
                return "LEFT";
            case 3:
                return "TOP";
            case 4:
                return "RIGHT";
            case 5:
                return "BOTTOM";
            case 6:
                return "BASELINE";
            case 7:
                return "CENTER";
            case 8:
                return "CENTER_X";
            case 9:
                return "CENTER_Y";
            default:
                throw null;
        }
    }

    public static /* synthetic */ int q(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    public static /* synthetic */ String r(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "H5_SHOW_AD_NOT_LOADED" : "MEDIATION_SHOW_ERROR" : "APP_NOT_FOREGROUND" : "AD_REUSED" : "INTERNAL_ERROR";
    }

    public static /* synthetic */ String s(int i) {
        switch (i) {
            case 1:
                return "BEGIN_ARRAY";
            case 2:
                return "END_ARRAY";
            case 3:
                return "BEGIN_OBJECT";
            case 4:
                return "END_OBJECT";
            case 5:
                return "NAME";
            case 6:
                return "STRING";
            case 7:
                return "NUMBER";
            case 8:
                return "BOOLEAN";
            case 9:
                return "NULL";
            case 10:
                return "END_DOCUMENT";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String t(int i) {
        switch (i) {
            case 1:
                return "BEGIN_ARRAY";
            case 2:
                return "END_ARRAY";
            case 3:
                return "BEGIN_OBJECT";
            case 4:
                return "END_OBJECT";
            case 5:
                return "NAME";
            case 6:
                return "STRING";
            case 7:
                return "NUMBER";
            case 8:
                return "BOOLEAN";
            case 9:
                return "NULL";
            case 10:
                return "END_DOCUMENT";
            default:
                return "null";
        }
    }

    public static /* synthetic */ int[] u(int i) {
        int[] iArr = new int[i];
        System.arraycopy(a, 0, iArr, 0, i);
        return iArr;
    }
}
