package ads_mobile_sdk;

import defpackage.a74;
import defpackage.gs4;
import defpackage.hv4;
import defpackage.sr4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u22 extends ro0 {
    private static final u22 DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 1;
    private sr4 rules_ = ro0.h();

    static {
        u22 u22Var = new u22();
        DEFAULT_INSTANCE = u22Var;
        ro0.a(u22.class, u22Var);
    }

    public static u22 o() {
        return DEFAULT_INSTANCE;
    }

    public static hv4 r() {
        return (hv4) DEFAULT_INSTANCE.e();
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"rules_", s22.class});
        }
        if (iD == 3) {
            return new u22();
        }
        if (iD == 4) {
            return new hv4(DEFAULT_INSTANCE);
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
        synchronized (u22.class) {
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

    public final int p() {
        return this.rules_.size();
    }

    public final sr4 q() {
        return this.rules_;
    }

    public static u22 a(byte[] bArr) {
        return (u22) ro0.a(ro0.a(DEFAULT_INSTANCE, bArr, bArr.length, oh0.a()));
    }
}
