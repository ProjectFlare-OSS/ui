package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bs1 extends ja1 {
    private static final bs1 DEFAULT_INSTANCE;
    public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 3;
    private static volatile hq2 PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int outputPrefixType_;
    private String typeUrl_ = "";
    private ky value_ = ky.b;

    static {
        bs1 bs1Var = new bs1();
        DEFAULT_INSTANCE = bs1Var;
        ja1.u(bs1.class, bs1Var);
    }

    public static as1 D() {
        return (as1) DEFAULT_INSTANCE.h();
    }

    public static bs1 E(byte[] bArr, jy0 jy0Var) {
        return (bs1) ja1.t(DEFAULT_INSTANCE, bArr, jy0Var);
    }

    public static void w(bs1 bs1Var, String str) {
        bs1Var.getClass();
        str.getClass();
        bs1Var.typeUrl_ = str;
    }

    public static void x(bs1 bs1Var, ky kyVar) {
        bs1Var.getClass();
        kyVar.getClass();
        bs1Var.value_ = kyVar;
    }

    public static void y(bs1 bs1Var, ol2 ol2Var) {
        bs1Var.getClass();
        bs1Var.outputPrefixType_ = ol2Var.b();
    }

    public static bs1 z() {
        return DEFAULT_INSTANCE;
    }

    public final ol2 A() {
        ol2 ol2VarA = ol2.a(this.outputPrefixType_);
        return ol2VarA == null ? ol2.UNRECOGNIZED : ol2VarA;
    }

    public final String B() {
        return this.typeUrl_;
    }

    public final ky C() {
        return this.value_;
    }

    @Override // defpackage.ja1
    public final Object i(int i) {
        hq2 ga1Var;
        int iQ = nm4.q(i);
        if (iQ == 0) {
            return (byte) 1;
        }
        if (iQ == 2) {
            return new d13(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"typeUrl_", "value_", "outputPrefixType_"});
        }
        if (iQ == 3) {
            return new bs1();
        }
        if (iQ == 4) {
            return new as1(DEFAULT_INSTANCE);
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
        synchronized (bs1.class) {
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
