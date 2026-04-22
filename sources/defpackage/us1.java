package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class us1 extends ja1 {
    private static final us1 DEFAULT_INSTANCE;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile hq2 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int bitField0_;
    private ws1 params_;
    private int version_;

    static {
        us1 us1Var = new us1();
        DEFAULT_INSTANCE = us1Var;
        ja1.u(us1.class, us1Var);
    }

    public static us1 A(ky kyVar, jy0 jy0Var) {
        return (us1) ja1.s(DEFAULT_INSTANCE, kyVar, jy0Var);
    }

    public static hq2 B() {
        return DEFAULT_INSTANCE.l();
    }

    public static void w(us1 us1Var, ws1 ws1Var) {
        us1Var.getClass();
        us1Var.params_ = ws1Var;
        us1Var.bitField0_ |= 1;
    }

    public static ts1 z() {
        return (ts1) DEFAULT_INSTANCE.h();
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
            return new us1();
        }
        if (iQ == 4) {
            return new ts1(DEFAULT_INSTANCE);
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
        synchronized (us1.class) {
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

    public final ws1 x() {
        ws1 ws1Var = this.params_;
        return ws1Var == null ? ws1.x() : ws1Var;
    }

    public final int y() {
        return this.version_;
    }
}
