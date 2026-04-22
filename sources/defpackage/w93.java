package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w93 extends ja1 {
    private static final w93 DEFAULT_INSTANCE;
    public static final int HASH_TYPE_FIELD_NUMBER = 1;
    private static volatile hq2 PARSER;
    private int hashType_;

    static {
        w93 w93Var = new w93();
        DEFAULT_INSTANCE = w93Var;
        ja1.u(w93.class, w93Var);
    }

    public static void w(w93 w93Var, zd1 zd1Var) {
        w93Var.getClass();
        w93Var.hashType_ = zd1Var.b();
    }

    public static w93 x() {
        return DEFAULT_INSTANCE;
    }

    public static v93 z() {
        return (v93) DEFAULT_INSTANCE.h();
    }

    @Override // defpackage.ja1
    public final Object i(int i) {
        hq2 ga1Var;
        int iQ = nm4.q(i);
        if (iQ == 0) {
            return (byte) 1;
        }
        if (iQ == 2) {
            return new d13(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"hashType_"});
        }
        if (iQ == 3) {
            return new w93();
        }
        if (iQ == 4) {
            return new v93(DEFAULT_INSTANCE);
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
        synchronized (w93.class) {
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

    public final zd1 y() {
        zd1 zd1VarA = zd1.a(this.hashType_);
        return zd1VarA == null ? zd1.UNRECOGNIZED : zd1VarA;
    }
}
