package defpackage;

import ads_mobile_sdk.cm0;
import ads_mobile_sdk.vl;
import ads_mobile_sdk.wn2;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.view.View;
import com.tombayley.volumepanel.R;
import java.security.InvalidKeyException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class um1 {
    public static final int[] a = new int[0];
    public static final long[] b = new long[0];
    public static final Object[] c = new Object[0];
    public static xr2 d = new xr2(false, 0, null);
    public static final ii4 e;
    public static final wv4 f;

    static {
        int i = 1;
        e = new ii4(i);
        f = new wv4(i);
    }

    public um1(byte[] bArr) throws InvalidKeyException {
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        z00.a(bArr);
    }

    public static String A(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e2) {
            String strY = s82.y(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strY), (Throwable) e2);
            return s82.r("<", strY, " threw ", e2.getClass().getName(), ">");
        }
    }

    public static final long a(float f2, float f3) {
        return (((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }

    public static wn2 b(fq1 fq1Var) {
        try {
            String strS = fq1Var.A("name").s();
            strS.getClass();
            xp1 xp1VarA = fq1Var.A("info");
            return new wn2(xp1VarA != null ? xp1VarA.o() : null, strS);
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

    public static void c(ThreadPoolExecutor threadPoolExecutor, int i, cm0 cm0Var) {
        int i2 = es0.d;
        threadPoolExecutor.setKeepAliveTime(es0.e(((es0) cm0Var.a("gad:thread_keep_alive_time", new es0(as4.G(10, gs0.SECONDS)), vl.j)).a), TimeUnit.MILLISECONDS);
        if (i > threadPoolExecutor.getMaximumPoolSize()) {
            threadPoolExecutor.setMaximumPoolSize(i);
            threadPoolExecutor.setCorePoolSize(i);
        } else {
            threadPoolExecutor.setCorePoolSize(i);
            threadPoolExecutor.setMaximumPoolSize(i);
        }
    }

    public static boolean d(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static final int e(int i, int i2, int[] iArr) {
        iArr.getClass();
        int i3 = i - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i2) {
                i4 = i5 + 1;
            } else {
                if (i6 <= i2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    public static final int f(long[] jArr, int i, long j) {
        jArr.getClass();
        int i2 = i - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            long j2 = jArr[i4];
            if (j2 < j) {
                i3 = i4 + 1;
            } else {
                if (j2 <= j) {
                    return i4;
                }
                i2 = i4 - 1;
            }
        }
        return ~i3;
    }

    public static int g(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    public static int h(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    public static boolean i(CharSequence charSequence, String str) {
        char c2;
        int length = charSequence.length();
        if (charSequence == str) {
            return true;
        }
        if (length == str.length()) {
            for (int i = 0; i < length; i++) {
                if (charSequence.charAt(i) == str.charAt(i) || ((c2 = (char) ((r3 | ' ') - 97)) < 26 && c2 == ((char) ((r4 | ' ') - 97)))) {
                }
            }
            return true;
        }
        return false;
    }

    public static final bw1 j(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_lifecycle_owner);
            bw1 bw1Var = tag instanceof bw1 ? (bw1) tag : null;
            if (bw1Var != null) {
                return bw1Var;
            }
            Object objX = nl1.x(view);
            view = objX instanceof View ? (View) objX : null;
        }
        return null;
    }

    public static int k(ak1 ak1Var, int i) {
        int iM;
        int i2;
        if (ak1Var == null) {
            return 0;
        }
        hl2 hl2VarB = ak1Var.b();
        xg xgVar = xg.h;
        hl2 hl2Var = hl2.a;
        if (hl2VarB == hl2Var) {
            if (ak1Var.b() == hl2Var) {
                iM = m(ak1Var, i);
            } else {
                iM = ak1Var.a;
                if (ak1Var.a() == xgVar) {
                    iM *= 3;
                }
            }
            i2 = ak1Var.c;
        } else {
            if (ak1Var.b() == hl2Var) {
                iM = ak1Var.a;
                if (ak1Var.a() == xgVar) {
                    iM *= 3;
                }
            } else {
                iM = m(ak1Var, i);
            }
            i2 = ak1Var.d;
        }
        return iM + i2;
    }

    public static final w61 l(vh vhVar, Class cls) {
        List<w61> listZ = vhVar.m().c.z();
        listZ.getClass();
        for (w61 w61Var : listZ) {
            if (w61Var.getClass().equals(cls)) {
                return w61Var;
            }
        }
        return null;
    }

    public static int m(ak1 ak1Var, int i) {
        int i2 = ak1Var.q;
        int i3 = ak1Var.a;
        int i4 = ak1Var.g;
        int i5 = ak1Var.b;
        int i6 = 0;
        for (int i7 = 0; i7 < i2; i7++) {
            int i8 = i4 / 2;
            int i9 = i3 + i8 + i6;
            if (i == i7) {
                return i9;
            }
            i6 = i3 + i5 + i8 + i9;
        }
        return ak1Var.a() == xg.h ? (i3 * 2) + i6 : i6;
    }

    public static boolean n(Context context) {
        return nm4.o(context, R.bool.default_panel_auto_dark_mode, s82.m(context, 0), context.getString(R.string.key_panel_auto_dark_mode));
    }

    public static ArrayList o(SharedPreferences sharedPreferences, String str, ArrayList arrayList) {
        String string = sharedPreferences.getString(str, null);
        if (string == null) {
            return arrayList;
        }
        if (string.length() == 0) {
            return new ArrayList();
        }
        List listD0 = bs3.d0(string, 6, new String[]{","});
        ArrayList arrayList2 = new ArrayList(m50.E(listD0, 10));
        Iterator it = listD0.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(Integer.parseInt((String) it.next())));
        }
        return new ArrayList(arrayList2);
    }

    public static void p(vh vhVar, int i, Intent intent) {
        if (i != -1 || intent == null) {
            if (q7.g == null) {
                Context applicationContext = vhVar.getApplicationContext();
                applicationContext.getClass();
                q7.g = new q7(applicationContext);
            }
            q7.g.getClass();
            q7.h = null;
            return;
        }
        if (q7.g == null) {
            Context applicationContext2 = vhVar.getApplicationContext();
            applicationContext2.getClass();
            q7.g = new q7(applicationContext2);
        }
        q7.g.getClass();
        Object objClone = intent.clone();
        objClone.getClass();
        q7.h = (Intent) objClone;
        SharedPreferences sharedPreferences = vhVar.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
        sharedPreferences.getClass();
        sharedPreferences.edit().putBoolean("key_has_accepted_screen_capture_once", true).apply();
    }

    public static final boolean q(du1 du1Var) {
        if (du1Var.j == null) {
            return false;
        }
        du1 du1VarQ = du1Var.q();
        return (du1VarQ != null ? du1VarQ.j : null) == null || du1Var.G.b;
    }

    public static ig3 r(e91 e91Var) {
        ig3 ig3Var = new ig3();
        ig3Var.d = y25.j(ig3Var, ig3Var, e91Var);
        return ig3Var;
    }

    public static void t(RuntimeException runtimeException, String str) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(stackTrace[i2].getClassName())) {
                i = i2;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
    }

    public static void u(SharedPreferences sharedPreferences, String str, ArrayList arrayList) {
        str.getClass();
        arrayList.getClass();
        sharedPreferences.edit().putString(str, l50.T(arrayList, ",", null, null, 0, null, 62)).apply();
    }

    public static void v() {
        ht1 ht1Var = new ht1();
        t(ht1Var, um1.class.getName());
        throw ht1Var;
    }

    public static void w(String str) {
        x70 x70Var = new x70(s82.q("lateinit property ", str, " has not been initialized"));
        t(x70Var, um1.class.getName());
        throw x70Var;
    }

    public static final f23 x(Rect rect) {
        return new f23(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [a34, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v0, types: [q81] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [w92] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [w92] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [wc2] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [wc2] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static final void y(a34 a34Var, q81 q81Var) {
        if (!((w92) a34Var).b.o) {
            mk1.b("visitSubtreeIf called on an unattached node");
        }
        wc2 wc2Var = new wc2(new w92[16]);
        w92 w92Var = ((w92) a34Var).b;
        w92 w92Var2 = w92Var.g;
        if (w92Var2 == null) {
            jg0.e(wc2Var, w92Var);
        } else {
            wc2Var.b(w92Var2);
        }
        while (true) {
            int i = wc2Var.c;
            if (i == 0) {
                return;
            }
            w92 w92Var3 = (w92) wc2Var.l(i - 1);
            if ((w92Var3.e & 262144) != 0) {
                for (w92 w92Var4 = w92Var3; w92Var4 != null && w92Var4.o; w92Var4 = w92Var4.g) {
                    if ((w92Var4.d & 262144) != 0) {
                        ?? G = w92Var4;
                        ?? wc2Var2 = 0;
                        while (G != 0) {
                            if (G instanceof a34) {
                                a34 a34Var2 = (a34) G;
                                z24 z24Var = (d(a34Var.c(), a34Var2.c()) && a34Var.getClass() == a34Var2.getClass()) ? (z24) q81Var.invoke(a34Var2) : z24.a;
                                if (z24Var == z24.c) {
                                    return;
                                }
                                if (z24Var == z24.b) {
                                    break;
                                }
                            } else if ((G.d & 262144) != 0 && (G instanceof hn0)) {
                                int i2 = 0;
                                w92 w92Var5 = null;
                                G = G;
                                wc2Var2 = wc2Var2;
                                while (w92Var5 != null) {
                                    if ((w92Var5.d & 262144) != 0) {
                                        i2++;
                                        wc2Var2 = wc2Var2;
                                        if (i2 == 1) {
                                            G = w92Var5;
                                        } else {
                                            if (wc2Var2 == 0) {
                                                wc2Var2 = new wc2(new w92[16]);
                                            }
                                            if (G != 0) {
                                                wc2Var2.b(G);
                                                G = 0;
                                            }
                                            wc2Var2.b(w92Var5);
                                        }
                                    }
                                    w92Var5 = w92Var5.g;
                                    G = G;
                                    wc2Var2 = wc2Var2;
                                }
                                if (i2 == 1) {
                                }
                            }
                            G = jg0.g(wc2Var2);
                        }
                    }
                }
            }
            jg0.e(wc2Var, w92Var3);
        }
    }

    public static String z(String str, Object... objArr) {
        int length;
        int iIndexOf;
        StringBuilder sb = new StringBuilder(str.length() + (objArr.length * 16));
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i >= length || (iIndexOf = str.indexOf("%s", i2)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i2, iIndexOf);
            sb.append(A(objArr[i]));
            i2 = iIndexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i2, str.length());
        if (i < length) {
            String str2 = " [";
            while (i < objArr.length) {
                sb.append(str2);
                sb.append(A(objArr[i]));
                i++;
                str2 = ", ";
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public abstract boolean s(char c2);
}
