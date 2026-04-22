package ads_mobile_sdk;

import defpackage.a74;
import defpackage.gs4;
import defpackage.ju4;
import defpackage.wt4;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sm1 extends ro0 {
    private static final sm1 DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 1;
    public static final int d = 2;
    private xe1 adUnitToUseMediaView_ = xe1.a();
    private long appVersionCode_;

    static {
        sm1 sm1Var = new sm1();
        DEFAULT_INSTANCE = sm1Var;
        ro0.a(sm1.class, sm1Var);
    }

    public static ju4 r() {
        return (ju4) DEFAULT_INSTANCE.e();
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001\u0002\u00022", new Object[]{"appVersionCode_", "adUnitToUseMediaView_", wt4.a});
        }
        if (iD == 3) {
            return new sm1();
        }
        if (iD == 4) {
            return new ju4(DEFAULT_INSTANCE);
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
        synchronized (sm1.class) {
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
        return Collections.unmodifiableMap(this.adUnitToUseMediaView_);
    }

    public static sm1 q() {
        return DEFAULT_INSTANCE;
    }

    public final long p() {
        return this.appVersionCode_;
    }

    public static sm1 a(InputStream inputStream) {
        return (sm1) ro0.a(ro0.a(DEFAULT_INSTANCE, ds.a(inputStream), oh0.a()));
    }
}
