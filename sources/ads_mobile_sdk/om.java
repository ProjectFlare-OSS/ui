package ads_mobile_sdk;

import defpackage.a74;
import defpackage.gs4;
import defpackage.jr4;
import defpackage.zr4;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class om extends ro0 {
    private static final om DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    public static final int g = 5;
    private int bitField0_;
    private boolean shouldCollectSignalsOnFullApp_;
    private boolean shouldGatherSignals_;
    private xe1 serverParameters_ = xe1.a();
    private String adapterClassName_ = "";
    private String platform_ = "";

    static {
        om omVar = new om();
        DEFAULT_INSTANCE = omVar;
        ro0.a(om.class, omVar);
    }

    public static jr4 r() {
        return (jr4) DEFAULT_INSTANCE.e();
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0001\u0000\u0000\u0001ለ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ለ\u0003\u00052", new Object[]{"bitField0_", "adapterClassName_", "shouldGatherSignals_", "shouldCollectSignalsOnFullApp_", "platform_", "serverParameters_", zr4.a});
        }
        if (iD == 3) {
            return new om();
        }
        if (iD == 4) {
            return new jr4(DEFAULT_INSTANCE);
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
        synchronized (om.class) {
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

    public final Map p() {
        return Collections.unmodifiableMap(this.serverParameters_);
    }

    public static om o() {
        return DEFAULT_INSTANCE;
    }

    public final boolean q() {
        return this.shouldCollectSignalsOnFullApp_;
    }
}
