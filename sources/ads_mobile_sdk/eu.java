package ads_mobile_sdk;

import defpackage.a74;
import defpackage.cl4;
import defpackage.gs4;
import defpackage.p14;
import defpackage.tp4;
import defpackage.yo4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class eu extends ro0 {
    private static final eu DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    private static final tp4 allowedApis_converter_ = new p14(5);
    public static final int c = 1;
    private int allowedApisMemoizedSerializedSize;
    private yo4 allowedApis_ = ro0.f();

    static {
        eu euVar = new eu();
        DEFAULT_INSTANCE = euVar;
        ro0.a(eu.class, euVar);
    }

    public static eu r() {
        return DEFAULT_INSTANCE;
    }

    public static cl4 s() {
        return (cl4) DEFAULT_INSTANCE.e();
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001,", new Object[]{"allowedApis_"});
        }
        if (iD == 3) {
            return new eu();
        }
        if (iD == 4) {
            return new cl4(DEFAULT_INSTANCE);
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
        synchronized (eu.class) {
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

    public final int o() {
        return ((g41) this.allowedApis_).size();
    }

    public final l41 p() {
        return new l41(this.allowedApis_, allowedApis_converter_);
    }

    public final yo4 q() {
        return this.allowedApis_;
    }

    public static eu a(byte[] bArr) {
        return (eu) ro0.a(ro0.a(DEFAULT_INSTANCE, bArr, bArr.length, oh0.a()));
    }
}
