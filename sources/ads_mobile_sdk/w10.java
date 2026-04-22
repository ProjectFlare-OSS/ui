package ads_mobile_sdk;

import defpackage.a74;
import defpackage.gs4;
import defpackage.iq4;
import defpackage.sr4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w10 extends ro0 {
    private static final w10 DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    public static final int g = 5;
    public static final int h = 6;
    private int bitField0_;
    private go body_;
    private go bodydigest_;
    private int bodylength_;
    private v10 firstline_;
    private go remoteIp_;
    private byte memoizedIsInitialized = 2;
    private sr4 headers_ = ro0.h();

    static {
        w10 w10Var = new w10();
        DEFAULT_INSTANCE = w10Var;
        ro0.a(w10.class, w10Var);
    }

    public w10() {
        eo eoVar = go.b;
        this.body_ = eoVar;
        this.bodydigest_ = eoVar;
        this.remoteIp_ = eoVar;
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i, ro0 ro0Var) {
        gs4 qo0Var;
        switch (a74.d(i)) {
            case 0:
                return Byte.valueOf(this.memoizedIsInitialized);
            case 1:
                this.memoizedIsInitialized = (byte) (ro0Var == null ? 0 : 1);
                return null;
            case 2:
                return new fe2(DEFAULT_INSTANCE, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0001\u0001ဉ\u0000\u0002Л\u0003ည\u0001\u0004ည\u0002\u0005င\u0003\u0006ည\u0004", new Object[]{"bitField0_", "firstline_", "headers_", o10.class, "body_", "bodydigest_", "bodylength_", "remoteIp_"});
            case 3:
                return new w10();
            case 4:
                return new iq4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                gs4 gs4Var = PARSER;
                if (gs4Var != null) {
                    return gs4Var;
                }
                synchronized (w10.class) {
                    try {
                        qo0Var = PARSER;
                        if (qo0Var == null) {
                            qo0Var = new qo0(DEFAULT_INSTANCE);
                            PARSER = qo0Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return qo0Var;
            default:
                throw null;
        }
    }
}
