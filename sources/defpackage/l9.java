package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class l9 extends ja1 {
    private static final l9 DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 1;
    private static volatile hq2 PARSER;
    private int bitField0_;
    private int keySize_;
    private q9 params_;

    static {
        l9 l9Var = new l9();
        DEFAULT_INSTANCE = l9Var;
        ja1.u(l9.class, l9Var);
    }

    public static k9 A() {
        return (k9) DEFAULT_INSTANCE.h();
    }

    public static l9 B(ky kyVar, jy0 jy0Var) {
        return (l9) ja1.s(DEFAULT_INSTANCE, kyVar, jy0Var);
    }

    public static void w(l9 l9Var, q9 q9Var) {
        l9Var.getClass();
        l9Var.params_ = q9Var;
        l9Var.bitField0_ |= 1;
    }

    public static void x(l9 l9Var, int i) {
        l9Var.keySize_ = i;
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
            return new l9();
        }
        if (iQ == 4) {
            return new k9(DEFAULT_INSTANCE);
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
        synchronized (l9.class) {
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

    public final int y() {
        return this.keySize_;
    }

    public final q9 z() {
        q9 q9Var = this.params_;
        return q9Var == null ? q9.x() : q9Var;
    }
}
