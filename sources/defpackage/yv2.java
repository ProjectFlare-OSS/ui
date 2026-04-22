package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yv2 extends la1 {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final yv2 DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile iq2 PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    static {
        yv2 yv2Var = new yv2();
        DEFAULT_INSTANCE = yv2Var;
        la1.j(yv2.class, yv2Var);
    }

    public static xv2 D() {
        return (xv2) ((fa1) DEFAULT_INSTANCE.c(5));
    }

    public static void l(yv2 yv2Var, long j) {
        yv2Var.valueCase_ = 4;
        yv2Var.value_ = Long.valueOf(j);
    }

    public static void m(yv2 yv2Var, String str) {
        yv2Var.getClass();
        yv2Var.valueCase_ = 5;
        yv2Var.value_ = str;
    }

    public static void n(yv2 yv2Var, wv2 wv2Var) {
        yv2Var.getClass();
        yv2Var.value_ = wv2Var;
        yv2Var.valueCase_ = 6;
    }

    public static void o(yv2 yv2Var, double d) {
        yv2Var.valueCase_ = 7;
        yv2Var.value_ = Double.valueOf(d);
    }

    public static void p(yv2 yv2Var, jy jyVar) {
        yv2Var.getClass();
        yv2Var.valueCase_ = 8;
        yv2Var.value_ = jyVar;
    }

    public static void q(yv2 yv2Var, boolean z) {
        yv2Var.valueCase_ = 1;
        yv2Var.value_ = Boolean.valueOf(z);
    }

    public static void r(yv2 yv2Var, float f) {
        yv2Var.valueCase_ = 2;
        yv2Var.value_ = Float.valueOf(f);
    }

    public static void s(yv2 yv2Var, int i) {
        yv2Var.valueCase_ = 3;
        yv2Var.value_ = Integer.valueOf(i);
    }

    public static yv2 v() {
        return DEFAULT_INSTANCE;
    }

    public final String A() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    public final wv2 B() {
        return this.valueCase_ == 6 ? (wv2) this.value_ : wv2.m();
    }

    public final int C() {
        switch (this.valueCase_) {
            case 0:
                return 9;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            default:
                return 0;
        }
    }

    @Override // defpackage.la1
    public final Object c(int i) {
        iq2 ia1Var;
        switch (nm4.q(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new f13(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", wv2.class});
            case 3:
                return new yv2();
            case 4:
                return new xv2(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                iq2 iq2Var = PARSER;
                if (iq2Var != null) {
                    return iq2Var;
                }
                synchronized (yv2.class) {
                    try {
                        ia1Var = PARSER;
                        if (ia1Var == null) {
                            ia1Var = new ia1();
                            PARSER = ia1Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return ia1Var;
            default:
                ki4.r();
                return null;
        }
    }

    public final boolean t() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    public final jy u() {
        return this.valueCase_ == 8 ? (jy) this.value_ : jy.c;
    }

    public final double w() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    public final float x() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    public final int y() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    public final long z() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }
}
