package ads_mobile_sdk;

import defpackage.a74;
import defpackage.fi4;
import defpackage.gs4;
import defpackage.sr4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p30 extends ro0 {
    public static final int A = 25;
    public static final int B = 26;
    public static final int C = 27;
    public static final int D = 28;
    private static final p30 DEFAULT_INSTANCE;
    public static final int E = 29;
    public static final int F = 30;
    public static final int G = 31;
    public static final int H = 32;
    public static final int I = 33;
    public static final int J = 34;
    public static final int K = 35;
    public static final int L = 36;
    public static final int M = 37;
    private static volatile gs4 PARSER = null;
    public static final int c = 10;
    public static final int d = 11;
    public static final int e = 1;
    public static final int f = 2;
    public static final int g = 3;
    public static final int h = 12;
    public static final int i = 4;
    public static final int j = 16;
    public static final int k = 13;
    public static final int l = 14;
    public static final int m = 5;
    public static final int n = 6;
    public static final int o = 7;
    public static final int p = 8;
    public static final int q = 9;
    public static final int r = 15;
    public static final int s = 17;
    public static final int t = 18;
    public static final int u = 19;
    public static final int v = 20;
    public static final int w = 21;
    public static final int x = 22;
    public static final int y = 23;
    public static final int z = 24;
    private int bitField0_;
    private y20 clientProperties_;
    private boolean complete_;
    private c10 creativeProperties_;
    private boolean didProceed_;
    private g10 downloadItemInfo_;
    private int downloadVerdict_;
    private c20 hashRealTimeExperimentDetails_;
    private i20 permissionPromptInfo_;
    private x00 population_;
    private q20 renderedAd_;
    private boolean repeatVisit_;
    private boolean showDownloadInFolder_;
    private int type_;
    private g30 urlRealTimeAndHashRealTimeDiscrepancyInfo_;
    private int urlRequestDestination_;
    private k30 userInfo_;
    private o30 warningShownInfo_;
    private long warningShownTimestampMsec_;
    private byte memoizedIsInitialized = 2;
    private String url_ = "";
    private String pageUrl_ = "";
    private String referrerUrl_ = "";
    private sr4 resources_ = ro0.h();
    private sr4 dom_ = ro0.h();
    private String clickUrl_ = "";
    private sr4 clientAsn_ = ro0.h();
    private String clientCountry_ = "";
    private go token_ = go.b;
    private String userAgent_ = "";
    private sr4 disallowedPermissions_ = ro0.h();
    private sr4 rejectedPermissions_ = ro0.h();
    private sr4 referrerChain_ = ro0.h();
    private String safetyNetId_ = "";
    private sr4 downloadWarningActions_ = ro0.h();
    private sr4 interstitialInteractions_ = ro0.h();
    private sr4 phishySiteInteractions_ = ro0.h();
    private String locale_ = "";
    private sr4 serviceWorkerBehaviors_ = ro0.h();

    static {
        p30 p30Var = new p30();
        DEFAULT_INSTANCE = p30Var;
        ro0.a(p30.class, p30Var);
    }

    public static fi4 o() {
        return (fi4) DEFAULT_INSTANCE.e();
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i2, ro0 ro0Var) {
        gs4 qo0Var;
        switch (a74.d(i2)) {
            case 0:
                return Byte.valueOf(this.memoizedIsInitialized);
            case 1:
                this.memoizedIsInitialized = (byte) (ro0Var == null ? 0 : 1);
                return null;
            case 2:
                return new fe2(DEFAULT_INSTANCE, "\u0001%\u0000\u0001\u0001%%\u0000\n\u0001\u0001ဈ\u0002\u0002ဈ\u0003\u0003ဈ\u0004\u0004Л\u0005ဇ\b\u0006\u001a\u0007ဈ\t\bဇ\n\tဇ\u000b\n᠌\u0000\u000b᠌\u0001\fဉ\u0005\rဈ\u0006\u000eဉ\u0007\u000fည\f\u0010\u001b\u0011ဉ\r\u0012ဇ\u000e\u0013ဈ\u000f\u0014\u001a\u0015\u001a\u0016ဉ\u0010\u0017\u001b\u0018ဉ\u0011\u0019ဈ\u0012\u001aဉ\u0013\u001b\u001b\u001cဉ\u0014\u001d᠌\u0015\u001e\u001b\u001f\u001b ဂ\u0016!ဉ\u0017\"ဉ\u0018#ဈ\u0019$ဉ\u001a%\u001b", new Object[]{"bitField0_", "url_", "pageUrl_", "referrerUrl_", "resources_", w20.class, "complete_", "clientAsn_", "clientCountry_", "didProceed_", "repeatVisit_", "type_", r20.a, "downloadVerdict_", y00.a, "creativeProperties_", "clickUrl_", "renderedAd_", "token_", "dom_", t30.class, "clientProperties_", "showDownloadInFolder_", "userAgent_", "disallowedPermissions_", "rejectedPermissions_", "userInfo_", "referrerChain_", b40.class, "downloadItemInfo_", "safetyNetId_", "population_", "downloadWarningActions_", m10.class, "hashRealTimeExperimentDetails_", "urlRequestDestination_", h30.a, "interstitialInteractions_", g20.class, "phishySiteInteractions_", m20.class, "warningShownTimestampMsec_", "warningShownInfo_", "permissionPromptInfo_", "locale_", "urlRealTimeAndHashRealTimeDiscrepancyInfo_", "serviceWorkerBehaviors_", c30.class});
            case 3:
                return new p30();
            case 4:
                return new fi4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                gs4 gs4Var = PARSER;
                if (gs4Var != null) {
                    return gs4Var;
                }
                synchronized (p30.class) {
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
