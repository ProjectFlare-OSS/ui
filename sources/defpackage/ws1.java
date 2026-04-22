package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ws1 extends ja1 {
    private static final ws1 DEFAULT_INSTANCE;
    public static final int KEY_URI_FIELD_NUMBER = 1;
    private static volatile hq2 PARSER;
    private String keyUri_ = "";

    static {
        ws1 ws1Var = new ws1();
        DEFAULT_INSTANCE = ws1Var;
        ja1.u(ws1.class, ws1Var);
    }

    public static ws1 A(ky kyVar, jy0 jy0Var) {
        return (ws1) ja1.s(DEFAULT_INSTANCE, kyVar, jy0Var);
    }

    public static void w(ws1 ws1Var, String str) {
        ws1Var.getClass();
        str.getClass();
        ws1Var.keyUri_ = str;
    }

    public static ws1 x() {
        return DEFAULT_INSTANCE;
    }

    public static vs1 z() {
        return (vs1) DEFAULT_INSTANCE.h();
    }

    @Override // defpackage.ja1
    public final Object i(int i) {
        hq2 ga1Var;
        int iQ = nm4.q(i);
        if (iQ == 0) {
            return (byte) 1;
        }
        if (iQ == 2) {
            return new d13(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"keyUri_"});
        }
        if (iQ == 3) {
            return new ws1();
        }
        if (iQ == 4) {
            return new vs1(DEFAULT_INSTANCE);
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
        synchronized (ws1.class) {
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

    public final String y() {
        return this.keyUri_;
    }
}
