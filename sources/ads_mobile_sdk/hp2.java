package ads_mobile_sdk;

import defpackage.a74;
import defpackage.dn4;
import defpackage.gs4;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hp2 extends ro0 {
    private static final hp2 DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 1;
    private int bitField0_;
    private boolean isInstallReferrerReported_;

    static {
        hp2 hp2Var = new hp2();
        DEFAULT_INSTANCE = hp2Var;
        ro0.a(hp2.class, hp2Var);
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"bitField0_", "isInstallReferrerReported_"});
        }
        if (iD == 3) {
            return new hp2();
        }
        if (iD == 4) {
            return new dn4(DEFAULT_INSTANCE);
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
        synchronized (hp2.class) {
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

    public static hp2 o() {
        return DEFAULT_INSTANCE;
    }

    public final boolean p() {
        return this.isInstallReferrerReported_;
    }

    public static hp2 a(InputStream inputStream) {
        return (hp2) ro0.a(ro0.a(DEFAULT_INSTANCE, ds.a(inputStream), oh0.a()));
    }
}
