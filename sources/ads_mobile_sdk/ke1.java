package ads_mobile_sdk;

import defpackage.a74;
import defpackage.gs4;
import defpackage.hi4;
import defpackage.sr4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ke1 extends ro0 {
    private static final ke1 DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    private int bitField0_;
    private cf1 matchNode_;
    private ke1 notNode_;
    private sr4 andNodes_ = ro0.h();
    private sr4 orNodes_ = ro0.h();

    static {
        ke1 ke1Var = new ke1();
        DEFAULT_INSTANCE = ke1Var;
        ro0.a(ke1.class, ke1Var);
    }

    public static ke1 p() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000\u0004ဉ\u0001", new Object[]{"bitField0_", "andNodes_", ke1.class, "orNodes_", ke1.class, "notNode_", "matchNode_"});
        }
        if (iD == 3) {
            return new ke1();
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
        synchronized (ke1.class) {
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

    public final sr4 o() {
        return this.andNodes_;
    }

    public final cf1 q() {
        cf1 cf1Var = this.matchNode_;
        return cf1Var == null ? cf1.q() : cf1Var;
    }

    public final ke1 r() {
        ke1 ke1Var = this.notNode_;
        return ke1Var == null ? DEFAULT_INSTANCE : ke1Var;
    }

    public final sr4 s() {
        return this.orNodes_;
    }

    public final boolean t() {
        return (this.bitField0_ & 2) != 0;
    }

    public final boolean u() {
        return (this.bitField0_ & 1) != 0;
    }
}
