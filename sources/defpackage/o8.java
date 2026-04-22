package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class o8 extends ja1 {
    public static final int AES_CTR_KEY_FIELD_NUMBER = 2;
    private static final o8 DEFAULT_INSTANCE;
    public static final int HMAC_KEY_FIELD_NUMBER = 3;
    private static volatile hq2 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private b9 aesCtrKey_;
    private int bitField0_;
    private jf1 hmacKey_;
    private int version_;

    static {
        o8 o8Var = new o8();
        DEFAULT_INSTANCE = o8Var;
        ja1.u(o8.class, o8Var);
    }

    public static n8 B() {
        return (n8) DEFAULT_INSTANCE.h();
    }

    public static o8 C(ky kyVar, jy0 jy0Var) {
        return (o8) ja1.s(DEFAULT_INSTANCE, kyVar, jy0Var);
    }

    public static hq2 D() {
        return DEFAULT_INSTANCE.l();
    }

    public static void w(o8 o8Var, b9 b9Var) {
        o8Var.getClass();
        o8Var.aesCtrKey_ = b9Var;
        o8Var.bitField0_ |= 1;
    }

    public static void x(o8 o8Var, jf1 jf1Var) {
        o8Var.getClass();
        o8Var.hmacKey_ = jf1Var;
        o8Var.bitField0_ |= 2;
    }

    public final int A() {
        return this.version_;
    }

    @Override // defpackage.ja1
    public final Object i(int i) {
        hq2 ga1Var;
        int iQ = nm4.q(i);
        if (iQ == 0) {
            return (byte) 1;
        }
        if (iQ == 2) {
            return new d13(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"bitField0_", "version_", "aesCtrKey_", "hmacKey_"});
        }
        if (iQ == 3) {
            return new o8();
        }
        if (iQ == 4) {
            return new n8(DEFAULT_INSTANCE);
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
        synchronized (o8.class) {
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

    public final b9 y() {
        b9 b9Var = this.aesCtrKey_;
        return b9Var == null ? b9.y() : b9Var;
    }

    public final jf1 z() {
        jf1 jf1Var = this.hmacKey_;
        return jf1Var == null ? jf1.y() : jf1Var;
    }
}
