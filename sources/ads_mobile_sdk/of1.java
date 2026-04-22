package ads_mobile_sdk;

import defpackage.a74;
import defpackage.fr4;
import defpackage.gs4;
import defpackage.sr4;
import defpackage.yr4;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class of1 extends ro0 {
    private static final of1 DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 1;
    public static final int d = 3;
    public static final int e = 2;
    private xe1 data_ = xe1.a();
    private sr4 adapters_ = ro0.h();
    private sr4 waterfallAdapters_ = ro0.h();

    static {
        of1 of1Var = new of1();
        DEFAULT_INSTANCE = of1Var;
        ro0.a(of1.class, of1Var);
    }

    public static fr4 q() {
        return (fr4) DEFAULT_INSTANCE.e();
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0004\u0003\u0000\u0000\u0001\u0003\u0003\u0001\u0002\u0000\u0001Ț\u00022\u0003Ț", new Object[]{"adapters_", "data_", yr4.a, "waterfallAdapters_"});
        }
        if (iD == 3) {
            return new of1();
        }
        if (iD == 4) {
            return new fr4(DEFAULT_INSTANCE);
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
        synchronized (of1.class) {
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

    public final Map p() {
        return Collections.unmodifiableMap(this.data_);
    }

    public final List o() {
        return this.adapters_;
    }
}
