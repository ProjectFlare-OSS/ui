package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d8 extends ja1 {
    private static final d8 DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 1;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile hq2 PARSER;
    private int bitField0_;
    private int keySize_;
    private j8 params_;

    static {
        d8 d8Var = new d8();
        DEFAULT_INSTANCE = d8Var;
        ja1.u(d8.class, d8Var);
    }

    public static c8 A() {
        return (c8) DEFAULT_INSTANCE.h();
    }

    public static d8 B(ky kyVar, jy0 jy0Var) {
        return (d8) ja1.s(DEFAULT_INSTANCE, kyVar, jy0Var);
    }

    public static void w(d8 d8Var, int i) {
        d8Var.keySize_ = i;
    }

    public static void x(d8 d8Var, j8 j8Var) {
        d8Var.getClass();
        d8Var.params_ = j8Var;
        d8Var.bitField0_ |= 1;
    }

    @Override // defpackage.ja1
    public final Object i(int i) {
        hq2 ga1Var;
        int iQ = nm4.q(i);
        if (iQ == 0) {
            return (byte) 1;
        }
        if (iQ == 2) {
            return new d13(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"bitField0_", "keySize_", "params_"});
        }
        if (iQ == 3) {
            return new d8();
        }
        if (iQ == 4) {
            return new c8(DEFAULT_INSTANCE);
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
        synchronized (d8.class) {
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

    public final j8 z() {
        j8 j8Var = this.params_;
        return j8Var == null ? j8.x() : j8Var;
    }
}
