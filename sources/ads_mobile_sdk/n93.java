package ads_mobile_sdk;

import android.content.Context;
import android.os.Bundle;
import dalvik.system.DexClassLoader;
import defpackage.ls4;
import defpackage.qx4;
import defpackage.rj2;
import java.io.File;
import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n93 {
    public static final HashMap h = new HashMap();
    public final Context a;
    public final ls4 b;
    public final qx4 c;
    public final j93 d;
    public final boolean e;
    public sd1 f;
    public final Object g = new Object();

    public n93(Context context, ls4 ls4Var, qx4 qx4Var, j93 j93Var, boolean z) {
        this.a = context;
        this.b = ls4Var;
        this.c = qx4Var;
        this.d = j93Var;
        this.e = z;
    }

    public final sd1 a(p82 p82Var) throws l93 {
        Class<?> clsLoadClass;
        synchronized (this) {
            try {
                c92 c92Var = p82Var.a;
                if (c92Var == null) {
                    throw new l93("mc", 4010);
                }
                String strR = c92Var.r();
                HashMap map = h;
                clsLoadClass = (Class) map.get(strR);
                if (clsLoadClass == null) {
                    try {
                        j93 j93Var = this.d;
                        File file = p82Var.b;
                        j93Var.getClass();
                        if (!j93.a(file)) {
                            throw new l93("VM did not pass signature verification", 2026);
                        }
                        try {
                            File file2 = p82Var.c;
                            if (!file2.exists()) {
                                file2.mkdirs();
                            }
                            clsLoadClass = new DexClassLoader(p82Var.b.getAbsolutePath(), file2.getAbsolutePath(), null, this.a.getClassLoader()).loadClass("com.google.ccc.abuse.droidguard.DroidGuard");
                            map.put(strR, clsLoadClass);
                        } catch (ClassNotFoundException e) {
                            e = e;
                            throw new l93(2008, e);
                        } catch (IllegalArgumentException e2) {
                            e = e2;
                            throw new l93(2008, e);
                        } catch (SecurityException e3) {
                            e = e3;
                            throw new l93(2008, e);
                        }
                    } catch (GeneralSecurityException e4) {
                        throw new l93(2026, e4);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            sd1 sd1Var = new sd1(clsLoadClass.getDeclaredConstructor(Context.class, String.class, byte[].class, Object.class, Bundle.class, Integer.TYPE).newInstance(this.a, "msa-r", p82Var.a(), null, new Bundle(), 2), this.b, this.c, this.e);
            if (!sd1Var.c()) {
                throw new l93("init failed", 4000);
            }
            int iB = sd1Var.b();
            if (iB == 0) {
                return sd1Var;
            }
            throw new l93(rj2.c(iB, "ci: "), 4001);
        } catch (Exception e5) {
            throw new l93(2004, e5);
        }
    }

    public final sd1 a() {
        sd1 sd1Var;
        synchronized (this.g) {
            sd1Var = this.f;
        }
        return sd1Var;
    }

    public final void a(sd1 sd1Var) {
        synchronized (this.g) {
            sd1 sd1Var2 = this.f;
            if (sd1Var2 != null) {
                try {
                    sd1Var2.a();
                } catch (l93 e) {
                    this.c.a(e.a, -1L, e);
                }
                this.f = sd1Var;
            } else {
                this.f = sd1Var;
            }
        }
    }
}
