package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vw0 {
    public static final vw0 b = new vw0(new xm5(25));
    public static final vw0 c;
    public static final vw0 d;
    public static final vw0 e;
    public static final vw0 f;
    public static final vw0 g;
    public final uw0 a;

    static {
        int i = 27;
        c = new vw0(new uk5(i));
        d = new vw0(new xm5(i));
        e = new vw0(new ul5(i));
        int i2 = 26;
        new vw0(new uk5(i2));
        f = new vw0(new xm5(i2));
        g = new vw0(new ul5(i2));
    }

    public vw0(ww0 ww0Var) {
        int i = 20;
        if (l04.a()) {
            this.a = new b93(i, ww0Var);
        } else if ("The Android Project".equals(System.getProperty("java.vendor"))) {
            this.a = new te2(i, ww0Var);
        } else {
            this.a = new ye2(i, ww0Var);
        }
    }
}
