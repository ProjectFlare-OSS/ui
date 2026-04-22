package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class at1 extends ja1 {
    private static final at1 DEFAULT_INSTANCE;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile hq2 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int bitField0_;
    private ct1 params_;
    private int version_;

    static {
        at1 at1Var = new at1();
        DEFAULT_INSTANCE = at1Var;
        ja1.u(at1.class, at1Var);
    }

    public static at1 A(ky kyVar, jy0 jy0Var) {
        return (at1) ja1.s(DEFAULT_INSTANCE, kyVar, jy0Var);
    }

    public static hq2 B() {
        return DEFAULT_INSTANCE.l();
    }

    public static void w(at1 at1Var, ct1 ct1Var) {
        at1Var.getClass();
        at1Var.params_ = ct1Var;
        at1Var.bitField0_ |= 1;
    }

    public static zs1 z() {
        return (zs1) DEFAULT_INSTANCE.h();
    }

    @Override // defpackage.ja1
    public final Object i(int i) {
        hq2 ga1Var;
        int iQ = nm4.q(i);
        if (iQ == 0) {
            return (byte) 1;
        }
        if (iQ == 2) {
            return new d13(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"bitField0_", "version_", "params_"});
        }
        if (iQ == 3) {
            return new at1();
        }
        if (iQ == 4) {
            return new zs1(DEFAULT_INSTANCE);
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
        synchronized (at1.class) {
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

    public final ct1 x() {
        ct1 ct1Var = this.params_;
        return ct1Var == null ? ct1.y() : ct1Var;
    }

    public final int y() {
        return this.version_;
    }
}
