package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ly0 {
    public static volatile ly0 a;
    public static final ly0 b;

    static {
        ly0 ly0Var = new ly0();
        Map map = Collections.EMPTY_MAP;
        b = ly0Var;
    }

    public static ly0 a() {
        ly0 ly0Var;
        qy2 qy2Var = qy2.c;
        ly0 ly0Var2 = a;
        if (ly0Var2 != null) {
            return ly0Var2;
        }
        synchronized (ly0.class) {
            try {
                ly0Var = a;
                if (ly0Var == null) {
                    Class cls = iy0.a;
                    ly0 ly0Var3 = null;
                    if (cls != null) {
                        try {
                            ly0Var3 = (ly0) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    ly0Var = ly0Var3 != null ? ly0Var3 : b;
                    a = ly0Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ly0Var;
    }
}
