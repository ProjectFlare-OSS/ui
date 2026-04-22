package ads_mobile_sdk;

import defpackage.a74;
import defpackage.fo4;
import defpackage.gs4;
import defpackage.xo4;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jw extends ro0 {
    private static final jw DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    public static final int g = 5;
    public static final int h = 6;
    private int bitField0_;
    private eu consentAllowlist_;
    private u22 patternMatchingFlag_;
    private g52 preProcessingFlag_;
    private xe1 concatenatedSignalsMap_ = xe1.a();
    private String consentStringJson_ = "";
    private String consentStateJson_ = "";

    static {
        jw jwVar = new jw();
        DEFAULT_INSTANCE = jwVar;
        ro0.a(jw.class, jwVar);
    }

    public static fo4 v() {
        return (fo4) DEFAULT_INSTANCE.e();
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0001\u0000\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u00052\u0006ဉ\u0004", new Object[]{"bitField0_", "consentStringJson_", "consentStateJson_", "patternMatchingFlag_", "preProcessingFlag_", "concatenatedSignalsMap_", xo4.a, "consentAllowlist_"});
        }
        if (iD == 3) {
            return new jw();
        }
        if (iD == 4) {
            return new fo4(DEFAULT_INSTANCE);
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
        synchronized (jw.class) {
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
        return Collections.unmodifiableMap(this.concatenatedSignalsMap_);
    }

    public final eu p() {
        eu euVar = this.consentAllowlist_;
        return euVar == null ? eu.r() : euVar;
    }

    public final u22 t() {
        u22 u22Var = this.patternMatchingFlag_;
        return u22Var == null ? u22.o() : u22Var;
    }

    public final g52 u() {
        g52 g52Var = this.preProcessingFlag_;
        return g52Var == null ? g52.o() : g52Var;
    }

    public static jw s() {
        return DEFAULT_INSTANCE;
    }

    public final String q() {
        return this.consentStateJson_;
    }

    public final String r() {
        return this.consentStringJson_;
    }
}
