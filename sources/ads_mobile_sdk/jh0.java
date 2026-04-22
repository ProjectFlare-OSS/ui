package ads_mobile_sdk;

import defpackage.a74;
import defpackage.gs4;
import defpackage.hi4;
import defpackage.sr4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jh0 extends ro0 {
    private static final jh0 DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 1;
    public static final int d = 4;
    public static final int e = 2;
    public static final int f = 3;
    private int bitField0_;
    private boolean usersMatch_;
    private go clearBlob_ = go.b;
    private String clearBlobJs_ = "";
    private sr4 encryptedBlob_ = ro0.h();

    static {
        jh0 jh0Var = new jh0();
        DEFAULT_INSTANCE = jh0Var;
        ro0.a(jh0.class, jh0Var);
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ည\u0000\u0002\u001c\u0003ဇ\u0002\u0004ဈ\u0001", new Object[]{"bitField0_", "clearBlob_", "encryptedBlob_", "usersMatch_", "clearBlobJs_"});
        }
        if (iD == 3) {
            return new jh0();
        }
        if (iD == 4) {
            return new hi4(DEFAULT_INSTANCE);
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
        synchronized (jh0.class) {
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
}
