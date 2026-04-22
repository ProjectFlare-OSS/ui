package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dh1 {
    static {
        ly lyVar = ly.d;
        xm5.n("\"\\");
        xm5.n("\t ,=");
    }

    public static final boolean a(a73 a73Var) {
        if (um1.d(a73Var.a.b, "HEAD")) {
            return false;
        }
        int i = a73Var.d;
        return (((i >= 100 && i < 200) || i == 204 || i == 304) && k74.i(a73Var) == -1 && !"chunked".equalsIgnoreCase(a73.b(a73Var, "Transfer-Encoding"))) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(defpackage.ke1 r35, defpackage.ih1 r36, defpackage.ge1 r37) {
        /*
            Method dump skipped, instruction units count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dh1.b(ke1, ih1, ge1):void");
    }
}
