package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ja3 extends ja1 {
    private static final ja3 DEFAULT_INSTANCE;
    public static final int MODULUS_SIZE_IN_BITS_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 1;
    private static volatile hq2 PARSER = null;
    public static final int PUBLIC_EXPONENT_FIELD_NUMBER = 3;
    private int bitField0_;
    private int modulusSizeInBits_;
    private pa3 params_;
    private ky publicExponent_ = ky.b;

    static {
        ja3 ja3Var = new ja3();
        DEFAULT_INSTANCE = ja3Var;
        ja1.u(ja3.class, ja3Var);
    }

    public static ia3 C() {
        return (ia3) DEFAULT_INSTANCE.h();
    }

    public static ja3 D(ky kyVar, jy0 jy0Var) {
        return (ja3) ja1.s(DEFAULT_INSTANCE, kyVar, jy0Var);
    }

    public static void w(ja3 ja3Var, pa3 pa3Var) {
        ja3Var.getClass();
        ja3Var.params_ = pa3Var;
        ja3Var.bitField0_ |= 1;
    }

    public static void x(ja3 ja3Var, int i) {
        ja3Var.modulusSizeInBits_ = i;
    }

    public static void y(ja3 ja3Var, hy hyVar) {
        ja3Var.getClass();
        ja3Var.publicExponent_ = hyVar;
    }

    public final pa3 A() {
        pa3 pa3Var = this.params_;
        return pa3Var == null ? pa3.z() : pa3Var;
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
            return new ja3();
        }
        if (iQ == 4) {
            return new ia3(DEFAULT_INSTANCE);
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
        synchronized (ja3.class) {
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
