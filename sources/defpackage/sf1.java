package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sf1 extends ja1 {
    private static final sf1 DEFAULT_INSTANCE;
    public static final int HASH_FIELD_NUMBER = 1;
    private static volatile hq2 PARSER = null;
    public static final int TAG_SIZE_FIELD_NUMBER = 2;
    private int hash_;
    private int tagSize_;

    static {
        sf1 sf1Var = new sf1();
        DEFAULT_INSTANCE = sf1Var;
        ja1.u(sf1.class, sf1Var);
    }

    public static rf1 B() {
        return (rf1) DEFAULT_INSTANCE.h();
    }

    public static void w(sf1 sf1Var, zd1 zd1Var) {
        sf1Var.getClass();
        sf1Var.hash_ = zd1Var.b();
    }

    public static void x(sf1 sf1Var, int i) {
        sf1Var.tagSize_ = i;
    }

    public static sf1 y() {
        return DEFAULT_INSTANCE;
    }

    public final int A() {
        return this.tagSize_;
    }

    @Override // defpackage.ja1
    public final Object i(int i) {
        hq2 ga1Var;
        int iQ = nm4.q(i);
        if (iQ == 0) {
            return (byte) 1;
        }
        if (iQ == 2) {
            return new d13(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b", new Object[]{"hash_", "tagSize_"});
        }
        if (iQ == 3) {
            return new sf1();
        }
        if (iQ == 4) {
            return new rf1(DEFAULT_INSTANCE);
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
        synchronized (sf1.class) {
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

    public final zd1 z() {
        zd1 zd1VarA = zd1.a(this.hash_);
        return zd1VarA == null ? zd1.UNRECOGNIZED : zd1VarA;
    }
}
