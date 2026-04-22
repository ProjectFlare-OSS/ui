package ads_mobile_sdk;

import defpackage.a74;
import defpackage.gs4;
import defpackage.pi4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bd1 extends ro0 {
    private static final bd1 DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    private int bitField0_;
    private go hmacKey_;
    private int hmacSignatureLength_;
    private byte memoizedIsInitialized = 2;
    private go symmetricKey_;
    private int type_;

    static {
        bd1 bd1Var = new bd1();
        DEFAULT_INSTANCE = bd1Var;
        ro0.a(bd1.class, bd1Var);
    }

    public bd1() {
        eo eoVar = go.b;
        this.symmetricKey_ = eoVar;
        this.hmacKey_ = eoVar;
    }

    public static pi4 o() {
        return (pi4) DEFAULT_INSTANCE.e();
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
                return new fe2(DEFAULT_INSTANCE, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0003\u0001ᴌ\u0000\u0002ᔊ\u0001\u0003ᔊ\u0002\u0004င\u0003", new Object[]{"bitField0_", "type_", yc1.a, "symmetricKey_", "hmacKey_", "hmacSignatureLength_"});
            case 3:
                return new bd1();
            case 4:
                return new pi4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                gs4 gs4Var = PARSER;
                if (gs4Var != null) {
                    return gs4Var;
                }
                synchronized (bd1.class) {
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
