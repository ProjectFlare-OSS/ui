package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b04 implements ma1 {
    public static final b04 a;
    private static final ng3 descriptor;

    static {
        b04 b04Var = new b04();
        a = b04Var;
        kt2 kt2Var = new kt2("com.google.firebase.sessions.Time", b04Var, 3);
        kt2Var.k("ms", false);
        kt2Var.k("us", true);
        kt2Var.k("seconds", true);
        descriptor = kt2Var;
    }

    @Override // defpackage.er1
    public final Object a(v6 v6Var) {
        v6Var.getClass();
        ng3 ng3Var = descriptor;
        v6 v6VarB = v6Var.b(ng3Var);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int iF = v6VarB.f(ng3Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                j = v6VarB.j(ng3Var, 0);
                i |= 1;
            } else if (iF == 1) {
                j2 = v6VarB.j(ng3Var, 1);
                i |= 2;
            } else {
                if (iF != 2) {
                    throw new aq1(iF);
                }
                j3 = v6VarB.j(ng3Var, 2);
                i |= 4;
            }
        }
        v6VarB.s(ng3Var);
        return new d04(j, j2, j3, i);
    }

    @Override // defpackage.er1
    public final void b(m00 m00Var, Object obj) {
        d04 d04Var = (d04) obj;
        d04Var.getClass();
        ng3 ng3Var = descriptor;
        m00 m00VarB = m00Var.b(ng3Var);
        long j = d04Var.a;
        long j2 = d04Var.c;
        long j3 = d04Var.b;
        m00VarB.g(ng3Var, 0, j);
        if (m00VarB.t(ng3Var) || j3 != j * 1000) {
            m00VarB.g(ng3Var, 1, j3);
        }
        if (m00VarB.t(ng3Var) || j2 != j / 1000) {
            m00VarB.g(ng3Var, 2, j2);
        }
        m00VarB.m(ng3Var);
    }

    @Override // defpackage.ma1
    public final er1[] c() {
        n02 n02Var = n02.a;
        return new er1[]{n02Var, n02Var, n02Var};
    }

    @Override // defpackage.er1
    public final ng3 d() {
        return descriptor;
    }
}
