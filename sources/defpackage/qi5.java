package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qi5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ aw5 b;
    public final /* synthetic */ dk5 c;

    public /* synthetic */ qi5(dk5 dk5Var, aw5 aw5Var, int i) {
        this.a = i;
        this.b = aw5Var;
        this.c = dk5Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i = this.a;
        aw5 aw5Var = this.b;
        dk5 dk5Var = this.c;
        switch (i) {
            case 0:
                dk5Var.a.B();
                ut5 ut5Var = dk5Var.a;
                ut5Var.b().p();
                ut5Var.k0();
                n95.j(aw5Var);
                String str = aw5Var.f;
                n95.g(str);
                int i2 = 0;
                if (ut5Var.d0().z(null, nd5.z0)) {
                    ut5Var.f().getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int iX = ut5Var.d0().x(null, nd5.i0);
                    ut5Var.d0();
                    long jLongValue = jCurrentTimeMillis - ((Long) nd5.e.a(null)).longValue();
                    while (i2 < iX && ut5Var.I(jLongValue, null)) {
                        i2++;
                    }
                } else {
                    ut5Var.d0();
                    long jIntValue = ((Integer) nd5.l.a(null)).intValue();
                    while (i2 < jIntValue && ut5Var.I(0L, str)) {
                        i2++;
                    }
                }
                if (ut5Var.d0().z(null, nd5.A0)) {
                    ut5Var.b().p();
                    ut5Var.H();
                }
                ct5 ct5Var = ut5Var.j;
                int iA = pk4.a(aw5Var.J);
                ct5Var.p();
                if (iA == 2 && !ct5.s(str)) {
                    ph5 ph5Var = ct5Var.c.a;
                    ut5.T(ph5Var);
                    se5 se5VarB = ph5Var.B(str);
                    if (se5VarB != null && se5VarB.C() && !se5VarB.D().p().isEmpty()) {
                        ut5Var.a().o.c(str, "[sgtm] Going background, trigger client side upload. appId");
                        ut5Var.f().getClass();
                        ut5Var.r(System.currentTimeMillis(), str);
                        break;
                    }
                }
                break;
            case 1:
                dk5Var.a.B();
                ut5 ut5Var2 = dk5Var.a;
                ut5Var2.b().p();
                ut5Var2.k0();
                n95.g(aw5Var.f);
                ut5Var2.b0(aw5Var);
                break;
            case 2:
                dk5Var.a.B();
                ut5 ut5Var3 = dk5Var.a;
                ut5Var3.b().p();
                ut5Var3.k0();
                n95.g(aw5Var.f);
                ut5Var3.l0(aw5Var);
                ut5Var3.m0(aw5Var);
                break;
            default:
                ut5 ut5Var4 = dk5Var.a;
                ut5Var4.B();
                ut5Var4.l0(aw5Var);
                break;
        }
    }
}
