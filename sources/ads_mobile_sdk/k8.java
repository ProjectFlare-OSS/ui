package ads_mobile_sdk;

import defpackage.a74;
import defpackage.ep4;
import defpackage.gs4;
import defpackage.sr4;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k8 extends ro0 {
    private static final k8 DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 1;
    private sr4 initializationData_ = ro0.h();

    static {
        k8 k8Var = new k8();
        DEFAULT_INSTANCE = k8Var;
        ro0.a(k8.class, k8Var);
    }

    public static ep4 q() {
        return (ep4) DEFAULT_INSTANCE.e();
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"initializationData_", n8.class});
        }
        if (iD == 3) {
            return new k8();
        }
        if (iD == 4) {
            return new ep4(DEFAULT_INSTANCE);
        }
        if (iD == 5) {
            return DEFAULT_INSTANCE;
        }
        if (iD != 6) {
            throw null;
        }
        gs4 gs4Var = PARSER;
        if (gs4Var != null) {
            return gs4Var;
        }
        synchronized (k8.class) {
            try {
                qo0Var = PARSER;
                if (qo0Var == null) {
                    qo0Var = new qo0(DEFAULT_INSTANCE);
                    PARSER = qo0Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return qo0Var;
    }

    public static k8 o() {
        return DEFAULT_INSTANCE;
    }

    public final List p() {
        return this.initializationData_;
    }
}
