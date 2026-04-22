package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kr1 extends ja1 {
    private static final kr1 DEFAULT_INSTANCE;
    public static final int KEY_MATERIAL_TYPE_FIELD_NUMBER = 3;
    private static volatile hq2 PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int keyMaterialType_;
    private String typeUrl_ = "";
    private ky value_ = ky.b;

    static {
        kr1 kr1Var = new kr1();
        DEFAULT_INSTANCE = kr1Var;
        ja1.u(kr1.class, kr1Var);
    }

    public static ir1 D() {
        return (ir1) DEFAULT_INSTANCE.h();
    }

    public static void w(kr1 kr1Var, String str) {
        kr1Var.getClass();
        str.getClass();
        kr1Var.typeUrl_ = str;
    }

    public static void x(kr1 kr1Var, ky kyVar) {
        kr1Var.getClass();
        kyVar.getClass();
        kr1Var.value_ = kyVar;
    }

    public static void y(kr1 kr1Var, jr1 jr1Var) {
        kr1Var.getClass();
        if (jr1Var != jr1.UNRECOGNIZED) {
            kr1Var.keyMaterialType_ = jr1Var.a;
        } else {
            xw.l("Can't get the number of an unknown enum value.");
        }
    }

    public static kr1 z() {
        return DEFAULT_INSTANCE;
    }

    public final jr1 A() {
        int i = this.keyMaterialType_;
        jr1 jr1Var = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? null : jr1.REMOTE : jr1.ASYMMETRIC_PUBLIC : jr1.ASYMMETRIC_PRIVATE : jr1.SYMMETRIC : jr1.UNKNOWN_KEYMATERIAL;
        return jr1Var == null ? jr1.UNRECOGNIZED : jr1Var;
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
            return new d13(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"typeUrl_", "value_", "keyMaterialType_"});
        }
        if (iQ == 3) {
            return new kr1();
        }
        if (iQ == 4) {
            return new ir1(DEFAULT_INSTANCE);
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
        synchronized (kr1.class) {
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
