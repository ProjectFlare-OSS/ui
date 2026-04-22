package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rh3 implements wy0 {
    public final /* synthetic */ int a;
    public final zy2 b;
    public final yy2 c;

    public /* synthetic */ rh3(yy2 yy2Var, yy2 yy2Var2, int i) {
        this.a = i;
        this.b = yy2Var;
        this.c = yy2Var2;
    }

    @Override // defpackage.zy2
    public final Object get() {
        int i = this.a;
        yy2 yy2Var = this.c;
        zy2 zy2Var = this.b;
        switch (i) {
            case 0:
                return new qh3((e04) zy2Var.get(), (s74) yy2Var.get());
            default:
                return new xh3((ii3) zy2Var.get(), (ii3) yy2Var.get());
        }
    }
}
