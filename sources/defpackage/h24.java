package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h24 extends wl3 {
    public final /* synthetic */ int b = 1;
    public d24 c;

    public h24(d24 d24Var) {
        super(1);
        this.c = d24Var;
    }

    @Override // defpackage.wl3, defpackage.c24
    public void a(d24 d24Var) {
        switch (this.b) {
            case 1:
                vn vnVar = (vn) this.c;
                if (!vnVar.D) {
                    vnVar.I();
                    vnVar.D = true;
                }
                break;
            default:
                super.a(d24Var);
                break;
        }
    }

    @Override // defpackage.c24
    public final void c(d24 d24Var) {
        switch (this.b) {
            case 0:
                this.c.B();
                d24Var.z(this);
                break;
            default:
                vn vnVar = (vn) this.c;
                int i = vnVar.C - 1;
                vnVar.C = i;
                if (i == 0) {
                    vnVar.D = false;
                    vnVar.n();
                }
                d24Var.z(this);
                break;
        }
    }

    public /* synthetic */ h24() {
        super(1);
    }
}
