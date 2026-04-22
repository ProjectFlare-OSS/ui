package ads_mobile_sdk;

import defpackage.a74;
import defpackage.az4;
import defpackage.gs4;
import defpackage.ny4;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zk0 extends ro0 {
    private static final zk0 DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 8;
    public static final int f = 5;
    public static final int g = 6;
    public static final int h = 7;
    private int bitField0_;
    private jw consentState_;
    private boolean hasSdkInitializedPreviously_;
    private int sessionsSinceUpdate_;
    private xe1 storedSdkCoreData_ = xe1.a();
    private String flagJson_ = "";
    private String cachedUserAgent_ = "";

    static {
        zk0 zk0Var = new zk0();
        DEFAULT_INSTANCE = zk0Var;
        ro0.a(zk0.class, zk0Var);
    }

    public static ny4 w() {
        return (ny4) DEFAULT_INSTANCE.e();
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0004\u0006\u0000\u0001\u0001\b\u0006\u0001\u0000\u0000\u0001ለ\u0000\u0002င\u0001\u00052\u0006ဉ\u0003\u0007ለ\u0004\bဇ\u0002", new Object[]{"bitField0_", "flagJson_", "sessionsSinceUpdate_", "storedSdkCoreData_", az4.a, "consentState_", "cachedUserAgent_", "hasSdkInitializedPreviously_"});
        }
        if (iD == 3) {
            return new zk0();
        }
        if (iD == 4) {
            return new ny4(DEFAULT_INSTANCE);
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
        synchronized (zk0.class) {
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

    public final jw p() {
        jw jwVar = this.consentState_;
        return jwVar == null ? jw.s() : jwVar;
    }

    public final xe1 t() {
        xe1 xe1Var = this.storedSdkCoreData_;
        if (!xe1Var.a) {
            this.storedSdkCoreData_ = xe1Var.b();
        }
        return this.storedSdkCoreData_;
    }

    public final Map v() {
        return Collections.unmodifiableMap(this.storedSdkCoreData_);
    }

    public static zk0 q() {
        return DEFAULT_INSTANCE;
    }

    public final String o() {
        return this.cachedUserAgent_;
    }

    public final String r() {
        return this.flagJson_;
    }

    public final boolean s() {
        return this.hasSdkInitializedPreviously_;
    }

    public final int u() {
        return this.sessionsSinceUpdate_;
    }

    public static zk0 a(InputStream inputStream) {
        return (zk0) ro0.a(ro0.a(DEFAULT_INSTANCE, ds.a(inputStream), oh0.a()));
    }
}
