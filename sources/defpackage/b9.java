package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b9 extends ja1 {
    private static final b9 DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile hq2 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int bitField0_;
    private ky keyValue_ = ky.b;
    private f9 params_;
    private int version_;

    static {
        b9 b9Var = new b9();
        DEFAULT_INSTANCE = b9Var;
        ja1.u(b9.class, b9Var);
    }

    public static a9 C() {
        return (a9) DEFAULT_INSTANCE.h();
    }

    public static void w(b9 b9Var, f9 f9Var) {
        b9Var.getClass();
        b9Var.params_ = f9Var;
        b9Var.bitField0_ |= 1;
    }

    public static void x(b9 b9Var, hy hyVar) {
        b9Var.getClass();
        b9Var.keyValue_ = hyVar;
    }

    public static b9 y() {
        return DEFAULT_INSTANCE;
    }

    public final f9 A() {
        f9 f9Var = this.params_;
        return f9Var == null ? f9.x() : f9Var;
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
            return new b9();
        }
        if (iQ == 4) {
            return new a9(DEFAULT_INSTANCE);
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
        synchronized (b9.class) {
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
