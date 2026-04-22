package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ws0 extends ja1 {
    public static final int CURVE_FIELD_NUMBER = 2;
    private static final ws0 DEFAULT_INSTANCE;
    public static final int ENCODING_FIELD_NUMBER = 3;
    public static final int HASH_TYPE_FIELD_NUMBER = 1;
    private static volatile hq2 PARSER;
    private int curve_;
    private int encoding_;
    private int hashType_;

    static {
        ws0 ws0Var = new ws0();
        DEFAULT_INSTANCE = ws0Var;
        ja1.u(ws0.class, ws0Var);
    }

    public static ws0 A() {
        return DEFAULT_INSTANCE;
    }

    public static vs0 D() {
        return (vs0) DEFAULT_INSTANCE.h();
    }

    public static void w(ws0 ws0Var, zd1 zd1Var) {
        ws0Var.getClass();
        ws0Var.hashType_ = zd1Var.b();
    }

    public static void x(ws0 ws0Var, su0 su0Var) {
        ws0Var.getClass();
        ws0Var.curve_ = su0Var.a();
    }

    public static void y(ws0 ws0Var, gt0 gt0Var) {
        ws0Var.getClass();
        ws0Var.encoding_ = gt0Var.a();
    }

    public final gt0 B() {
        int i = this.encoding_;
        gt0 gt0Var = i != 0 ? i != 1 ? i != 2 ? null : gt0.DER : gt0.IEEE_P1363 : gt0.UNKNOWN_ENCODING;
        return gt0Var == null ? gt0.UNRECOGNIZED : gt0Var;
    }

    public final zd1 C() {
        zd1 zd1VarA = zd1.a(this.hashType_);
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
            return new d13(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u0003\f", new Object[]{"hashType_", "curve_", "encoding_"});
        }
        if (iQ == 3) {
            return new ws0();
        }
        if (iQ == 4) {
            return new vs0(DEFAULT_INSTANCE);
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
        synchronized (ws0.class) {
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

    public final su0 z() {
        int i = this.curve_;
        su0 su0Var = i != 0 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? null : su0.CURVE25519 : su0.NIST_P521 : su0.NIST_P384 : su0.NIST_P256 : su0.UNKNOWN_CURVE;
        return su0Var == null ? su0.UNRECOGNIZED : su0Var;
    }
}
