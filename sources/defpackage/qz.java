package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qz implements f91 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qz(ad2 ad2Var, zc2 zc2Var) {
        this.a = 1;
        this.b = ad2Var;
    }

    @Override // defpackage.f91
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.a;
        y44 y44Var = y44.a;
        Object obj4 = this.b;
        switch (i) {
            case 0:
                ((h) obj4).invoke((Throwable) obj);
                break;
            case 1:
                ad2 ad2Var = (ad2) obj4;
                ad2.h.set(ad2Var, null);
                ad2Var.c(null);
                break;
            default:
                ((bg3) obj4).d();
                break;
        }
        return y44Var;
    }

    public /* synthetic */ qz(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }
}
