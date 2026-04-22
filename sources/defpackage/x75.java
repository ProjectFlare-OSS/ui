package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x75 implements q95 {
    public static final Object d = new Object();
    public static final cv2 e = new cv2(v95.class);
    public static final boolean f;
    public static final jg0 g;
    public volatile Object a;
    public volatile r75 b;
    public volatile w75 c;

    static {
        boolean z;
        jg0 u75Var;
        Throwable th;
        Throwable th2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        f = z;
        String property = System.getProperty("java.runtime.name", "");
        Throwable th3 = null;
        if (property == null || property.contains("Android")) {
            try {
                u75Var = new v75();
            } catch (Error | Exception e2) {
                try {
                    u75Var = new t75();
                } catch (Error | Exception e3) {
                    th3 = e3;
                    u75Var = new u75();
                }
                th = th3;
                th2 = e2;
            }
        } else {
            try {
                u75Var = new t75();
            } catch (NoClassDefFoundError unused2) {
                u75Var = new u75();
            }
        }
        th = null;
        th2 = null;
        g = u75Var;
        if (th != null) {
            cv2 cv2Var = e;
            Logger loggerA = cv2Var.a();
            Level level = Level.SEVERE;
            loggerA.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            cv2Var.a().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void c(w75 w75Var) {
        w75Var.a = null;
        while (true) {
            w75 w75Var2 = this.c;
            if (w75Var2 != w75.c) {
                w75 w75Var3 = null;
                while (w75Var2 != null) {
                    w75 w75Var4 = w75Var2.b;
                    if (w75Var2.a != null) {
                        w75Var3 = w75Var2;
                    } else if (w75Var3 != null) {
                        w75Var3.b = w75Var4;
                        if (w75Var3.a == null) {
                            break;
                        }
                    } else if (!g.L(this, w75Var2, w75Var4)) {
                        break;
                    }
                    w75Var2 = w75Var4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
