package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ha extends ja1 {
    private static final ha DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 2;
    private static volatile hq2 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int keySize_;
    private int version_;

    static {
        ha haVar = new ha();
        DEFAULT_INSTANCE = haVar;
        ja1.u(ha.class, haVar);
    }

    public static ha A(ky kyVar, jy0 jy0Var) {
        return (ha) ja1.s(DEFAULT_INSTANCE, kyVar, jy0Var);
    }

    public static void w(ha haVar, int i) {
        haVar.keySize_ = i;
    }

    public static ga z() {
        return (ga) DEFAULT_INSTANCE.h();
    }

    @Override // defpackage.ja1
    public final Object i(int i) {
        hq2 ga1Var;
        int iQ = nm4.q(i);
        if (iQ == 0) {
            return (byte) 1;
        }
        if (iQ == 2) {
            return new d13(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"version_", "keySize_"});
        }
        if (iQ == 3) {
            return new ha();
        }
        if (iQ == 4) {
            return new ga(DEFAULT_INSTANCE);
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
        synchronized (ha.class) {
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
        return this.keySize_;
    }

    public final int y() {
        return this.version_;
    }
}
