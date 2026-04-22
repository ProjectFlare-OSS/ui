package ads_mobile_sdk;

import defpackage.a74;
import defpackage.gs4;
import defpackage.sr4;
import defpackage.tr4;
import defpackage.yo4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class o5 extends ro0 {
    private static final o5 DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 8;
    public static final int d = 21;
    public static final int e = 22;
    public static final int f = 23;
    public static final int g = 24;
    public static final int h = 25;
    public static final int i = 40;
    public static final int j = 41;
    public static final int k = 60;
    public static final int l = 61;
    public static final int m = 62;
    public static final int n = 63;
    public static final int o = 64;
    public static final int p = 65;
    public static final int q = 66;
    private long apiLevel_;
    private long appVersionCode_;
    private int bitField0_;
    private int deviceType_;
    private int hostType_;
    private int osType_;
    private long requestedAdshieldVersion_;
    private long samplingDenominator_;
    private int experimentIdsMemoizedSerializedSize = -1;
    private sr4 logEvents_ = ro0.h();
    private String model_ = "";
    private String locale_ = "";
    private String country_ = "";
    private String appId_ = "";
    private String hostVersion_ = "";
    private String adshieldVersion_ = "";
    private yo4 experimentIds_ = ro0.f();

    static {
        o5 o5Var = new o5();
        DEFAULT_INSTANCE = o5Var;
        ro0.a(o5.class, o5Var);
    }

    public static tr4 o() {
        return (tr4) DEFAULT_INSTANCE.e();
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i2, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i2);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0004\u000f\u0000\u0001\bB\u000f\u0000\u0002\u0000\b\u001b\u0015ဂ\u0000\u0016ဈ\u0001\u0017ဈ\u0002\u0018ဈ\u0003\u0019᠌\u0004(ဈ\u0005)ဂ\u0006<ဈ\u0007=ဈ\b>ဂ\t?ဂ\n@'Aဌ\u000bBဌ\f", new Object[]{"bitField0_", "logEvents_", ud1.class, "apiLevel_", "model_", "locale_", "country_", "deviceType_", ne0.a, "appId_", "appVersionCode_", "hostVersion_", "adshieldVersion_", "samplingDenominator_", "requestedAdshieldVersion_", "experimentIds_", "hostType_", "osType_"});
        }
        if (iD == 3) {
            return new o5();
        }
        if (iD == 4) {
            return new tr4(DEFAULT_INSTANCE);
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
        synchronized (o5.class) {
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
