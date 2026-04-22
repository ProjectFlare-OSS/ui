package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qh4 extends ja1 {
    private static final qh4 DEFAULT_INSTANCE;
    public static final int PARAMS_FIELD_NUMBER = 3;
    private static volatile hq2 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int bitField0_;
    private th4 params_;
    private int version_;

    static {
        qh4 qh4Var = new qh4();
        DEFAULT_INSTANCE = qh4Var;
        ja1.u(qh4.class, qh4Var);
    }

    public static qh4 A(ky kyVar, jy0 jy0Var) {
        return (qh4) ja1.s(DEFAULT_INSTANCE, kyVar, jy0Var);
    }

    public static void w(qh4 qh4Var, th4 th4Var) {
        qh4Var.getClass();
        qh4Var.params_ = th4Var;
        qh4Var.bitField0_ |= 1;
    }

    public static ph4 z() {
        return (ph4) DEFAULT_INSTANCE.h();
    }

    @Override // defpackage.ja1
    public final Object i(int i) {
        hq2 ga1Var;
        int iQ = nm4.q(i);
        if (iQ == 0) {
            return (byte) 1;
        }
        if (iQ == 2) {
            return new d13(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003ဉ\u0000", new Object[]{"bitField0_", "version_", "params_"});
        }
        if (iQ == 3) {
            return new qh4();
        }
        if (iQ == 4) {
            return new ph4(DEFAULT_INSTANCE);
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
        synchronized (qh4.class) {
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

    public final th4 x() {
        th4 th4Var = this.params_;
        return th4Var == null ? th4.x() : th4Var;
    }

    public final int y() {
        return this.version_;
    }
}
