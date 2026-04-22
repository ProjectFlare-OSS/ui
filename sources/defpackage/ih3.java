package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ih3 implements ma1 {
    public static final ih3 a;
    private static final ng3 descriptor;

    static {
        ih3 ih3Var = new ih3();
        a = ih3Var;
        kt2 kt2Var = new kt2("com.google.firebase.sessions.SessionDetails", ih3Var, 4);
        kt2Var.k("sessionId", false);
        kt2Var.k("firstSessionId", false);
        kt2Var.k("sessionIndex", false);
        kt2Var.k("sessionStartTimestampUs", false);
        descriptor = kt2Var;
    }

    @Override // defpackage.er1
    public final Object a(v6 v6Var) {
        v6Var.getClass();
        ng3 ng3Var = descriptor;
        v6 v6VarB = v6Var.b(ng3Var);
        int i = 0;
        int iH = 0;
        String strP = null;
        String strP2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int iF = v6VarB.f(ng3Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                strP = v6VarB.p(ng3Var, 0);
                i |= 1;
            } else if (iF == 1) {
                strP2 = v6VarB.p(ng3Var, 1);
                i |= 2;
            } else if (iF == 2) {
                iH = v6VarB.h(ng3Var, 2);
                i |= 4;
            } else {
                if (iF != 3) {
                    throw new aq1(iF);
                }
                j = v6VarB.j(ng3Var, 3);
                i |= 8;
            }
        }
        v6VarB.s(ng3Var);
        return new kh3(i, strP, strP2, iH, j);
    }

    @Override // defpackage.er1
    public final void b(m00 m00Var, Object obj) {
        kh3 kh3Var = (kh3) obj;
        kh3Var.getClass();
        ng3 ng3Var = descriptor;
        m00 m00VarB = m00Var.b(ng3Var);
        String str = kh3Var.a;
        str.getClass();
        m00VarB.d(ng3Var, 0);
        m00VarB.l(str);
        String str2 = kh3Var.b;
        str2.getClass();
        m00VarB.d(ng3Var, 1);
        m00VarB.l(str2);
        int i = kh3Var.c;
        m00VarB.d(ng3Var, 2);
        m00VarB.e(i);
        m00VarB.g(ng3Var, 3, kh3Var.d);
        m00VarB.m(ng3Var);
    }

    @Override // defpackage.ma1
    public final er1[] c() {
        zr3 zr3Var = zr3.a;
        return new er1[]{zr3Var, zr3Var, bm1.a, n02.a};
    }

    @Override // defpackage.er1
    public final ng3 d() {
        return descriptor;
    }
}
