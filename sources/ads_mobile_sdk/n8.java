package ads_mobile_sdk;

import defpackage.a74;
import defpackage.br4;
import defpackage.gq4;
import defpackage.gs4;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n8 extends ro0 {
    private static final n8 DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 1;
    public static final int d = 2;
    private int bitField0_;
    private xe1 extras_ = xe1.a();
    private String format_ = "";

    static {
        n8 n8Var = new n8();
        DEFAULT_INSTANCE = n8Var;
        ro0.a(n8.class, n8Var);
    }

    public static gq4 q() {
        return (gq4) DEFAULT_INSTANCE.e();
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0001\u0000\u0000\u0001ለ\u0000\u00022", new Object[]{"bitField0_", "format_", "extras_", br4.a});
        }
        if (iD == 3) {
            return new n8();
        }
        if (iD == 4) {
            return new gq4(DEFAULT_INSTANCE);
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
        synchronized (n8.class) {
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

    public final Map o() {
        return Collections.unmodifiableMap(this.extras_);
    }

    public final String p() {
        return this.format_;
    }
}
