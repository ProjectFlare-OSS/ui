package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ss1 extends ja1 {
    private static final ss1 DEFAULT_INSTANCE;
    public static final int KEY_INFO_FIELD_NUMBER = 2;
    private static volatile hq2 PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private jm1 keyInfo_ = ry2.e;
    private int primaryKeyId_;

    static {
        ss1 ss1Var = new ss1();
        DEFAULT_INSTANCE = ss1Var;
        ja1.u(ss1.class, ss1Var);
    }

    public static void w(ss1 ss1Var, int i) {
        ss1Var.primaryKeyId_ = i;
    }

    public static void x(ss1 ss1Var, rs1 rs1Var) {
        ss1Var.getClass();
        jm1 jm1Var = ss1Var.keyInfo_;
        if (!((e2) jm1Var).a) {
            ss1Var.keyInfo_ = jm1Var.n(jm1Var.size() * 2);
        }
        ss1Var.keyInfo_.add(rs1Var);
    }

    public static ps1 y() {
        return (ps1) DEFAULT_INSTANCE.h();
    }

    @Override // defpackage.ja1
    public final Object i(int i) {
        hq2 ga1Var;
        int iQ = nm4.q(i);
        if (iQ == 0) {
            return (byte) 1;
        }
        if (iQ == 2) {
            return new d13(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "keyInfo_", rs1.class});
        }
        if (iQ == 3) {
            return new ss1();
        }
        if (iQ == 4) {
            return new ps1(DEFAULT_INSTANCE);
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
        synchronized (ss1.class) {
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
}
