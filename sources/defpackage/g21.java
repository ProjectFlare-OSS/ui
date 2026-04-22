package defpackage;

import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g21 extends ka1 {
    public static final g21 f;
    public static volatile ha1 g;
    public final o32 e = o32.b;

    static {
        g21 g21Var = new g21();
        f = g21Var;
        g21Var.b &= Integer.MAX_VALUE;
        ka1.d.put(g21.class, g21Var);
    }

    public static g21 g(FileInputStream fileInputStream) throws dn1 {
        ka1 ka1Var;
        ky0 ky0VarA = ky0.a();
        try {
            int i = fileInputStream.read();
            if (i == -1) {
                ka1Var = null;
            } else {
                v40 v40Var = new v40(new w1(x40.t(i, fileInputStream), fileInputStream));
                ka1 ka1VarF = f.f();
                try {
                    py2 py2Var = py2.c;
                    py2Var.getClass();
                    md3 md3VarA = py2Var.a(ka1VarF.getClass());
                    y40 y40Var = (y40) v40Var.b;
                    if (y40Var == null) {
                        y40Var = new y40(v40Var);
                    }
                    md3VarA.g(ka1VarF, y40Var, ky0VarA);
                    md3VarA.b(ka1VarF);
                    v40Var.a(0);
                    ka1Var = ka1VarF;
                } catch (dn1 e) {
                    if (e.a) {
                        throw new dn1(e.getMessage(), e);
                    }
                    throw e;
                } catch (IOException e2) {
                    if (e2.getCause() instanceof dn1) {
                        throw ((dn1) e2.getCause());
                    }
                    throw new dn1(e2.getMessage(), e2);
                } catch (w44 e3) {
                    throw new dn1(e3.getMessage());
                } catch (RuntimeException e4) {
                    if (e4.getCause() instanceof dn1) {
                        throw ((dn1) e4.getCause());
                    }
                    throw e4;
                }
            }
            if (ka1Var == null || ka1.d(ka1Var, true)) {
                return (g21) ka1Var;
            }
            throw new dn1(new w44().getMessage());
        } catch (dn1 e5) {
            if (e5.a) {
                throw new dn1(e5.getMessage(), e5);
            }
            throw e5;
        } catch (IOException e6) {
            throw new dn1(e6.getMessage(), e6);
        }
    }

    @Override // defpackage.ka1
    public final Object a(int i) {
        ha1 ha1Var;
        switch (nm4.q(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new e13(f, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"flags_", f21.a});
            case 3:
                return new g21();
            case 4:
                return new e21(f);
            case 5:
                return f;
            case 6:
                ha1 ha1Var2 = g;
                if (ha1Var2 != null) {
                    return ha1Var2;
                }
                synchronized (g21.class) {
                    try {
                        ha1Var = g;
                        if (ha1Var == null) {
                            ha1Var = new ha1();
                            g = ha1Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return ha1Var;
            default:
                ki4.r();
                return null;
        }
    }
}
