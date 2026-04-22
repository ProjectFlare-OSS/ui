package ads_mobile_sdk;

import defpackage.a74;
import defpackage.ao4;
import defpackage.gs4;
import defpackage.yo4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ip extends ro0 {
    private static final ip DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 1;
    public static final int d = 3;
    private yo4 variationId_ = ro0.f();
    private yo4 triggerVariationId_ = ro0.f();

    static {
        ip ipVar = new ip();
        DEFAULT_INSTANCE = ipVar;
        ro0.a(ip.class, ipVar);
    }

    public static ao4 o() {
        return (ao4) DEFAULT_INSTANCE.e();
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0004\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0002\u0000\u0001\u0016\u0003\u0016", new Object[]{"variationId_", "triggerVariationId_"});
        }
        if (iD == 3) {
            return new ip();
        }
        if (iD == 4) {
            return new ao4(DEFAULT_INSTANCE);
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
        synchronized (ip.class) {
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

    public static ip a(byte[] bArr) {
        return (ip) ro0.a(ro0.a(DEFAULT_INSTANCE, bArr, bArr.length, oh0.a()));
    }
}
