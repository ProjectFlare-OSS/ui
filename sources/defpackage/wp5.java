package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wp5 extends w45 {
    public final /* synthetic */ int e;
    public final /* synthetic */ yq5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wp5(yq5 yq5Var, ji5 ji5Var, int i) {
        super(ji5Var);
        this.e = i;
        this.f = yq5Var;
    }

    @Override // defpackage.w45
    public final void a() {
        int i = this.e;
        yq5 yq5Var = this.f;
        switch (i) {
            case 0:
                yq5Var.p();
                if (yq5Var.G()) {
                    if5 if5Var = ((ji5) yq5Var.b).f;
                    ji5.l(if5Var);
                    if5Var.o.b("Inactivity, disconnecting from the service");
                    yq5Var.x();
                    break;
                }
                break;
            default:
                if5 if5Var2 = ((ji5) yq5Var.b).f;
                ji5.l(if5Var2);
                if5Var2.j.b("Tasks have been queued for a long time");
                break;
        }
    }
}
