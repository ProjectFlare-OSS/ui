package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wa3 extends ja1 {
    private static final wa3 DEFAULT_INSTANCE;
    public static final int E_FIELD_NUMBER = 4;
    public static final int N_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile hq2 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int bitField0_;
    private ky e_;
    private ky n_;
    private pa3 params_;
    private int version_;

    static {
        wa3 wa3Var = new wa3();
        DEFAULT_INSTANCE = wa3Var;
        ja1.u(wa3.class, wa3Var);
    }

    public wa3() {
        hy hyVar = ky.b;
        this.n_ = hyVar;
        this.e_ = hyVar;
    }

    public static wa3 A() {
        return DEFAULT_INSTANCE;
    }

    public static ua3 F() {
        return (ua3) DEFAULT_INSTANCE.h();
    }

    public static wa3 G(ky kyVar, jy0 jy0Var) {
        return (wa3) ja1.s(DEFAULT_INSTANCE, kyVar, jy0Var);
    }

    public static hq2 H() {
        return DEFAULT_INSTANCE.l();
    }

    public static void w(wa3 wa3Var) {
        wa3Var.version_ = 0;
    }

    public static void x(wa3 wa3Var, pa3 pa3Var) {
        wa3Var.getClass();
        wa3Var.params_ = pa3Var;
        wa3Var.bitField0_ |= 1;
    }

    public static void y(wa3 wa3Var, hy hyVar) {
        wa3Var.getClass();
        wa3Var.n_ = hyVar;
    }

    public static void z(wa3 wa3Var, hy hyVar) {
        wa3Var.getClass();
        wa3Var.e_ = hyVar;
    }

    public final ky B() {
        return this.e_;
    }

    public final ky C() {
        return this.n_;
    }

    public final pa3 D() {
        pa3 pa3Var = this.params_;
        return pa3Var == null ? pa3.z() : pa3Var;
    }

    public final int E() {
        return this.version_;
    }

    @Override // defpackage.ja1
    public final Object i(int i) {
        hq2 ga1Var;
        int iQ = nm4.q(i);
        if (iQ == 0) {
            return (byte) 1;
        }
        if (iQ == 2) {
            return new d13(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n\u0004\n", new Object[]{"bitField0_", "version_", "params_", "n_", "e_"});
        }
        if (iQ == 3) {
            return new wa3();
        }
        if (iQ == 4) {
            return new ua3(DEFAULT_INSTANCE);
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
        synchronized (wa3.class) {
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
}
