package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ls1 extends ja1 {
    private static final ls1 DEFAULT_INSTANCE;
    public static final int KEY_FIELD_NUMBER = 2;
    private static volatile hq2 PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private jm1 key_ = ry2.e;
    private int primaryKeyId_;

    static {
        ls1 ls1Var = new ls1();
        DEFAULT_INSTANCE = ls1Var;
        ja1.u(ls1.class, ls1Var);
    }

    public static is1 C() {
        return (is1) DEFAULT_INSTANCE.h();
    }

    public static ls1 D(byte[] bArr, jy0 jy0Var) {
        return (ls1) ja1.t(DEFAULT_INSTANCE, bArr, jy0Var);
    }

    public static void w(ls1 ls1Var, int i) {
        ls1Var.primaryKeyId_ = i;
    }

    public static void x(ls1 ls1Var, ks1 ks1Var) {
        ls1Var.getClass();
        jm1 jm1Var = ls1Var.key_;
        if (!((e2) jm1Var).a) {
            ls1Var.key_ = jm1Var.n(jm1Var.size() * 2);
        }
        ls1Var.key_.add(ks1Var);
    }

    public final jm1 A() {
        return this.key_;
    }

    public final int B() {
        return this.primaryKeyId_;
    }

    @Override // defpackage.ja1
    public final Object i(int i) {
        hq2 ga1Var;
        int iQ = nm4.q(i);
        if (iQ == 0) {
            return (byte) 1;
        }
        if (iQ == 2) {
            return new d13(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "key_", ks1.class});
        }
        if (iQ == 3) {
            return new ls1();
        }
        if (iQ == 4) {
            return new is1(DEFAULT_INSTANCE);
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
        synchronized (ls1.class) {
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

    public final ks1 y(int i) {
        return (ks1) this.key_.get(i);
    }

    public final int z() {
        return this.key_.size();
    }
}
