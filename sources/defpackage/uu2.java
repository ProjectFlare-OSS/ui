package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uu2 {
    public static final qf1 a;
    public static final qf1 b;
    public static final h8 c;

    static {
        of1 of1Var = of1.f;
        of1 of1Var2 = of1.d;
        pf1 pf1Var = pf1.b;
        try {
            o14 o14VarB = qf1.b();
            o14VarB.b = 32;
            o14VarB.c = 16;
            o14VarB.e = pf1Var;
            o14VarB.d = of1Var2;
            a = o14VarB.l();
            try {
                o14 o14VarB2 = qf1.b();
                o14VarB2.b = 32;
                o14VarB2.c = 32;
                o14VarB2.e = pf1Var;
                o14VarB2.d = of1Var2;
                o14VarB2.l();
                try {
                    o14 o14VarB3 = qf1.b();
                    o14VarB3.b = 64;
                    o14VarB3.c = 32;
                    o14VarB3.e = pf1Var;
                    o14VarB3.d = of1Var;
                    o14VarB3.l();
                    try {
                        o14 o14VarB4 = qf1.b();
                        o14VarB4.b = 64;
                        o14VarB4.c = 64;
                        o14VarB4.e = pf1Var;
                        o14VarB4.d = of1Var;
                        b = o14VarB4.l();
                        try {
                            s15 s15VarB = h8.b();
                            s15VarB.B(32);
                            s15VarB.E(16);
                            s15VarB.d = g8.c;
                            c = s15VarB.e();
                        } catch (Exception e) {
                            zz0.q(e);
                        }
                    } catch (Exception e2) {
                        zz0.q(e2);
                    }
                } catch (Exception e3) {
                    zz0.q(e3);
                }
            } catch (Exception e4) {
                zz0.q(e4);
            }
        } catch (Exception e5) {
            zz0.q(e5);
        }
    }
}
