package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class st0 extends ja1 {
    private static final st0 DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 2;
    private static volatile hq2 PARSER = null;
    public static final int PUBLIC_KEY_FIELD_NUMBER = 3;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int bitField0_;
    private ky keyValue_ = ky.b;
    private xt0 publicKey_;
    private int version_;

    static {
        st0 st0Var = new st0();
        DEFAULT_INSTANCE = st0Var;
        ja1.u(st0.class, st0Var);
    }

    public static qt0 B() {
        return (qt0) DEFAULT_INSTANCE.h();
    }

    public static st0 C(ky kyVar, jy0 jy0Var) {
        return (st0) ja1.s(DEFAULT_INSTANCE, kyVar, jy0Var);
    }

    public static hq2 D() {
        return DEFAULT_INSTANCE.l();
    }

    public static void w(st0 st0Var, hy hyVar) {
        st0Var.getClass();
        st0Var.keyValue_ = hyVar;
    }

    public static void x(st0 st0Var, xt0 xt0Var) {
        st0Var.getClass();
        st0Var.publicKey_ = xt0Var;
        st0Var.bitField0_ |= 1;
    }

    public final int A() {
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
            return new d13(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003ဉ\u0000", new Object[]{"bitField0_", "version_", "keyValue_", "publicKey_"});
        }
        if (iQ == 3) {
            return new st0();
        }
        if (iQ == 4) {
            return new qt0(DEFAULT_INSTANCE);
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
        synchronized (st0.class) {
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

    public final ky y() {
        return this.keyValue_;
    }

    public final xt0 z() {
        xt0 xt0Var = this.publicKey_;
        return xt0Var == null ? xt0.x() : xt0Var;
    }
}
