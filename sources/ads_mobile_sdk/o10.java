package ads_mobile_sdk;

import defpackage.a74;
import defpackage.gs4;
import defpackage.rr4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class o10 extends ro0 {
    private static final o10 DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 1;
    public static final int d = 2;
    private int bitField0_;
    private byte memoizedIsInitialized = 2;
    private go name_;
    private go value_;

    static {
        o10 o10Var = new o10();
        DEFAULT_INSTANCE = o10Var;
        ro0.a(o10.class, o10Var);
    }

    public o10() {
        eo eoVar = go.b;
        this.name_ = eoVar;
        this.value_ = eoVar;
    }

    public static rr4 o() {
        return (rr4) DEFAULT_INSTANCE.e();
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
                return new fe2(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᔊ\u0000\u0002ည\u0001", new Object[]{"bitField0_", "name_", "value_"});
            case 3:
                return new o10();
            case 4:
                return new rr4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                gs4 gs4Var = PARSER;
                if (gs4Var != null) {
                    return gs4Var;
                }
                synchronized (o10.class) {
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
