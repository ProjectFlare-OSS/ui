package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rs1 extends ja1 {
    private static final rs1 DEFAULT_INSTANCE;
    public static final int KEY_ID_FIELD_NUMBER = 3;
    public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
    private static volatile hq2 PARSER = null;
    public static final int STATUS_FIELD_NUMBER = 2;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    private int keyId_;
    private int outputPrefixType_;
    private int status_;
    private String typeUrl_ = "";

    static {
        rs1 rs1Var = new rs1();
        DEFAULT_INSTANCE = rs1Var;
        ja1.u(rs1.class, rs1Var);
    }

    public static qs1 A() {
        return (qs1) DEFAULT_INSTANCE.h();
    }

    public static void w(rs1 rs1Var, String str) {
        rs1Var.getClass();
        str.getClass();
        rs1Var.typeUrl_ = str;
    }

    public static void x(rs1 rs1Var, ol2 ol2Var) {
        rs1Var.getClass();
        rs1Var.outputPrefixType_ = ol2Var.b();
    }

    public static void y(rs1 rs1Var, zr1 zr1Var) {
        rs1Var.getClass();
        rs1Var.status_ = zr1Var.a();
    }

    public static void z(rs1 rs1Var, int i) {
        rs1Var.keyId_ = i;
    }

    @Override // defpackage.ja1
    public final Object i(int i) {
        hq2 ga1Var;
        int iQ = nm4.q(i);
        if (iQ == 0) {
            return (byte) 1;
        }
        if (iQ == 2) {
            return new d13(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"typeUrl_", "status_", "keyId_", "outputPrefixType_"});
        }
        if (iQ == 3) {
            return new rs1();
        }
        if (iQ == 4) {
            return new qs1(DEFAULT_INSTANCE);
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
        synchronized (rs1.class) {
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
