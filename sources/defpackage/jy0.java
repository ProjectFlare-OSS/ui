package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jy0 {
    public static volatile jy0 a;
    public static final jy0 b;

    static {
        jy0 jy0Var = new jy0();
        Map map = Collections.EMPTY_MAP;
        b = jy0Var;
    }

    public static jy0 a() {
        jy0 jy0Var;
        ny2 ny2Var = ny2.c;
        jy0 jy0Var2 = a;
        if (jy0Var2 != null) {
            return jy0Var2;
        }
        synchronized (jy0.class) {
            try {
                jy0Var = a;
                if (jy0Var == null) {
                    Class cls = gy0.a;
                    jy0 jy0Var3 = null;
                    if (cls != null) {
                        try {
                            jy0Var3 = (jy0) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    jy0Var = jy0Var3 != null ? jy0Var3 : b;
                    a = jy0Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jy0Var;
    }
}
