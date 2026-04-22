package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tl0 {
    public static final dn0 a;

    static {
        String property;
        dn0 dn0Var;
        int i = nw3.a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            nm0 nm0Var = pp0.a;
            td1 td1Var = v22.a;
            td1 td1Var2 = td1Var.f;
            dn0Var = td1Var;
            if (td1Var == null) {
                dn0Var = sl0.j;
            }
        } else {
            dn0Var = sl0.j;
        }
        a = dn0Var;
    }
}
