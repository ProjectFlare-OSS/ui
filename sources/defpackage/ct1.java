package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ct1 extends ja1 {
    private static final ct1 DEFAULT_INSTANCE;
    public static final int DEK_TEMPLATE_FIELD_NUMBER = 2;
    public static final int KEK_URI_FIELD_NUMBER = 1;
    private static volatile hq2 PARSER;
    private int bitField0_;
    private bs1 dekTemplate_;
    private String kekUri_ = "";

    static {
        ct1 ct1Var = new ct1();
        DEFAULT_INSTANCE = ct1Var;
        ja1.u(ct1.class, ct1Var);
    }

    public static bt1 B() {
        return (bt1) DEFAULT_INSTANCE.h();
    }

    public static ct1 C(ky kyVar, jy0 jy0Var) {
        return (ct1) ja1.s(DEFAULT_INSTANCE, kyVar, jy0Var);
    }

    public static void w(ct1 ct1Var, String str) {
        ct1Var.getClass();
        str.getClass();
        ct1Var.kekUri_ = str;
    }

    public static void x(ct1 ct1Var, bs1 bs1Var) {
        ct1Var.getClass();
        bs1Var.getClass();
        ct1Var.dekTemplate_ = bs1Var;
        ct1Var.bitField0_ |= 1;
    }

    public static ct1 y() {
        return DEFAULT_INSTANCE;
    }

    public final String A() {
        return this.kekUri_;
    }

    @Override // defpackage.ja1
    public final Object i(int i) {
        hq2 ga1Var;
        int iQ = nm4.q(i);
        if (iQ == 0) {
            return (byte) 1;
        }
        if (iQ == 2) {
            return new d13(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"bitField0_", "kekUri_", "dekTemplate_"});
        }
        if (iQ == 3) {
            return new ct1();
        }
        if (iQ == 4) {
            return new bt1(DEFAULT_INSTANCE);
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
        synchronized (ct1.class) {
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

    public final bs1 z() {
        bs1 bs1Var = this.dekTemplate_;
        return bs1Var == null ? bs1.z() : bs1Var;
    }
}
