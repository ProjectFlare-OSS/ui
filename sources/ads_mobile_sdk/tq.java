package ads_mobile_sdk;

import defpackage.a74;
import defpackage.gs4;
import defpackage.iq4;
import defpackage.sr4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tq extends ro0 {
    private static final tq DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 5;
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 3;
    public static final int g = 8;
    public static final int h = 4;
    public static final int i = 10;
    public static final int j = 9;
    private int bitField0_;
    private s83 compatInfo_;
    private String appName_ = "";
    private String version_ = "";
    private sr4 blob_ = ro0.h();
    private sr4 blobSet_ = ro0.h();
    private sr4 pluginSets_ = ro0.h();
    private int velourSdkInt_ = -1;
    private String debugOnlyVersion_ = "";

    static {
        tq tqVar = new tq();
        DEFAULT_INSTANCE = tqVar;
        ro0.a(tq.class, tqVar);
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i2, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i2);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0001\b\u0000\u0001\u0001\n\b\u0000\u0003\u0000\u0001ဈ\u0001\u0002\u001b\u0003\u001b\u0004င\u0002\u0005ဈ\u0000\b\u001b\tဈ\u0004\nဉ\u0003", new Object[]{"bitField0_", "version_", "blob_", dq.class, "blobSet_", lq.class, "velourSdkInt_", "appName_", "pluginSets_", br.class, "debugOnlyVersion_", "compatInfo_"});
        }
        if (iD == 3) {
            return new tq();
        }
        if (iD == 4) {
            return new iq4(DEFAULT_INSTANCE);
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
        synchronized (tq.class) {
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
