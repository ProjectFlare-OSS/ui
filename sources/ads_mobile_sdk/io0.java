package ads_mobile_sdk;

import defpackage.a74;
import defpackage.gs4;
import defpackage.hi4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class io0 extends ro0 {
    private static final io0 DEFAULT_INSTANCE;
    private static volatile gs4 PARSER = null;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    private int bitField0_;
    private go bytecode_;
    private c92 metadata_;
    private go vm_;

    static {
        io0 io0Var = new io0();
        DEFAULT_INSTANCE = io0Var;
        ro0.a(io0.class, io0Var);
    }

    public io0() {
        eo eoVar = go.b;
        this.vm_ = eoVar;
        this.bytecode_ = eoVar;
    }

    @Override // ads_mobile_sdk.ro0
    public final Object a(int i, ro0 ro0Var) {
        gs4 qo0Var;
        int iD = a74.d(i);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new fe2(DEFAULT_INSTANCE, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"bitField0_", "metadata_", "vm_", "bytecode_"});
        }
        if (iD == 3) {
            return new io0();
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
        synchronized (io0.class) {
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
        return this.bytecode_;
    }

    public final c92 p() {
        c92 c92Var = this.metadata_;
        return c92Var == null ? c92.p() : c92Var;
    }

    public final go q() {
        return this.vm_;
    }

    public static io0 a(byte[] bArr, oh0 oh0Var) {
        return (io0) ro0.a(ro0.a(DEFAULT_INSTANCE, bArr, bArr.length, oh0Var));
    }
}
