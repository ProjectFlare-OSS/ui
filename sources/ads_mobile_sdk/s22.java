package ads_mobile_sdk;

import defpackage.a74;
import defpackage.gs4;
import defpackage.iq4;
import defpackage.sr4;
import defpackage.zt4;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class s22 extends ro0 {
    private static final s22 DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 9;
    public static final int d = 1;
    public static final int e = 11;
    public static final int f = 12;
    public static final int g = 2;
    public static final int h = 3;
    public static final int i = 4;
    public static final int j = 13;
    public static final int k = 5;
    public static final int l = 6;
    public static final int m = 7;
    public static final int n = 8;
    public static final int o = 10;
    public static final int p = 14;
    private boolean allowCompression_;
    private boolean allowCookies_;
    private int bitField0_;
    private int errorCode_;
    private ke1 pattern_;
    private xe1 include_ = xe1.a();
    private String ruleLabel_ = "";
    private sr4 andRules_ = ro0.h();
    private sr4 elseRules_ = ro0.h();
    private sr4 includeSignals_ = ro0.h();
    private sr4 blobUrlKeys_ = ro0.h();
    private sr4 allowedKeys_ = ro0.h();
    private sr4 consoleLogs_ = ro0.h();
    private String errorString_ = "";
    private String baseUrl_ = "";

    static {
        s22 s22Var = new s22();
        DEFAULT_INSTANCE = s22Var;
        ro0.a(s22.class, s22Var);
    }

    public final String A() {
        return this.ruleLabel_;
    }

    public final boolean B() {
        return (this.bitField0_ & 32) != 0;
    }

    public final boolean C() {
        return (this.bitField0_ & 16) != 0;
    }

    public final boolean D() {
        return (this.bitField0_ & 8) != 0;
    }

    public final boolean E() {
        return (this.bitField0_ & 4) != 0;
    }

    public final boolean F() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i2, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i2);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0004\u000e\u0000\u0001\u0001\u000e\u000e\u0001\u0006\u0000\u0001ဉ\u0001\u00022\u0003\u001b\u0004Ț\u0005Ț\u0006ለ\u0002\u0007င\u0003\bለ\u0004\tለ\u0000\nဇ\u0005\u000b\u001b\f\u001b\rȚ\u000eဇ\u0006", new Object[]{"bitField0_", "pattern_", "include_", zt4.a, "includeSignals_", nx0.class, "blobUrlKeys_", "consoleLogs_", "errorString_", "errorCode_", "baseUrl_", "ruleLabel_", "allowCookies_", "andRules_", s22.class, "elseRules_", s22.class, "allowedKeys_", "allowCompression_"});
        }
        if (iD == 3) {
            return new s22();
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
        synchronized (s22.class) {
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

    public final boolean o() {
        return this.allowCookies_;
    }

    public final sr4 p() {
        return this.allowedKeys_;
    }

    public final sr4 q() {
        return this.andRules_;
    }

    public final String r() {
        return this.baseUrl_;
    }

    public final sr4 s() {
        return this.blobUrlKeys_;
    }

    public final sr4 t() {
        return this.consoleLogs_;
    }

    public final sr4 u() {
        return this.elseRules_;
    }

    public final int v() {
        return this.errorCode_;
    }

    public final String w() {
        return this.errorString_;
    }

    public final Map x() {
        return Collections.unmodifiableMap(this.include_);
    }

    public final sr4 y() {
        return this.includeSignals_;
    }

    public final ke1 z() {
        ke1 ke1Var = this.pattern_;
        return ke1Var == null ? ke1.p() : ke1Var;
    }
}
