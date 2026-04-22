package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u14 implements kr {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u14(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.kr
    public final void a() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((v14) obj).k = true;
                break;
            case 1:
                ((v14) obj).k = true;
                break;
            case 2:
                ((v14) obj).k = true;
                break;
            default:
                pr prVar = (pr) obj;
                boolean z = prVar.r.l() == 1.0f;
                if (z != prVar.x) {
                    prVar.x = z;
                    prVar.o.invalidateSelf();
                }
                break;
        }
    }
}
