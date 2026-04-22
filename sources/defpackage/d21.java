package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d21 extends ka1 {
    public static final d21 f;
    public static volatile ha1 g;
    public final sy2 e = sy2.d;

    static {
        d21 d21Var = new d21();
        f = d21Var;
        d21Var.b &= Integer.MAX_VALUE;
        ka1.d.put(d21.class, d21Var);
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
                return new e13(f, "\u0001\u0001\u0000\u0000\b\b\u0001\u0000\u0001\u0000\b\u001b", new Object[]{"constrainedValues_", c21.class});
            case 3:
                return new d21();
            case 4:
                return new b21(f);
            case 5:
                return f;
            case 6:
                ha1 ha1Var2 = g;
                if (ha1Var2 != null) {
                    return ha1Var2;
                }
                synchronized (d21.class) {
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
