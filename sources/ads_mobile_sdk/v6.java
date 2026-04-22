package ads_mobile_sdk;

import defpackage.a74;
import defpackage.aw4;
import defpackage.gs4;
import defpackage.sr4;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v6 extends ro0 {
    private static final v6 DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    private int bitField0_;
    private sr4 includingRegexes_ = ro0.h();
    private sr4 excludingRegexes_ = ro0.h();
    private String effectiveAdUnitId_ = "";

    static {
        v6 v6Var = new v6();
        DEFAULT_INSTANCE = v6Var;
        ro0.a(v6.class, v6Var);
    }

    public static aw4 r() {
        return (aw4) DEFAULT_INSTANCE.e();
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001Ț\u0002Ț\u0003ለ\u0000", new Object[]{"bitField0_", "includingRegexes_", "excludingRegexes_", "effectiveAdUnitId_"});
        }
        if (iD == 3) {
            return new v6();
        }
        if (iD == 4) {
            return new aw4(DEFAULT_INSTANCE);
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
        synchronized (v6.class) {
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

    public final String o() {
        return this.effectiveAdUnitId_;
    }

    public final List p() {
        return this.excludingRegexes_;
    }

    public final List q() {
        return this.includingRegexes_;
    }
}
