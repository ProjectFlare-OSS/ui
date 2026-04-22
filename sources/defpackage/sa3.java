package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sa3 extends ja1 {
    public static final int CRT_FIELD_NUMBER = 8;
    private static final sa3 DEFAULT_INSTANCE;
    public static final int DP_FIELD_NUMBER = 6;
    public static final int DQ_FIELD_NUMBER = 7;
    public static final int D_FIELD_NUMBER = 3;
    private static volatile hq2 PARSER = null;
    public static final int PUBLIC_KEY_FIELD_NUMBER = 2;
    public static final int P_FIELD_NUMBER = 4;
    public static final int Q_FIELD_NUMBER = 5;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int bitField0_;
    private ky crt_;
    private ky d_;
    private ky dp_;
    private ky dq_;
    private ky p_;
    private wa3 publicKey_;
    private ky q_;
    private int version_;

    static {
        sa3 sa3Var = new sa3();
        DEFAULT_INSTANCE = sa3Var;
        ja1.u(sa3.class, sa3Var);
    }

    public sa3() {
        hy hyVar = ky.b;
        this.d_ = hyVar;
        this.p_ = hyVar;
        this.q_ = hyVar;
        this.dp_ = hyVar;
        this.dq_ = hyVar;
        this.crt_ = hyVar;
    }

    public static void A(sa3 sa3Var, hy hyVar) {
        sa3Var.getClass();
        sa3Var.crt_ = hyVar;
    }

    public static void B(sa3 sa3Var, wa3 wa3Var) {
        sa3Var.getClass();
        sa3Var.publicKey_ = wa3Var;
        sa3Var.bitField0_ |= 1;
    }

    public static void C(sa3 sa3Var, hy hyVar) {
        sa3Var.getClass();
        sa3Var.d_ = hyVar;
    }

    public static void D(sa3 sa3Var, hy hyVar) {
        sa3Var.getClass();
        sa3Var.p_ = hyVar;
    }

    public static qa3 M() {
        return (qa3) DEFAULT_INSTANCE.h();
    }

    public static sa3 N(ky kyVar, jy0 jy0Var) {
        return (sa3) ja1.s(DEFAULT_INSTANCE, kyVar, jy0Var);
    }

    public static hq2 O() {
        return DEFAULT_INSTANCE.l();
    }

    public static void w(sa3 sa3Var) {
        sa3Var.version_ = 0;
    }

    public static void x(sa3 sa3Var, hy hyVar) {
        sa3Var.getClass();
        sa3Var.q_ = hyVar;
    }

    public static void y(sa3 sa3Var, hy hyVar) {
        sa3Var.getClass();
        sa3Var.dp_ = hyVar;
    }

    public static void z(sa3 sa3Var, hy hyVar) {
        sa3Var.getClass();
        sa3Var.dq_ = hyVar;
    }

    public final ky E() {
        return this.crt_;
    }

    public final ky F() {
        return this.d_;
    }

    public final ky G() {
        return this.dp_;
    }

    public final ky H() {
        return this.dq_;
    }

    public final ky I() {
        return this.p_;
    }

    public final wa3 J() {
        wa3 wa3Var = this.publicKey_;
        return wa3Var == null ? wa3.A() : wa3Var;
    }

    public final ky K() {
        return this.q_;
    }

    public final int L() {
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
            return new d13(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n\u0004\n\u0005\n\u0006\n\u0007\n\b\n", new Object[]{"bitField0_", "version_", "publicKey_", "d_", "p_", "q_", "dp_", "dq_", "crt_"});
        }
        if (iQ == 3) {
            return new sa3();
        }
        if (iQ == 4) {
            return new qa3(DEFAULT_INSTANCE);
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
        synchronized (sa3.class) {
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
