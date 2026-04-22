package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zs0 extends ja1 {
    private static final zs0 DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    private static volatile hq2 PARSER = null;
    public static final int PUBLIC_KEY_FIELD_NUMBER = 2;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int bitField0_;
    private ky keyValue_ = ky.b;
    private dt0 publicKey_;
    private int version_;

    static {
        zs0 zs0Var = new zs0();
        DEFAULT_INSTANCE = zs0Var;
        ja1.u(zs0.class, zs0Var);
    }

    public static xs0 B() {
        return (xs0) DEFAULT_INSTANCE.h();
    }

    public static zs0 C(ky kyVar, jy0 jy0Var) {
        return (zs0) ja1.s(DEFAULT_INSTANCE, kyVar, jy0Var);
    }

    public static hq2 D() {
        return DEFAULT_INSTANCE.l();
    }

    public static void w(zs0 zs0Var, dt0 dt0Var) {
        zs0Var.getClass();
        zs0Var.publicKey_ = dt0Var;
        zs0Var.bitField0_ |= 1;
    }

    public static void x(zs0 zs0Var, hy hyVar) {
        zs0Var.getClass();
        zs0Var.keyValue_ = hyVar;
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
            return new d13(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"bitField0_", "version_", "publicKey_", "keyValue_"});
        }
        if (iQ == 3) {
            return new zs0();
        }
        if (iQ == 4) {
            return new xs0(DEFAULT_INSTANCE);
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
        synchronized (zs0.class) {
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

    public final ky y() {
        return this.keyValue_;
    }

    public final dt0 z() {
        dt0 dt0Var = this.publicKey_;
        return dt0Var == null ? dt0.z() : dt0Var;
    }
}
