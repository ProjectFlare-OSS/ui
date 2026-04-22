package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bh3 implements ma1 {
    public static final bh3 a;
    private static final ng3 descriptor;

    static {
        bh3 bh3Var = new bh3();
        a = bh3Var;
        kt2 kt2Var = new kt2("com.google.firebase.sessions.settings.SessionConfigs", bh3Var, 5);
        kt2Var.k("sessionsEnabled", false);
        kt2Var.k("sessionSamplingRate", false);
        kt2Var.k("sessionTimeoutSeconds", false);
        kt2Var.k("cacheDurationSeconds", false);
        kt2Var.k("cacheUpdatedTimeSeconds", false);
        descriptor = kt2Var;
    }

    @Override // defpackage.er1
    public final Object a(v6 v6Var) {
        v6Var.getClass();
        ng3 ng3Var = descriptor;
        v6 v6VarB = v6Var.b(ng3Var);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int iF = v6VarB.f(ng3Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                bool = (Boolean) v6VarB.l(ng3Var, 0, yu.a, bool);
                i |= 1;
            } else if (iF == 1) {
                d = (Double) v6VarB.l(ng3Var, 1, nq0.a, d);
                i |= 2;
            } else if (iF == 2) {
                num = (Integer) v6VarB.l(ng3Var, 2, bm1.a, num);
                i |= 4;
            } else if (iF == 3) {
                num2 = (Integer) v6VarB.l(ng3Var, 3, bm1.a, num2);
                i |= 8;
            } else {
                if (iF != 4) {
                    throw new aq1(iF);
                }
                l = (Long) v6VarB.l(ng3Var, 4, n02.a, l);
                i |= 16;
            }
        }
        v6VarB.s(ng3Var);
        return new dh3(i, bool, d, num, num2, l);
    }

    @Override // defpackage.er1
    public final void b(m00 m00Var, Object obj) {
        dh3 dh3Var = (dh3) obj;
        dh3Var.getClass();
        ng3 ng3Var = descriptor;
        m00 m00VarB = m00Var.b(ng3Var);
        m00VarB.i(ng3Var, 0, yu.a, dh3Var.a);
        m00VarB.i(ng3Var, 1, nq0.a, dh3Var.b);
        bm1 bm1Var = bm1.a;
        m00VarB.i(ng3Var, 2, bm1Var, dh3Var.c);
        m00VarB.i(ng3Var, 3, bm1Var, dh3Var.d);
        m00VarB.i(ng3Var, 4, n02.a, dh3Var.e);
        m00VarB.m(ng3Var);
    }

    @Override // defpackage.ma1
    public final er1[] c() {
        er1 er1VarQ = vk5.q(yu.a);
        er1 er1VarQ2 = vk5.q(nq0.a);
        bm1 bm1Var = bm1.a;
        return new er1[]{er1VarQ, er1VarQ2, vk5.q(bm1Var), vk5.q(bm1Var), vk5.q(n02.a)};
    }

    @Override // defpackage.er1
    public final ng3 d() {
        return descriptor;
    }
}
