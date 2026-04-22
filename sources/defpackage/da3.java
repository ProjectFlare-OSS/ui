package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class da3 extends ja1 {
    private static final da3 DEFAULT_INSTANCE;
    public static final int E_FIELD_NUMBER = 4;
    public static final int N_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile hq2 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int bitField0_;
    private ky e_;
    private ky n_;
    private w93 params_;
    private int version_;

    static {
        da3 da3Var = new da3();
        DEFAULT_INSTANCE = da3Var;
        ja1.u(da3.class, da3Var);
    }

    public da3() {
        hy hyVar = ky.b;
        this.n_ = hyVar;
        this.e_ = hyVar;
    }

    public static ba3 E() {
        return (ba3) DEFAULT_INSTANCE.h();
    }

    public static da3 F(ky kyVar, jy0 jy0Var) {
        return (da3) ja1.s(DEFAULT_INSTANCE, kyVar, jy0Var);
    }

    public static hq2 G() {
        return DEFAULT_INSTANCE.l();
    }

    public static void w(da3 da3Var, w93 w93Var) {
        da3Var.getClass();
        da3Var.params_ = w93Var;
        da3Var.bitField0_ |= 1;
    }

    public static void x(da3 da3Var, hy hyVar) {
        da3Var.getClass();
        da3Var.n_ = hyVar;
    }

    public static void y(da3 da3Var, hy hyVar) {
        da3Var.getClass();
        da3Var.e_ = hyVar;
    }

    public static da3 z() {
        return DEFAULT_INSTANCE;
    }

    public final ky A() {
        return this.e_;
    }

    public final ky B() {
        return this.n_;
    }

    public final w93 C() {
        w93 w93Var = this.params_;
        return w93Var == null ? w93.x() : w93Var;
    }

    public final int D() {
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
            return new da3();
        }
        if (iQ == 4) {
            return new ba3(DEFAULT_INSTANCE);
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
        synchronized (da3.class) {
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
