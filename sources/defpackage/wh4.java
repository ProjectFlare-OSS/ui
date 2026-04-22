package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wh4 extends ja1 {
    private static final wh4 DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    private static volatile hq2 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private ky keyValue_ = ky.b;
    private int version_;

    static {
        wh4 wh4Var = new wh4();
        DEFAULT_INSTANCE = wh4Var;
        ja1.u(wh4.class, wh4Var);
    }

    public static wh4 A(ky kyVar, jy0 jy0Var) {
        return (wh4) ja1.s(DEFAULT_INSTANCE, kyVar, jy0Var);
    }

    public static hq2 B() {
        return DEFAULT_INSTANCE.l();
    }

    public static void w(wh4 wh4Var, hy hyVar) {
        wh4Var.getClass();
        wh4Var.keyValue_ = hyVar;
    }

    public static vh4 z() {
        return (vh4) DEFAULT_INSTANCE.h();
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
            return new wh4();
        }
        if (iQ == 4) {
            return new vh4(DEFAULT_INSTANCE);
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
        synchronized (wh4.class) {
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
