package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mf1 extends ja1 {
    private static final mf1 DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 1;
    private static volatile hq2 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 3;
    private int bitField0_;
    private int keySize_;
    private sf1 params_;
    private int version_;

    static {
        mf1 mf1Var = new mf1();
        DEFAULT_INSTANCE = mf1Var;
        ja1.u(mf1.class, mf1Var);
    }

    public static lf1 C() {
        return (lf1) DEFAULT_INSTANCE.h();
    }

    public static mf1 D(ky kyVar, jy0 jy0Var) {
        return (mf1) ja1.s(DEFAULT_INSTANCE, kyVar, jy0Var);
    }

    public static void w(mf1 mf1Var, sf1 sf1Var) {
        mf1Var.getClass();
        mf1Var.params_ = sf1Var;
        mf1Var.bitField0_ |= 1;
    }

    public static void x(mf1 mf1Var, int i) {
        mf1Var.keySize_ = i;
    }

    public static mf1 y() {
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
            return new d13(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b\u0003\u000b", new Object[]{"bitField0_", "params_", "keySize_", "version_"});
        }
        if (iQ == 3) {
            return new mf1();
        }
        if (iQ == 4) {
            return new lf1(DEFAULT_INSTANCE);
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
        synchronized (mf1.class) {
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

    public final int z() {
        return this.keySize_;
    }
}
