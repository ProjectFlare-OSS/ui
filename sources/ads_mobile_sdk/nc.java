package ads_mobile_sdk;

import defpackage.a74;
import defpackage.gs4;
import defpackage.jq4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nc extends ro0 {
    private static final nc DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 1;
    public static final int d = 2;
    private int eventType_;
    private long timestampMs_;

    static {
        nc ncVar = new nc();
        DEFAULT_INSTANCE = ncVar;
        ro0.a(nc.class, ncVar);
    }

    public static jq4 o() {
        return (jq4) DEFAULT_INSTANCE.e();
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u0002", new Object[]{"eventType_", "timestampMs_"});
        }
        if (iD == 3) {
            return new nc();
        }
        if (iD == 4) {
            return new jq4(DEFAULT_INSTANCE);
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
        synchronized (nc.class) {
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
}
