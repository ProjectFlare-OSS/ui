package ads_mobile_sdk;

import defpackage.a74;
import defpackage.ey4;
import defpackage.gs4;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y21 extends ro0 {
    private static final y21 DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    public static final int g = 5;
    public static final int h = 6;
    public static final int i = 7;
    public static final int j = 8;
    private int gesture_;
    private boolean isLinkedDevice_;
    private boolean isTestMode_;
    private long networkExtrasExpirationSecs_;
    private String networkExtras_ = "";
    private String deviceIdForDebugging_ = "";
    private String debugAdUnitId_ = "";
    private String uiStorage_ = "";

    static {
        y21 y21Var = new y21();
        DEFAULT_INSTANCE = y21Var;
        ro0.a(y21.class, y21Var);
    }

    public static ey4 x() {
        return (ey4) DEFAULT_INSTANCE.e();
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i2, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i2);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0004\b\u0000\u0000\u0001\b\b\u0000\u0000\u0000\u0001\u0007\u0002\u0007\u0003\f\u0004Ȉ\u0005\u0002\u0006Ȉ\u0007Ȉ\bȈ", new Object[]{"isTestMode_", "isLinkedDevice_", "gesture_", "networkExtras_", "networkExtrasExpirationSecs_", "deviceIdForDebugging_", "debugAdUnitId_", "uiStorage_"});
        }
        if (iD == 3) {
            return new y21();
        }
        if (iD == 4) {
            return new ey4(DEFAULT_INSTANCE);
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
        synchronized (y21.class) {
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

    public final k01 r() {
        int i2 = this.gesture_;
        k01 k01Var = i2 != 0 ? i2 != 1 ? i2 != 2 ? null : k01.FLICK : k01.SHAKE : k01.NONE;
        return k01Var == null ? k01.UNRECOGNIZED : k01Var;
    }

    public final String w() {
        return this.uiStorage_;
    }

    public static y21 p() {
        return DEFAULT_INSTANCE;
    }

    public final String o() {
        return this.debugAdUnitId_;
    }

    public final String q() {
        return this.deviceIdForDebugging_;
    }

    public final boolean s() {
        return this.isLinkedDevice_;
    }

    public final boolean t() {
        return this.isTestMode_;
    }

    public final String u() {
        return this.networkExtras_;
    }

    public final long v() {
        return this.networkExtrasExpirationSecs_;
    }

    public static y21 a(InputStream inputStream) {
        return (y21) ro0.a(ro0.a(DEFAULT_INSTANCE, ds.a(inputStream), oh0.a()));
    }
}
