package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ky0 {
    public static volatile ky0 a;
    public static final ky0 b;

    static {
        ky0 ky0Var = new ky0();
        Map map = Collections.EMPTY_MAP;
        b = ky0Var;
    }

    public static ky0 a() {
        ky0 ky0Var;
        ky0 ky0Var2 = a;
        if (ky0Var2 != null) {
            return ky0Var2;
        }
        synchronized (ky0.class) {
            try {
                ky0Var = a;
                if (ky0Var == null) {
                    Class cls = hy0.a;
                    ky0 ky0Var3 = null;
                    if (cls != null) {
                        try {
                            ky0Var3 = (ky0) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    ky0Var = ky0Var3 != null ? ky0Var3 : b;
                    a = ky0Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ky0Var;
    }
}
