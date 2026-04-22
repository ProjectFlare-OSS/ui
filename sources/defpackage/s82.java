package defpackage;

import ads_mobile_sdk.fp0;
import ads_mobile_sdk.we1;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class s82 {
    public static /* synthetic */ String A(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "null" : "REMOVING" : "ADDING" : "NONE";
    }

    public static /* synthetic */ String B(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "INVISIBLE" : "GONE" : "VISIBLE" : "REMOVED";
    }

    public static /* synthetic */ String C(int i) {
        switch (i) {
            case 1:
                return "ENQUEUED";
            case 2:
                return "RUNNING";
            case 3:
                return "SUCCEEDED";
            case 4:
                return "FAILED";
            case 5:
                return "BLOCKED";
            case 6:
                return "CANCELLED";
            default:
                return "null";
        }
    }

    public static final void a(View view, int i) {
        int iQ = nm4.q(i);
        if (iQ == 0) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                if (m71.H(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                }
                viewGroup.removeView(view);
                return;
            }
            return;
        }
        if (iQ == 1) {
            if (m71.H(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
            }
            view.setVisibility(0);
            return;
        }
        if (iQ == 2) {
            if (m71.H(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
            }
            view.setVisibility(8);
            return;
        }
        if (iQ != 3) {
            return;
        }
        if (m71.H(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
        }
        view.setVisibility(4);
    }

    public static Number b(int i, jq1 jq1Var) {
        if (i == 1) {
            return Double.valueOf(jq1Var.W());
        }
        if (i == 2) {
            return new ju1(jq1Var.d0());
        }
        if (i == 3) {
            String strD0 = jq1Var.d0();
            if (strD0.indexOf(46) >= 0) {
                return i(strD0, jq1Var);
            }
            try {
                return Long.valueOf(Long.parseLong(strD0));
            } catch (NumberFormatException unused) {
                return i(strD0, jq1Var);
            }
        }
        String strD02 = jq1Var.d0();
        try {
            return d55.B(strD02);
        } catch (NumberFormatException e) {
            StringBuilder sbS = pk4.s("Cannot parse ", strD02, "; at path ");
            sbS.append(jq1Var.E());
            throw new gq1(sbS.toString(), e);
        }
    }

    public static int c(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == 4) {
            return 4;
        }
        if (i == 8) {
            return 3;
        }
        xw.l(pk4.k(i, "Unknown visibility "));
        return 0;
    }

    public static int d(View view) {
        if (view.getAlpha() == 0.0f && view.getVisibility() == 0) {
            return 4;
        }
        return c(view.getVisibility());
    }

    public static int e(Boolean bool) {
        if (bool == null) {
            return 1;
        }
        return bool.booleanValue() ? 2 : 3;
    }

    public static final boolean f(int i) {
        return !l04.a();
    }

    public static final boolean g(int i) {
        Boolean bool;
        if (l04.a()) {
            try {
                bool = (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", null).invoke(null, null);
            } catch (Exception unused) {
                l04.a.info("Conscrypt is not available or does not support checking for FIPS build.");
                bool = Boolean.FALSE;
            }
            if (!bool.booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean h(int i) {
        return i == 3 || i == 4 || i == 6;
    }

    public static Double i(String str, jq1 jq1Var) throws x22 {
        try {
            Double dValueOf = Double.valueOf(str);
            if (dValueOf.isInfinite() || dValueOf.isNaN()) {
                boolean z = true;
                if (jq1Var.o != 1) {
                    z = false;
                }
                if (!z) {
                    throw new x22("JSON forbids NaN and infinities: " + dValueOf + "; at path " + jq1Var.E());
                }
            }
            return dValueOf;
        } catch (NumberFormatException e) {
            StringBuilder sbS = pk4.s("Cannot parse ", str, "; at path ");
            sbS.append(jq1Var.E());
            throw new gq1(sbS.toString(), e);
        }
    }

    public static int j(int i, float f, int i2) {
        return (Float.hashCode(f) + i) * i2;
    }

    public static int k(int i, String str, int i2) {
        return (str.hashCode() + i) * i2;
    }

    public static we1 l(LinkedHashMap linkedHashMap, String str, cw4 cw4Var, LinkedHashMap linkedHashMap2) {
        linkedHashMap.put(str, cw4Var);
        return new we1(linkedHashMap2);
    }

    public static SharedPreferences m(Context context, int i) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), i);
        sharedPreferences.getClass();
        return sharedPreferences;
    }

    public static ClassCastException n(Object obj) {
        obj.getClass();
        return new ClassCastException();
    }

    public static String o(char c, String str, String str2) {
        return str + str2 + c;
    }

    public static String p(String str, String str2) {
        return str + str2;
    }

    public static String q(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String r(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static String s(StringBuilder sb, int i, char c) {
        sb.append(i);
        sb.append(c);
        return sb.toString();
    }

    public static String t(StringBuilder sb, String str, char c) {
        sb.append(str);
        sb.append(c);
        return sb.toString();
    }

    public static String u(StringBuilder sb, boolean z, String str) {
        sb.append(z);
        sb.append(str);
        return sb.toString();
    }

    public static StringBuilder v(int i, int i2, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb;
    }

    public static /* synthetic */ void w(AutoCloseable autoCloseable) throws Exception {
        boolean zIsTerminated;
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (!(autoCloseable instanceof ExecutorService)) {
            if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
                return;
            }
            if (autoCloseable instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) autoCloseable).release();
                return;
            } else if (autoCloseable instanceof MediaDrm) {
                ((MediaDrm) autoCloseable).release();
                return;
            } else {
                m23.h();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) autoCloseable;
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

    public static void x(String str, String str2, String str3, String str4, String str5) {
        fp0.b(str + str2 + str3 + str4 + str5, null);
    }

    public static String y(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static /* synthetic */ String z(int i) {
        switch (i) {
            case 1:
                return "NOT_REQUIRED";
            case 2:
                return "CONNECTED";
            case 3:
                return "UNMETERED";
            case 4:
                return "NOT_ROAMING";
            case 5:
                return "METERED";
            case 6:
                return "TEMPORARILY_UNMETERED";
            default:
                return "null";
        }
    }
}
