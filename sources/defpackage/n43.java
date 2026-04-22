package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n43 extends ja1 {
    public static final int CONFIG_NAME_FIELD_NUMBER = 1;
    private static final n43 DEFAULT_INSTANCE;
    public static final int ENTRY_FIELD_NUMBER = 2;
    private static volatile hq2 PARSER;
    private String configName_ = "";
    private jm1 entry_ = ry2.e;

    static {
        n43 n43Var = new n43();
        DEFAULT_INSTANCE = n43Var;
        ja1.u(n43.class, n43Var);
    }

    @Override // defpackage.ja1
    public final Object i(int i) {
        hq2 ga1Var;
        int iQ = nm4.q(i);
        if (iQ == 0) {
            return (byte) 1;
        }
        if (iQ == 2) {
            return new d13(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"configName_", "entry_", cs1.class});
        }
        if (iQ == 3) {
            return new n43();
        }
        if (iQ == 4) {
            return new u00(DEFAULT_INSTANCE, 3);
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
        synchronized (n43.class) {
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
