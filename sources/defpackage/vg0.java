package defpackage;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.Method;
import org.chromium.net.ApiVersion;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vg0 {
    public static final nb1 a = nb1.b;
    public static final Object b = new Object();
    public static qs0 c = null;
    public static String d = "0";

    public static ey5 a(Context context) {
        qs0 qs0Var;
        n95.k(context, "Context must not be null");
        hx3 hx3Var = new hx3();
        ey5 ey5Var = hx3Var.a;
        synchronized (b) {
            qs0Var = c;
        }
        if (qs0Var != null) {
            hx3Var.a(null);
            return ey5Var;
        }
        new Thread(new q85(15, context, hx3Var)).start();
        return ey5Var;
    }

    public static void b(Context context) {
        qs0 qs0Var;
        Object obj = b;
        synchronized (obj) {
            try {
                synchronized (obj) {
                    qs0Var = c;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (qs0Var != null) {
            return;
        }
        n95.k(context, "Context must not be null");
        ClassLoader classLoader = vg0.class.getClassLoader();
        n95.j(classLoader);
        try {
            classLoader.loadClass("org.chromium.net.CronetEngine");
            int apiLevel = ApiVersion.getApiLevel();
            nb1 nb1Var = a;
            nb1Var.getClass();
            nb1.c(context);
            try {
                qs0 qs0VarC = qs0.c(context, qs0.b, "com.google.android.gms.cronet_dynamite");
                try {
                    Class<?> clsLoadClass = qs0VarC.a.getClassLoader().loadClass("org.chromium.net.impl.ImplVersion");
                    if (clsLoadClass.getClassLoader() == vg0.class.getClassLoader()) {
                        Log.e("vg0", "ImplVersion class is missing from Cronet module.");
                        throw new rb1();
                    }
                    Method method = clsLoadClass.getMethod("getApiLevel", null);
                    Method method2 = clsLoadClass.getMethod("getCronetVersion", null);
                    Integer num = (Integer) method.invoke(null, null);
                    n95.j(num);
                    int iIntValue = num.intValue();
                    String str = (String) method2.invoke(null, null);
                    n95.j(str);
                    d = str;
                    if (apiLevel <= iIntValue) {
                        c = qs0VarC;
                        return;
                    }
                    if (nb1Var.a(2, context, "cr") == null) {
                        Log.e("vg0", "Unable to fetch error resolution intent");
                        throw new rb1();
                    }
                    String str2 = d;
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 174);
                    sb.append("Google Play Services update is required. The API Level of the client is ");
                    sb.append(apiLevel);
                    sb.append(". The API Level of the implementation is ");
                    sb.append(iIntValue);
                    sb.append(". The Cronet implementation version is ");
                    sb.append(str2);
                    throw new sb1(sb.toString());
                } catch (Exception e) {
                    Log.e("vg0", "Unable to read Cronet version from the Cronet module ", e);
                    throw ((rb1) new rb1().initCause(e));
                }
            } catch (ms0 e2) {
                Log.e("vg0", "Unable to load Cronet module", e2);
                throw ((rb1) new rb1().initCause(e2));
            }
        } catch (ClassNotFoundException e3) {
            Log.e("vg0", "Cronet API is not available. Have you included all required dependencies?");
            throw ((rb1) new rb1().initCause(e3));
        }
    }
}
