package ads_mobile_sdk;

import defpackage.a74;
import defpackage.gs4;
import defpackage.iq4;
import defpackage.sr4;
import defpackage.yo4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rq extends ro0 {
    private static final rq DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 13;
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 3;
    public static final int g = 10;
    public static final int h = 7;
    public static final int i = 4;
    public static final int j = 5;
    public static final int k = 9;
    public static final int l = 15;
    private int bitField0_;
    private long configTimeUsec_;
    private vq deviceProperties_;
    private jh0 externalClientExperimentIds_;
    private tq versionInfo_;
    private int experimentIdMemoizedSerializedSize = -1;
    private int triggerExperimentIdMemoizedSerializedSize = -1;
    private go gzipCompressed_ = go.b;
    private yo4 experimentId_ = ro0.f();
    private yo4 triggerExperimentId_ = ro0.f();
    private sr4 serverToken_ = ro0.h();
    private String overrideZwiebackNid_ = "";
    private sr4 downloadedBlob_ = ro0.h();

    static {
        rq rqVar = new rq();
        DEFAULT_INSTANCE = rqVar;
        ro0.a(rq.class, rqVar);
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i2, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i2);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0001\n\u0000\u0001\u0001\u000f\n\u0000\u0004\u0000\u0001'\u0002ဂ\u0001\u0003'\u0004\u001b\u0005ဉ\u0003\u0007ဈ\u0002\tဉ\u0004\n\u001a\rည\u0000\u000fဉ\u0005", new Object[]{"bitField0_", "experimentId_", "configTimeUsec_", "triggerExperimentId_", "downloadedBlob_", dq.class, "versionInfo_", "overrideZwiebackNid_", "deviceProperties_", "serverToken_", "gzipCompressed_", "externalClientExperimentIds_"});
        }
        if (iD == 3) {
            return new rq();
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
        synchronized (rq.class) {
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

    public static rq a(byte[] bArr, oh0 oh0Var) {
        return (rq) ro0.a(ro0.a(DEFAULT_INSTANCE, bArr, bArr.length, oh0Var));
    }
}
