package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uv2 extends la1 {
    private static final uv2 DEFAULT_INSTANCE;
    private static volatile iq2 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private p32 preferences_ = p32.b;

    static {
        uv2 uv2Var = new uv2();
        DEFAULT_INSTANCE = uv2Var;
        la1.j(uv2.class, uv2Var);
    }

    public static p32 l(uv2 uv2Var) {
        p32 p32Var = uv2Var.preferences_;
        if (!p32Var.a) {
            uv2Var.preferences_ = p32Var.c();
        }
        return uv2Var.preferences_;
    }

    public static sv2 n() {
        return (sv2) ((fa1) DEFAULT_INSTANCE.c(5));
    }

    public static uv2 o(FileInputStream fileInputStream) {
        uv2 uv2Var = DEFAULT_INSTANCE;
        w40 w40Var = new w40(fileInputStream);
        ly0 ly0VarA = ly0.a();
        la1 la1VarI = uv2Var.i();
        try {
            qy2 qy2Var = qy2.c;
            qy2Var.getClass();
            nd3 nd3VarA = qy2Var.a(la1VarI.getClass());
            y40 y40Var = (y40) w40Var.b;
            if (y40Var == null) {
                y40Var = new y40(w40Var);
            }
            nd3VarA.e(la1VarI, y40Var, ly0VarA);
            nd3VarA.b(la1VarI);
            if (la1.f(la1VarI, true)) {
                return (uv2) la1VarI;
            }
            throw new en1(new x44().getMessage());
        } catch (en1 e) {
            if (e.a) {
                throw new en1(e.getMessage(), e);
            }
            throw e;
        } catch (IOException e2) {
            if (e2.getCause() instanceof en1) {
                throw ((en1) e2.getCause());
            }
            throw new en1(e2.getMessage(), e2);
        } catch (x44 e3) {
            throw new en1(e3.getMessage());
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof en1) {
                throw ((en1) e4.getCause());
            }
            throw e4;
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
                return new f13(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", tv2.a});
            case 3:
                return new uv2();
            case 4:
                return new sv2(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                iq2 iq2Var = PARSER;
                if (iq2Var != null) {
                    return iq2Var;
                }
                synchronized (uv2.class) {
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

    public final Map m() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
