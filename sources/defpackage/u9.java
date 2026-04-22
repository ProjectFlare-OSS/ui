package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u9 extends ja1 {
    private static final u9 DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    private static volatile hq2 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private ky keyValue_ = ky.b;
    private int version_;

    static {
        u9 u9Var = new u9();
        DEFAULT_INSTANCE = u9Var;
        ja1.u(u9.class, u9Var);
    }

    public static u9 A(ky kyVar, jy0 jy0Var) {
        return (u9) ja1.s(DEFAULT_INSTANCE, kyVar, jy0Var);
    }

    public static hq2 B() {
        return DEFAULT_INSTANCE.l();
    }

    public static void w(u9 u9Var, hy hyVar) {
        u9Var.getClass();
        u9Var.keyValue_ = hyVar;
    }

    public static t9 z() {
        return (t9) DEFAULT_INSTANCE.h();
    }

    @Override // defpackage.ja1
    public final Object i(int i) {
        hq2 ga1Var;
        int iQ = nm4.q(i);
        if (iQ == 0) {
            return (byte) 1;
        }
        if (iQ == 2) {
            return new d13(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"version_", "keyValue_"});
        }
        if (iQ == 3) {
            return new u9();
        }
        if (iQ == 4) {
            return new t9(DEFAULT_INSTANCE);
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
        synchronized (u9.class) {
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

    public final ky x() {
        return this.keyValue_;
    }

    public final int y() {
        return this.version_;
    }
}
