package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i9 extends ja1 {
    private static final i9 DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile hq2 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int bitField0_;
    private ky keyValue_ = ky.b;
    private q9 params_;
    private int version_;

    static {
        i9 i9Var = new i9();
        DEFAULT_INSTANCE = i9Var;
        ja1.u(i9.class, i9Var);
    }

    public static h9 B() {
        return (h9) DEFAULT_INSTANCE.h();
    }

    public static i9 C(ky kyVar, jy0 jy0Var) {
        return (i9) ja1.s(DEFAULT_INSTANCE, kyVar, jy0Var);
    }

    public static hq2 D() {
        return DEFAULT_INSTANCE.l();
    }

    public static void w(i9 i9Var, q9 q9Var) {
        i9Var.getClass();
        i9Var.params_ = q9Var;
        i9Var.bitField0_ |= 1;
    }

    public static void x(i9 i9Var, hy hyVar) {
        i9Var.getClass();
        i9Var.keyValue_ = hyVar;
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
            return new d13(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"bitField0_", "version_", "params_", "keyValue_"});
        }
        if (iQ == 3) {
            return new i9();
        }
        if (iQ == 4) {
            return new h9(DEFAULT_INSTANCE);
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
        synchronized (i9.class) {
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

    public final q9 z() {
        q9 q9Var = this.params_;
        return q9Var == null ? q9.x() : q9Var;
    }
}
