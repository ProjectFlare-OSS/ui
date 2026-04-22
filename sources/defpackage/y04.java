package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y04 extends pb4 {
    public final /* synthetic */ int a;
    public boolean b;
    public int c;
    public final /* synthetic */ Object d;

    public y04(nb4 nb4Var) {
        this.a = 1;
        this.d = nb4Var;
        this.b = false;
        this.c = 0;
    }

    @Override // defpackage.pb4, defpackage.ob4
    public void a() {
        switch (this.a) {
            case 0:
                this.b = true;
                break;
        }
    }

    @Override // defpackage.pb4, defpackage.ob4
    public final void b() {
        int i = this.a;
        Object obj = this.d;
        switch (i) {
            case 0:
                ((z04) obj).a.setVisibility(0);
                break;
            default:
                if (!this.b) {
                    this.b = true;
                    ob4 ob4Var = ((nb4) obj).d;
                    if (ob4Var != null) {
                        ob4Var.b();
                    }
                    break;
                }
                break;
        }
    }

    @Override // defpackage.ob4
    public final void c() {
        int i = this.a;
        Object obj = this.d;
        switch (i) {
            case 0:
                if (!this.b) {
                    ((z04) obj).a.setVisibility(this.c);
                }
                break;
            default:
                int i2 = this.c + 1;
                this.c = i2;
                nb4 nb4Var = (nb4) obj;
                if (i2 == nb4Var.a.size()) {
                    ob4 ob4Var = nb4Var.d;
                    if (ob4Var != null) {
                        ob4Var.c();
                    }
                    this.c = 0;
                    this.b = false;
                    nb4Var.e = false;
                }
                break;
        }
    }

    public y04(z04 z04Var, int i) {
        this.a = 0;
        this.d = z04Var;
        this.c = i;
        this.b = false;
    }
}
