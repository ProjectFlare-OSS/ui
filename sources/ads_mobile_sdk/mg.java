package ads_mobile_sdk;

import defpackage.a74;
import defpackage.an4;
import defpackage.gs4;
import defpackage.im4;
import defpackage.kp4;
import defpackage.mq4;
import defpackage.ql4;
import defpackage.so4;
import defpackage.vq4;
import defpackage.wn4;
import defpackage.zp4;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mg extends ro0 {
    private static final mg DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 13;
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 3;
    public static final int g = 4;
    public static final int h = 5;
    public static final int i = 6;
    public static final int j = 7;
    public static final int k = 8;
    public static final int l = 9;
    public static final int m = 10;
    public static final int n = 11;
    public static final int o = 12;
    private int appSettingsVersion_;
    private int bitField0_;
    private long lastUpdateTimeMs_;
    private long serverCacheTtlSecs_;
    private int loggingOnlyExperimentIdsMemoizedSerializedSize = -1;
    private xe1 adUnitAndFormatToMediationConfigs_ = xe1.a();
    private xe1 adUnitAndFormatToRequestSignals_ = xe1.a();
    private xe1 adapterInitializationConfigs_ = xe1.a();
    private xe1 adUnitPatterns_ = xe1.a();
    private xe1 signalAdapterConfigs_ = xe1.a();
    private xe1 admobSignalAdapterConfigs_ = xe1.a();
    private xe1 adManagerSignalAdapterConfigs_ = xe1.a();
    private String appSettingsJson_ = "";
    private vq4 loggingOnlyExperimentIds_ = ro0.g();
    private String commonSettingsJson_ = "";

    static {
        mg mgVar = new mg();
        DEFAULT_INSTANCE = mgVar;
        ro0.a(mg.class, mgVar);
    }

    public static zp4 A() {
        return (zp4) DEFAULT_INSTANCE.e();
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i2, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i2);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0004\r\u0000\u0001\u0001\r\r\u0007\u0001\u0000\u0001ለ\u0001\u0002ဂ\u0002\u0003ဂ\u0003\u0004%\u00052\u0006ለ\u0004\u00072\b2\t2\n2\u000b2\f2\rင\u0000", new Object[]{"bitField0_", "appSettingsJson_", "lastUpdateTimeMs_", "serverCacheTtlSecs_", "loggingOnlyExperimentIds_", "adUnitAndFormatToMediationConfigs_", im4.a, "commonSettingsJson_", "adUnitAndFormatToRequestSignals_", an4.a, "adapterInitializationConfigs_", so4.a, "adUnitPatterns_", wn4.a, "signalAdapterConfigs_", mq4.a, "admobSignalAdapterConfigs_", kp4.a, "adManagerSignalAdapterConfigs_", ql4.a, "appSettingsVersion_"});
        }
        if (iD == 3) {
            return new mg();
        }
        if (iD == 4) {
            return new zp4(DEFAULT_INSTANCE);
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
        synchronized (mg.class) {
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
        return Collections.unmodifiableMap(this.adManagerSignalAdapterConfigs_);
    }

    public final Map p() {
        return Collections.unmodifiableMap(this.adUnitAndFormatToMediationConfigs_);
    }

    public final Map q() {
        return Collections.unmodifiableMap(this.adUnitAndFormatToRequestSignals_);
    }

    public final Map r() {
        return Collections.unmodifiableMap(this.adUnitPatterns_);
    }

    public final Map s() {
        return Collections.unmodifiableMap(this.adapterInitializationConfigs_);
    }

    public final Map t() {
        return Collections.unmodifiableMap(this.admobSignalAdapterConfigs_);
    }

    public static mg x() {
        return DEFAULT_INSTANCE;
    }

    public final String u() {
        return this.appSettingsJson_;
    }

    public final int v() {
        return this.appSettingsVersion_;
    }

    public final String w() {
        return this.commonSettingsJson_;
    }

    public final long y() {
        return this.lastUpdateTimeMs_;
    }

    public final long z() {
        return this.serverCacheTtlSecs_;
    }

    public static mg a(InputStream inputStream) {
        return (mg) ro0.a(ro0.a(DEFAULT_INSTANCE, ds.a(inputStream), oh0.a()));
    }
}
