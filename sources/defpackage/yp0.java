package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yp0 extends hp1 {
    public final /* synthetic */ int e;
    public final Object f;

    public /* synthetic */ yp0(int i, Object obj) {
        this.e = i;
        this.f = obj;
    }

    @Override // defpackage.hp1
    public final boolean k() {
        switch (this.e) {
        }
        return false;
    }

    @Override // defpackage.hp1
    public final void l(Throwable th) {
        int i = this.e;
        Object obj = this.f;
        switch (i) {
            case 0:
                ((vp0) obj).a();
                break;
            case 1:
                ((q81) obj).invoke(th);
                break;
            default:
                Object obj2 = lp1.a.get(j());
                ip1 ip1Var = (ip1) obj;
                if (!(obj2 instanceof w70)) {
                    ip1Var.resumeWith(jw.C(obj2));
                } else {
                    ip1Var.resumeWith(wx4.v(((w70) obj2).a));
                }
                break;
        }
    }
}
