package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gk2 extends zk2 {
    public static final gk2 d;
    public static final gk2 e;
    public static final gk2 f;
    public static final gk2 g;
    public final /* synthetic */ int c;

    static {
        int i = 1;
        d = new gk2(i, 2, 0);
        int i2 = 1;
        e = new gk2(i2, i2, 1);
        f = new gk2(i, 2, 2);
        int i3 = 1;
        g = new gk2(i3, i3, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gk2(int i, int i2, int i3) {
        super(i, i2);
        this.c = i3;
    }

    @Override // defpackage.zk2
    public final void a(y40 y40Var, il ilVar, rn3 rn3Var, x43 x43Var, al2 al2Var) {
        switch (this.c) {
            case 0:
                Object objInvoke = ((o81) y40Var.e(0)).invoke();
                pb pbVar = (pb) y40Var.e(1);
                int iD = y40Var.d(0);
                pbVar.getClass();
                rn3Var.T(rn3Var.c(pbVar), objInvoke);
                ilVar.k(iD, objInvoke);
                ilVar.b(objInvoke);
                break;
            case 1:
                pb pbVar2 = (pb) y40Var.e(0);
                int iD2 = y40Var.d(0);
                ilVar.h();
                pbVar2.getClass();
                ilVar.a(iD2, rn3Var.C(rn3Var.c(pbVar2)));
                break;
            case 2:
                Object objE = y40Var.e(0);
                pb pbVar3 = (pb) y40Var.e(1);
                int iD3 = y40Var.d(0);
                if (objE instanceof z43) {
                    z43 z43Var = (z43) objE;
                    ((wc2) x43Var.d).b(z43Var);
                    ((mc2) x43Var.g).a(z43Var);
                }
                Object objJ = rn3Var.J(rn3Var.c(pbVar3), iD3, objE);
                if (objJ instanceof z43) {
                    x43Var.f((z43) objJ);
                } else if (objJ instanceof x13) {
                    ((x13) objJ).c();
                }
                break;
            default:
                Object objE2 = y40Var.e(0);
                int iD4 = y40Var.d(0);
                if (objE2 instanceof z43) {
                    z43 z43Var2 = (z43) objE2;
                    ((wc2) x43Var.d).b(z43Var2);
                    ((mc2) x43Var.g).a(z43Var2);
                }
                Object objJ2 = rn3Var.J(rn3Var.t, iD4, objE2);
                if (objJ2 instanceof z43) {
                    x43Var.f((z43) objJ2);
                } else if (objJ2 instanceof x13) {
                    ((x13) objJ2).c();
                }
                break;
        }
    }

    @Override // defpackage.zk2
    public pb b(y40 y40Var) {
        switch (this.c) {
            case 0:
                return (pb) y40Var.e(1);
            case 1:
                return (pb) y40Var.e(0);
            default:
                return super.b(y40Var);
        }
    }
}
