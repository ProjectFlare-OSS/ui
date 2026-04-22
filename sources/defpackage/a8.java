package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a8 extends ja1 {
    private static final a8 DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 3;
    private static volatile hq2 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int bitField0_;
    private ky keyValue_ = ky.b;
    private j8 params_;
    private int version_;

    static {
        a8 a8Var = new a8();
        DEFAULT_INSTANCE = a8Var;
        ja1.u(a8.class, a8Var);
    }

    public static z7 B() {
        return (z7) DEFAULT_INSTANCE.h();
    }

    public static a8 C(ky kyVar, jy0 jy0Var) {
        return (a8) ja1.s(DEFAULT_INSTANCE, kyVar, jy0Var);
    }

    public static hq2 D() {
        return DEFAULT_INSTANCE.l();
    }

    public static void w(a8 a8Var, hy hyVar) {
        a8Var.getClass();
        a8Var.keyValue_ = hyVar;
    }

    public static void x(a8 a8Var, j8 j8Var) {
        a8Var.getClass();
        a8Var.params_ = j8Var;
        a8Var.bitField0_ |= 1;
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
            return new d13(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003ဉ\u0000", new Object[]{"bitField0_", "version_", "keyValue_", "params_"});
        }
        if (iQ == 3) {
            return new a8();
        }
        if (iQ == 4) {
            return new z7(DEFAULT_INSTANCE);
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
        synchronized (a8.class) {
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

    public final j8 z() {
        j8 j8Var = this.params_;
        return j8Var == null ? j8.x() : j8Var;
    }
}
