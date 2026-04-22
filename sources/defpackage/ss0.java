package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ss0 extends ja1 {
    private static final ss0 DEFAULT_INSTANCE;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile hq2 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 3;
    private int bitField0_;
    private ws0 params_;
    private int version_;

    static {
        ss0 ss0Var = new ss0();
        DEFAULT_INSTANCE = ss0Var;
        ja1.u(ss0.class, ss0Var);
    }

    public static void w(ss0 ss0Var, ws0 ws0Var) {
        ss0Var.getClass();
        ss0Var.params_ = ws0Var;
        ss0Var.bitField0_ |= 1;
    }

    public static rs0 y() {
        return (rs0) DEFAULT_INSTANCE.h();
    }

    public static ss0 z(ky kyVar, jy0 jy0Var) {
        return (ss0) ja1.s(DEFAULT_INSTANCE, kyVar, jy0Var);
    }

    @Override // defpackage.ja1
    public final Object i(int i) {
        hq2 ga1Var;
        int iQ = nm4.q(i);
        if (iQ == 0) {
            return (byte) 1;
        }
        if (iQ == 2) {
            return new d13(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0000\u0002ဉ\u0000\u0003\u000b", new Object[]{"bitField0_", "params_", "version_"});
        }
        if (iQ == 3) {
            return new ss0();
        }
        if (iQ == 4) {
            return new rs0(DEFAULT_INSTANCE);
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
        synchronized (ss0.class) {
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

    public final ws0 x() {
        ws0 ws0Var = this.params_;
        return ws0Var == null ? ws0.A() : ws0Var;
    }
}
