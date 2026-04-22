package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ac0 {
    public static final sb2 a;

    static {
        f83 f83Var = u60.e;
        int i = f83Var.c;
        xb0 xb0Var = new xb0(f83Var, f83Var, 1);
        int i2 = f83Var.c;
        uh2 uh2Var = u60.g;
        int i3 = (uh2Var.c << 6) | i2;
        zb0 zb0Var = new zb0(f83Var, uh2Var, 0);
        int i4 = (i2 << 6) | uh2Var.c;
        zb0 zb0Var2 = new zb0(uh2Var, f83Var, 0);
        sb2 sb2Var = vl1.a;
        sb2 sb2Var2 = new sb2();
        sb2Var2.g(i | (i << 6), xb0Var);
        sb2Var2.g(i3, zb0Var);
        sb2Var2.g(i4, zb0Var2);
        a = sb2Var2;
    }
}
