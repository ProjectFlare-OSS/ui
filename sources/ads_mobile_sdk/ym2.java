package ads_mobile_sdk;

import defpackage.a74;
import defpackage.gs4;
import defpackage.oy4;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ym2 extends ro0 {
    private static final ym2 DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 1;
    public static final int d = 2;
    private int bitField0_;
    private String cachedSdkCore_ = "";
    private long lastUpdateTimeMs_;

    static {
        ym2 ym2Var = new ym2();
        DEFAULT_INSTANCE = ym2Var;
        ro0.a(ym2.class, ym2Var);
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ለ\u0000\u0002ဂ\u0001", new Object[]{"bitField0_", "cachedSdkCore_", "lastUpdateTimeMs_"});
        }
        if (iD == 3) {
            return new ym2();
        }
        if (iD == 4) {
            return new oy4(DEFAULT_INSTANCE);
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
        synchronized (ym2.class) {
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

    public static ym2 p() {
        return DEFAULT_INSTANCE;
    }

    public final String o() {
        return this.cachedSdkCore_;
    }

    public final long q() {
        return this.lastUpdateTimeMs_;
    }

    public static ym2 a(InputStream inputStream) {
        return (ym2) ro0.a(ro0.a(DEFAULT_INSTANCE, ds.a(inputStream), oh0.a()));
    }
}
