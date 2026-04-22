package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ks1 extends ja1 {
    private static final ks1 DEFAULT_INSTANCE;
    public static final int KEY_DATA_FIELD_NUMBER = 1;
    public static final int KEY_ID_FIELD_NUMBER = 3;
    public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
    private static volatile hq2 PARSER = null;
    public static final int STATUS_FIELD_NUMBER = 2;
    private int bitField0_;
    private kr1 keyData_;
    private int keyId_;
    private int outputPrefixType_;
    private int status_;

    static {
        ks1 ks1Var = new ks1();
        DEFAULT_INSTANCE = ks1Var;
        ja1.u(ks1.class, ks1Var);
    }

    public static js1 F() {
        return (js1) DEFAULT_INSTANCE.h();
    }

    public static void w(ks1 ks1Var, kr1 kr1Var) {
        ks1Var.getClass();
        ks1Var.keyData_ = kr1Var;
        ks1Var.bitField0_ |= 1;
    }

    public static void x(ks1 ks1Var, ol2 ol2Var) {
        ks1Var.getClass();
        ks1Var.outputPrefixType_ = ol2Var.b();
    }

    public static void y(ks1 ks1Var, zr1 zr1Var) {
        ks1Var.getClass();
        ks1Var.status_ = zr1Var.a();
    }

    public static void z(ks1 ks1Var, int i) {
        ks1Var.keyId_ = i;
    }

    public final kr1 A() {
        kr1 kr1Var = this.keyData_;
        return kr1Var == null ? kr1.z() : kr1Var;
    }

    public final int B() {
        return this.keyId_;
    }

    public final ol2 C() {
        ol2 ol2VarA = ol2.a(this.outputPrefixType_);
        return ol2VarA == null ? ol2.UNRECOGNIZED : ol2VarA;
    }

    public final zr1 D() {
        int i = this.status_;
        zr1 zr1Var = i != 0 ? i != 1 ? i != 2 ? i != 3 ? null : zr1.DESTROYED : zr1.DISABLED : zr1.ENABLED : zr1.UNKNOWN_STATUS;
        return zr1Var == null ? zr1.UNRECOGNIZED : zr1Var;
    }

    public final boolean E() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.ja1
    public final Object i(int i) {
        hq2 ga1Var;
        int iQ = nm4.q(i);
        if (iQ == 0) {
            return (byte) 1;
        }
        if (iQ == 2) {
            return new d13(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\u000b\u0004\f", new Object[]{"bitField0_", "keyData_", "status_", "keyId_", "outputPrefixType_"});
        }
        if (iQ == 3) {
            return new ks1();
        }
        if (iQ == 4) {
            return new js1(DEFAULT_INSTANCE);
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
        synchronized (ks1.class) {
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
