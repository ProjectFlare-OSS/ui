package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class eh3 implements ma1 {
    public static final eh3 a;
    private static final ng3 descriptor;

    static {
        eh3 eh3Var = new eh3();
        a = eh3Var;
        kt2 kt2Var = new kt2("com.google.firebase.sessions.SessionData", eh3Var, 3);
        kt2Var.k("sessionDetails", false);
        kt2Var.k("backgroundTime", true);
        kt2Var.k("processDataMap", true);
        descriptor = kt2Var;
    }

    @Override // defpackage.er1
    public final Object a(v6 v6Var) {
        v6Var.getClass();
        ng3 ng3Var = descriptor;
        v6 v6VarB = v6Var.b(ng3Var);
        er1[] er1VarArr = gh3.d;
        kh3 kh3Var = null;
        boolean z = true;
        int i = 0;
        d04 d04Var = null;
        Map map = null;
        while (z) {
            int iF = v6VarB.f(ng3Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                kh3Var = (kh3) v6VarB.m(ng3Var, 0, ih3.a, kh3Var);
                i |= 1;
            } else if (iF == 1) {
                d04Var = (d04) v6VarB.l(ng3Var, 1, b04.a, d04Var);
                i |= 2;
            } else {
                if (iF != 2) {
                    throw new aq1(iF);
                }
                map = (Map) v6VarB.l(ng3Var, 2, er1VarArr[2], map);
                i |= 4;
            }
        }
        v6VarB.s(ng3Var);
        return new gh3(i, kh3Var, d04Var, map);
    }

    @Override // defpackage.er1
    public final void b(m00 m00Var, Object obj) {
        gh3 gh3Var = (gh3) obj;
        gh3Var.getClass();
        ng3 ng3Var = descriptor;
        m00 m00VarB = m00Var.b(ng3Var);
        er1[] er1VarArr = gh3.d;
        ih3 ih3Var = ih3.a;
        kh3 kh3Var = gh3Var.a;
        Map map = gh3Var.c;
        d04 d04Var = gh3Var.b;
        m00VarB.j(ng3Var, 0, ih3Var, kh3Var);
        if (m00VarB.t(ng3Var) || d04Var != null) {
            m00VarB.i(ng3Var, 1, b04.a, d04Var);
        }
        if (m00VarB.t(ng3Var) || map != null) {
            m00VarB.i(ng3Var, 2, er1VarArr[2], map);
        }
        m00VarB.m(ng3Var);
    }

    @Override // defpackage.ma1
    public final er1[] c() {
        return new er1[]{ih3.a, vk5.q(b04.a), vk5.q(gh3.d[2])};
    }

    @Override // defpackage.er1
    public final ng3 d() {
        return descriptor;
    }
}
