package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jf1 extends ja1 {
    private static final jf1 DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile hq2 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int bitField0_;
    private ky keyValue_ = ky.b;
    private sf1 params_;
    private int version_;

    static {
        jf1 jf1Var = new jf1();
        DEFAULT_INSTANCE = jf1Var;
        ja1.u(jf1.class, jf1Var);
    }

    public static if1 C() {
        return (if1) DEFAULT_INSTANCE.h();
    }

    public static jf1 D(ky kyVar, jy0 jy0Var) {
        return (jf1) ja1.s(DEFAULT_INSTANCE, kyVar, jy0Var);
    }

    public static hq2 E() {
        return DEFAULT_INSTANCE.l();
    }

    public static void w(jf1 jf1Var, sf1 sf1Var) {
        jf1Var.getClass();
        jf1Var.params_ = sf1Var;
        jf1Var.bitField0_ |= 1;
    }

    public static void x(jf1 jf1Var, hy hyVar) {
        jf1Var.getClass();
        jf1Var.keyValue_ = hyVar;
    }

    public static jf1 y() {
        return DEFAULT_INSTANCE;
    }

    public final sf1 A() {
        sf1 sf1Var = this.params_;
        return sf1Var == null ? sf1.y() : sf1Var;
    }

    public final int B() {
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
            return new d13(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"bitField0_", "version_", "params_", "keyValue_"});
        }
        if (iQ == 3) {
            return new jf1();
        }
        if (iQ == 4) {
            return new if1(DEFAULT_INSTANCE);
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
        synchronized (jf1.class) {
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

    public final ky z() {
        return this.keyValue_;
    }
}
