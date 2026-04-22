package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pa3 extends ja1 {
    private static final pa3 DEFAULT_INSTANCE;
    public static final int MGF1_HASH_FIELD_NUMBER = 2;
    private static volatile hq2 PARSER = null;
    public static final int SALT_LENGTH_FIELD_NUMBER = 3;
    public static final int SIG_HASH_FIELD_NUMBER = 1;
    private int mgf1Hash_;
    private int saltLength_;
    private int sigHash_;

    static {
        pa3 pa3Var = new pa3();
        DEFAULT_INSTANCE = pa3Var;
        ja1.u(pa3.class, pa3Var);
    }

    public static oa3 D() {
        return (oa3) DEFAULT_INSTANCE.h();
    }

    public static void w(pa3 pa3Var, zd1 zd1Var) {
        pa3Var.getClass();
        pa3Var.sigHash_ = zd1Var.b();
    }

    public static void x(pa3 pa3Var, zd1 zd1Var) {
        pa3Var.getClass();
        pa3Var.mgf1Hash_ = zd1Var.b();
    }

    public static void y(pa3 pa3Var, int i) {
        pa3Var.saltLength_ = i;
    }

    public static pa3 z() {
        return DEFAULT_INSTANCE;
    }

    public final zd1 A() {
        zd1 zd1VarA = zd1.a(this.mgf1Hash_);
        return zd1VarA == null ? zd1.UNRECOGNIZED : zd1VarA;
    }

    public final int B() {
        return this.saltLength_;
    }

    public final zd1 C() {
        zd1 zd1VarA = zd1.a(this.sigHash_);
        return zd1VarA == null ? zd1.UNRECOGNIZED : zd1VarA;
    }

    @Override // defpackage.ja1
    public final Object i(int i) {
        hq2 ga1Var;
        int iQ = nm4.q(i);
        if (iQ == 0) {
            return (byte) 1;
        }
        if (iQ == 2) {
            return new d13(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u0003\u0004", new Object[]{"sigHash_", "mgf1Hash_", "saltLength_"});
        }
        if (iQ == 3) {
            return new pa3();
        }
        if (iQ == 4) {
            return new oa3(DEFAULT_INSTANCE);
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
        synchronized (pa3.class) {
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
