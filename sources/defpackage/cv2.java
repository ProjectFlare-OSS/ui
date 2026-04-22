package defpackage;

import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cv2 {
    public final String a;
    public final Object b;
    public volatile Object c;

    public cv2(Class cls) {
        this.b = new zy();
        this.a = cls.getName();
    }

    public Logger a() {
        Logger logger = (Logger) this.c;
        if (logger != null) {
            return logger;
        }
        synchronized (((zy) this.b)) {
            try {
                Logger logger2 = (Logger) this.c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.a);
                this.c = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public cv2(String str, vm2 vm2Var, q81 q81Var, kf0 kf0Var) {
        this.a = str;
        this.b = new Object();
    }
}
