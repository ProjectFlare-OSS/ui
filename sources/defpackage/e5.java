package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e5 implements wa4 {
    public final /* synthetic */ int a;
    public final jc4 b;

    public e5(jc4 jc4Var, int i) {
        this.a = i;
        jc4Var.getClass();
        switch (i) {
            case 1:
                this.b = jc4Var;
                break;
            case 2:
                this.b = jc4Var;
                break;
            case 3:
                this.b = jc4Var;
                break;
            default:
                this.b = jc4Var;
                break;
        }
    }

    @Override // defpackage.wa4
    public final ta4 a(Class cls) {
        int i = this.a;
        jc4 jc4Var = this.b;
        switch (i) {
            case 0:
                if (!cls.isAssignableFrom(f5.class)) {
                    xw.l("Unknown ViewModel class");
                }
                break;
            case 1:
                if (!cls.isAssignableFrom(uf1.class)) {
                    xw.l("Unknown ViewModel class");
                }
                break;
            case 2:
                if (!cls.isAssignableFrom(jw2.class)) {
                    xw.l("Unknown ViewModel class");
                }
                break;
            default:
                if (!cls.isAssignableFrom(ws3.class)) {
                    xw.l("Unknown ViewModel class");
                }
                break;
        }
        return null;
    }
}
