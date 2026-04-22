package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gx2 implements ma1 {
    public static final gx2 a;
    private static final ng3 descriptor;

    static {
        gx2 gx2Var = new gx2();
        a = gx2Var;
        kt2 kt2Var = new kt2("com.google.firebase.sessions.ProcessData", gx2Var, 2);
        kt2Var.k("pid", false);
        kt2Var.k("uuid", false);
        descriptor = kt2Var;
    }

    @Override // defpackage.er1
    public final Object a(v6 v6Var) {
        v6Var.getClass();
        ng3 ng3Var = descriptor;
        v6 v6VarB = v6Var.b(ng3Var);
        String strP = null;
        boolean z = true;
        int i = 0;
        int iH = 0;
        while (z) {
            int iF = v6VarB.f(ng3Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                iH = v6VarB.h(ng3Var, 0);
                i |= 1;
            } else {
                if (iF != 1) {
                    throw new aq1(iF);
                }
                strP = v6VarB.p(ng3Var, 1);
                i |= 2;
            }
        }
        v6VarB.s(ng3Var);
        return new ix2(i, strP, iH);
    }

    @Override // defpackage.er1
    public final void b(m00 m00Var, Object obj) {
        ix2 ix2Var = (ix2) obj;
        ix2Var.getClass();
        ng3 ng3Var = descriptor;
        m00 m00VarB = m00Var.b(ng3Var);
        int i = ix2Var.a;
        m00VarB.d(ng3Var, 0);
        m00VarB.e(i);
        String str = ix2Var.b;
        str.getClass();
        m00VarB.d(ng3Var, 1);
        m00VarB.l(str);
        m00VarB.m(ng3Var);
    }

    @Override // defpackage.ma1
    public final er1[] c() {
        return new er1[]{bm1.a, zr3.a};
    }

    @Override // defpackage.er1
    public final ng3 d() {
        return descriptor;
    }
}
