package ads_mobile_sdk;

import defpackage.a74;
import defpackage.gs4;
import defpackage.yy4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zh0 extends ro0 {
    private static final zh0 DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    private int bitField0_;
    private go bytecode_;
    private b92 metadata_;
    private int status_;
    private go vm_;

    static {
        zh0 zh0Var = new zh0();
        DEFAULT_INSTANCE = zh0Var;
        ro0.a(zh0.class, zh0Var);
    }

    public zh0() {
        eo eoVar = go.b;
        this.bytecode_ = eoVar;
        this.vm_ = eoVar;
    }

    public static yy4 s() {
        return (yy4) DEFAULT_INSTANCE.e();
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001\u0003ည\u0002\u0004᠌\u0003", new Object[]{"bitField0_", "metadata_", "bytecode_", "vm_", "status_", dx2.a});
        }
        if (iD == 3) {
            return new zh0();
        }
        if (iD == 4) {
            return new yy4(DEFAULT_INSTANCE);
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
        synchronized (zh0.class) {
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

    public final b92 p() {
        b92 b92Var = this.metadata_;
        return b92Var == null ? b92.q() : b92Var;
    }

    public final fx2 q() {
        fx2 fx2VarA = fx2.a(this.status_);
        return fx2VarA == null ? fx2.STATUS_UNKNOWN : fx2VarA;
    }

    public final go o() {
        return this.bytecode_;
    }

    public final go r() {
        return this.vm_;
    }
}
