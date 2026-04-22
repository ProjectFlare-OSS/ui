package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nh4 extends ja1 {
    private static final nh4 DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile hq2 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int bitField0_;
    private ky keyValue_ = ky.b;
    private th4 params_;
    private int version_;

    static {
        nh4 nh4Var = new nh4();
        DEFAULT_INSTANCE = nh4Var;
        ja1.u(nh4.class, nh4Var);
    }

    public static mh4 B() {
        return (mh4) DEFAULT_INSTANCE.h();
    }

    public static nh4 C(ky kyVar, jy0 jy0Var) {
        return (nh4) ja1.s(DEFAULT_INSTANCE, kyVar, jy0Var);
    }

    public static void w(nh4 nh4Var, th4 th4Var) {
        nh4Var.getClass();
        nh4Var.params_ = th4Var;
        nh4Var.bitField0_ |= 1;
    }

    public static void x(nh4 nh4Var, hy hyVar) {
        nh4Var.getClass();
        nh4Var.keyValue_ = hyVar;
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
            return new nh4();
        }
        if (iQ == 4) {
            return new mh4(DEFAULT_INSTANCE);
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
        synchronized (nh4.class) {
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

    public final th4 z() {
        th4 th4Var = this.params_;
        return th4Var == null ? th4.x() : th4Var;
    }
}
