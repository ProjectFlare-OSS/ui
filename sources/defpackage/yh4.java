package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yh4 extends ja1 {
    private static final yh4 DEFAULT_INSTANCE;
    private static volatile hq2 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int version_;

    static {
        yh4 yh4Var = new yh4();
        DEFAULT_INSTANCE = yh4Var;
        ja1.u(yh4.class, yh4Var);
    }

    public static yh4 w() {
        return DEFAULT_INSTANCE;
    }

    public static yh4 y(ky kyVar, jy0 jy0Var) {
        return (yh4) ja1.s(DEFAULT_INSTANCE, kyVar, jy0Var);
    }

    @Override // defpackage.ja1
    public final Object i(int i) {
        hq2 ga1Var;
        int iQ = nm4.q(i);
        if (iQ == 0) {
            return (byte) 1;
        }
        if (iQ == 2) {
            return new d13(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"version_"});
        }
        if (iQ == 3) {
            return new yh4();
        }
        if (iQ == 4) {
            return new u00(DEFAULT_INSTANCE, 4);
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
        synchronized (yh4.class) {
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

    public final int x() {
        return this.version_;
    }
}
