package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q93 extends ja1 {
    private static final q93 DEFAULT_INSTANCE;
    public static final int MODULUS_SIZE_IN_BITS_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 1;
    private static volatile hq2 PARSER = null;
    public static final int PUBLIC_EXPONENT_FIELD_NUMBER = 3;
    private int bitField0_;
    private int modulusSizeInBits_;
    private w93 params_;
    private ky publicExponent_ = ky.b;

    static {
        q93 q93Var = new q93();
        DEFAULT_INSTANCE = q93Var;
        ja1.u(q93.class, q93Var);
    }

    public static p93 C() {
        return (p93) DEFAULT_INSTANCE.h();
    }

    public static q93 D(ky kyVar, jy0 jy0Var) {
        return (q93) ja1.s(DEFAULT_INSTANCE, kyVar, jy0Var);
    }

    public static void w(q93 q93Var, w93 w93Var) {
        q93Var.getClass();
        q93Var.params_ = w93Var;
        q93Var.bitField0_ |= 1;
    }

    public static void x(q93 q93Var, int i) {
        q93Var.modulusSizeInBits_ = i;
    }

    public static void y(q93 q93Var, hy hyVar) {
        q93Var.getClass();
        q93Var.publicExponent_ = hyVar;
    }

    public final w93 A() {
        w93 w93Var = this.params_;
        return w93Var == null ? w93.x() : w93Var;
    }

    public final ky B() {
        return this.publicExponent_;
    }

    @Override // defpackage.ja1
    public final Object i(int i) {
        hq2 ga1Var;
        int iQ = nm4.q(i);
        if (iQ == 0) {
            return (byte) 1;
        }
        if (iQ == 2) {
            return new d13(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b\u0003\n", new Object[]{"bitField0_", "params_", "modulusSizeInBits_", "publicExponent_"});
        }
        if (iQ == 3) {
            return new q93();
        }
        if (iQ == 4) {
            return new p93(DEFAULT_INSTANCE);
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
        synchronized (q93.class) {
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
        return this.modulusSizeInBits_;
    }
}
