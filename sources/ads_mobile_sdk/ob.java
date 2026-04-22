package ads_mobile_sdk;

import defpackage.a74;
import defpackage.gs4;
import defpackage.xr4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ob extends ro0 {
    private static final ob DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    private int bitField0_;
    private go data_;
    private go hash_;
    private go osVersion_;
    private go timestamp_;

    static {
        ob obVar = new ob();
        DEFAULT_INSTANCE = obVar;
        ro0.a(ob.class, obVar);
    }

    public ob() {
        eo eoVar = go.b;
        this.data_ = eoVar;
        this.hash_ = eoVar;
        this.timestamp_ = eoVar;
        this.osVersion_ = eoVar;
    }

    public static xr4 s() {
        return (xr4) DEFAULT_INSTANCE.e();
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001\u0003ည\u0002\u0004ည\u0003", new Object[]{"bitField0_", "data_", "hash_", "timestamp_", "osVersion_"});
        }
        if (iD == 3) {
            return new ob();
        }
        if (iD == 4) {
            return new xr4(DEFAULT_INSTANCE);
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
        synchronized (ob.class) {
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

    public final go o() {
        return this.data_;
    }

    public final go p() {
        return this.hash_;
    }

    public final go q() {
        return this.osVersion_;
    }

    public final go r() {
        return this.timestamp_;
    }

    public static ob a(byte[] bArr, oh0 oh0Var) {
        return (ob) ro0.a(ro0.a(DEFAULT_INSTANCE, bArr, bArr.length, oh0Var));
    }
}
