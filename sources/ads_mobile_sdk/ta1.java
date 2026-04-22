package ads_mobile_sdk;

import defpackage.bn4;
import defpackage.dk4;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ta1 extends ru2 {
    public static volatile Long f;
    public static final Object g = new Object();

    public ta1(dk4 dk4Var, bn4 bn4Var, n33 n33Var) {
        super("RY13fq/L2fcPEqwo60PHfMduvXyConM1f4VrnErYXXSJmUFC0aZDeW3/wScND9lp", "dmoazfL2Rd82bt5xNIxjf+GFLZM6Ztba4wXvFsqrHnw=", dk4Var, bn4Var, n33Var.a(zg0.EVENT_ID_JAILBREAK_SIGNALS_TASK));
    }

    @Override // ads_mobile_sdk.ru2
    public final void a(Method method, dk4 dk4Var) {
        if (f == null) {
            synchronized (g) {
                try {
                    if (f == null) {
                        Long l = (Long) method.invoke("", null);
                        l.getClass();
                        f = l;
                    }
                } finally {
                }
            }
        }
        synchronized (dk4Var) {
            try {
                if (f != null) {
                    long jLongValue = f.longValue();
                    dk4Var.b();
                    ib ibVar = (ib) dk4Var.b;
                    ibVar.bitField0_ |= 1048576;
                    ibVar.jbkSignal_ = jLongValue;
                }
            } finally {
            }
        }
    }
}
