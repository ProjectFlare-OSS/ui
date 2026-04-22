package ads_mobile_sdk;

import defpackage.a74;
import defpackage.gs4;
import defpackage.p14;
import defpackage.pq4;
import defpackage.tp4;
import defpackage.yo4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qn extends ro0 {
    private static final qn DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 5;
    public static final int d = 4;
    private static final tp4 dEPRECATEDAdapterBehavior_converter_ = new p14(6);
    public static final int e = 2;
    public static final int f = 3;
    public static final int g = 6;
    public static final int h = 7;
    public static final int i = 8;
    public static final int j = 9;
    public static final int k = 10;
    private int adapterBehaviorBitmap_;
    private pn adapterVersion_;
    private int bitField0_;
    private int dEPRECATEDAdapterBehaviorMemoizedSerializedSize;
    private nn error_;
    private boolean isPublisherCreated_;
    private long latencyMs_;
    private pn sdkVersion_;
    private String adapterClassName_ = "";
    private String buyerGeneratedRequestData_ = "";
    private yo4 dEPRECATEDAdapterBehavior_ = ro0.f();

    static {
        qn qnVar = new qn();
        DEFAULT_INSTANCE = qnVar;
        ro0.a(qn.class, qnVar);
    }

    public static pq4 o() {
        return (pq4) DEFAULT_INSTANCE.e();
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i2, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i2);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0001\t\u0000\u0001\u0002\n\t\u0000\u0001\u0000\u0002ဉ\u0002\u0003ဉ\u0003\u0004ဈ\u0001\u0005ဈ\u0000\u0006ဇ\u0004\u0007ဉ\u0005\bဂ\u0006\tࠬ\nဋ\u0007", new Object[]{"bitField0_", "sdkVersion_", "adapterVersion_", "buyerGeneratedRequestData_", "adapterClassName_", "isPublisherCreated_", "error_", "latencyMs_", "dEPRECATEDAdapterBehavior_", jn.a, "adapterBehaviorBitmap_"});
        }
        if (iD == 3) {
            return new qn();
        }
        if (iD == 4) {
            return new pq4(DEFAULT_INSTANCE);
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
        synchronized (qn.class) {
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
