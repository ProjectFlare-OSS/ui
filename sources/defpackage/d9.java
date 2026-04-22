package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d9 extends ja1 {
    private static final d9 DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 1;
    private static volatile hq2 PARSER;
    private int bitField0_;
    private int keySize_;
    private f9 params_;

    static {
        d9 d9Var = new d9();
        DEFAULT_INSTANCE = d9Var;
        ja1.u(d9.class, d9Var);
    }

    public static c9 B() {
        return (c9) DEFAULT_INSTANCE.h();
    }

    public static void w(d9 d9Var, f9 f9Var) {
        d9Var.getClass();
        d9Var.params_ = f9Var;
        d9Var.bitField0_ |= 1;
    }

    public static void x(d9 d9Var, int i) {
        d9Var.keySize_ = i;
    }

    public static d9 y() {
        return DEFAULT_INSTANCE;
    }

    public final f9 A() {
        f9 f9Var = this.params_;
        return f9Var == null ? f9.x() : f9Var;
    }

    @Override // defpackage.ja1
    public final Object i(int i) {
        hq2 ga1Var;
        int iQ = nm4.q(i);
        if (iQ == 0) {
            return (byte) 1;
        }
        if (iQ == 2) {
            return new d13(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b", new Object[]{"bitField0_", "params_", "keySize_"});
        }
        if (iQ == 3) {
            return new d9();
        }
        if (iQ == 4) {
            return new c9(DEFAULT_INSTANCE);
        }
        if (iQ == 5) {
            return DEFAULT_INSTANCE;
        }
        if (iQ != 6) {
            throw null;
        }
        hq2 hq2Var = PARSER;
        if (hq2Var != null) {
            return hq2Var;
        }
        synchronized (d9.class) {
            try {
                ga1Var = PARSER;
                if (ga1Var == null) {
                    ga1Var = new ga1();
                    PARSER = ga1Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ga1Var;
    }

    public final int z() {
        return this.keySize_;
    }
}
