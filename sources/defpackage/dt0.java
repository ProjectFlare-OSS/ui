package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dt0 extends ja1 {
    private static final dt0 DEFAULT_INSTANCE;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile hq2 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    public static final int X_FIELD_NUMBER = 3;
    public static final int Y_FIELD_NUMBER = 4;
    private int bitField0_;
    private ws0 params_;
    private int version_;
    private ky x_;
    private ky y_;

    static {
        dt0 dt0Var = new dt0();
        DEFAULT_INSTANCE = dt0Var;
        ja1.u(dt0.class, dt0Var);
    }

    public dt0() {
        hy hyVar = ky.b;
        this.x_ = hyVar;
        this.y_ = hyVar;
    }

    public static bt0 E() {
        return (bt0) DEFAULT_INSTANCE.h();
    }

    public static dt0 F(ky kyVar, jy0 jy0Var) {
        return (dt0) ja1.s(DEFAULT_INSTANCE, kyVar, jy0Var);
    }

    public static hq2 G() {
        return DEFAULT_INSTANCE.l();
    }

    public static void w(dt0 dt0Var, ws0 ws0Var) {
        dt0Var.getClass();
        dt0Var.params_ = ws0Var;
        dt0Var.bitField0_ |= 1;
    }

    public static void x(dt0 dt0Var, hy hyVar) {
        dt0Var.getClass();
        dt0Var.x_ = hyVar;
    }

    public static void y(dt0 dt0Var, hy hyVar) {
        dt0Var.getClass();
        dt0Var.y_ = hyVar;
    }

    public static dt0 z() {
        return DEFAULT_INSTANCE;
    }

    public final ws0 A() {
        ws0 ws0Var = this.params_;
        return ws0Var == null ? ws0.A() : ws0Var;
    }

    public final int B() {
        return this.version_;
    }

    public final ky C() {
        return this.x_;
    }

    public final ky D() {
        return this.y_;
    }

    @Override // defpackage.ja1
    public final Object i(int i) {
        hq2 ga1Var;
        int iQ = nm4.q(i);
        if (iQ == 0) {
            return (byte) 1;
        }
        if (iQ == 2) {
            return new d13(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n\u0004\n", new Object[]{"bitField0_", "version_", "params_", "x_", "y_"});
        }
        if (iQ == 3) {
            return new dt0();
        }
        if (iQ == 4) {
            return new bt0(DEFAULT_INSTANCE);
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
        synchronized (dt0.class) {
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
