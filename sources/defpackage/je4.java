package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class je4 {
    public final ue4 a;
    public fl1[] b;

    public je4() {
        this(new ue4());
    }

    public final void a() {
        fl1[] fl1VarArr = this.b;
        if (fl1VarArr != null) {
            fl1 fl1VarF = fl1VarArr[0];
            fl1 fl1VarF2 = fl1VarArr[1];
            ue4 ue4Var = this.a;
            if (fl1VarF2 == null) {
                fl1VarF2 = ue4Var.a.f(2);
            }
            if (fl1VarF == null) {
                fl1VarF = ue4Var.a.f(1);
            }
            g(fl1.a(fl1VarF, fl1VarF2));
            fl1 fl1Var = this.b[n95.x(16)];
            if (fl1Var != null) {
                f(fl1Var);
            }
            fl1 fl1Var2 = this.b[n95.x(32)];
            if (fl1Var2 != null) {
                d(fl1Var2);
            }
            fl1 fl1Var3 = this.b[n95.x(64)];
            if (fl1Var3 != null) {
                h(fl1Var3);
            }
        }
    }

    public abstract ue4 b();

    public void c(int i, fl1 fl1Var) {
        if (this.b == null) {
            this.b = new fl1[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[n95.x(i2)] = fl1Var;
            }
        }
    }

    public void d(fl1 fl1Var) {
    }

    public abstract void e(fl1 fl1Var);

    public void f(fl1 fl1Var) {
    }

    public abstract void g(fl1 fl1Var);

    public void h(fl1 fl1Var) {
    }

    public je4(ue4 ue4Var) {
        this.a = ue4Var;
    }
}
