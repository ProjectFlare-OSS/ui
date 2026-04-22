package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r8 extends ja1 {
    public static final int AES_CTR_KEY_FORMAT_FIELD_NUMBER = 1;
    private static final r8 DEFAULT_INSTANCE;
    public static final int HMAC_KEY_FORMAT_FIELD_NUMBER = 2;
    private static volatile hq2 PARSER;
    private d9 aesCtrKeyFormat_;
    private int bitField0_;
    private mf1 hmacKeyFormat_;

    static {
        r8 r8Var = new r8();
        DEFAULT_INSTANCE = r8Var;
        ja1.u(r8.class, r8Var);
    }

    public static q8 A() {
        return (q8) DEFAULT_INSTANCE.h();
    }

    public static r8 B(ky kyVar, jy0 jy0Var) {
        return (r8) ja1.s(DEFAULT_INSTANCE, kyVar, jy0Var);
    }

    public static void w(r8 r8Var, d9 d9Var) {
        r8Var.getClass();
        r8Var.aesCtrKeyFormat_ = d9Var;
        r8Var.bitField0_ |= 1;
    }

    public static void x(r8 r8Var, mf1 mf1Var) {
        r8Var.getClass();
        r8Var.hmacKeyFormat_ = mf1Var;
        r8Var.bitField0_ |= 2;
    }

    @Override // defpackage.ja1
    public final Object i(int i) {
        hq2 ga1Var;
        int iQ = nm4.q(i);
        if (iQ == 0) {
            return (byte) 1;
        }
        if (iQ == 2) {
            return new d13(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "aesCtrKeyFormat_", "hmacKeyFormat_"});
        }
        if (iQ == 3) {
            return new r8();
        }
        if (iQ == 4) {
            return new q8(DEFAULT_INSTANCE);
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
        synchronized (r8.class) {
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

    public final d9 y() {
        d9 d9Var = this.aesCtrKeyFormat_;
        return d9Var == null ? d9.y() : d9Var;
    }

    public final mf1 z() {
        mf1 mf1Var = this.hmacKeyFormat_;
        return mf1Var == null ? mf1.y() : mf1Var;
    }
}
