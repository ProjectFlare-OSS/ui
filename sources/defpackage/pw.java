package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pw {
    public static final lc2 a = b(true);
    public static final lc2 b = b(false);

    public static final void a(qs2 qs2Var, rs2 rs2Var, p52 p52Var, ut1 ut1Var, int i, int i2, zs zsVar) {
        p52Var.q();
        long j = (((long) rs2Var.b) << 32) | (((long) rs2Var.c) & 4294967295L);
        long j2 = (((long) i2) & 4294967295L) | (((long) i) << 32);
        float f = (((int) (j2 >> 32)) - ((int) (j >> 32))) / 2.0f;
        float f2 = (((int) (j2 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f;
        float f3 = zsVar.a;
        if (ut1Var != ut1.a) {
            f3 *= -1.0f;
        }
        qs2.g(qs2Var, rs2Var, (((long) Math.round((1.0f + zsVar.b) * f2)) & 4294967295L) | (((long) Math.round((f3 + 1.0f) * f)) << 32));
    }

    public static final lc2 b(boolean z) {
        lc2 lc2Var = new lc2(9);
        zs zsVar = tx.c;
        lc2Var.l(zsVar, new tw(zsVar, z));
        zs zsVar2 = tx.d;
        lc2Var.l(zsVar2, new tw(zsVar2, z));
        zs zsVar3 = tx.e;
        lc2Var.l(zsVar3, new tw(zsVar3, z));
        zs zsVar4 = tx.f;
        lc2Var.l(zsVar4, new tw(zsVar4, z));
        zs zsVar5 = tx.g;
        lc2Var.l(zsVar5, new tw(zsVar5, z));
        zs zsVar6 = tx.h;
        lc2Var.l(zsVar6, new tw(zsVar6, z));
        zs zsVar7 = tx.i;
        lc2Var.l(zsVar7, new tw(zsVar7, z));
        zs zsVar8 = tx.j;
        lc2Var.l(zsVar8, new tw(zsVar8, z));
        zs zsVar9 = tx.k;
        lc2Var.l(zsVar9, new tw(zsVar9, z));
        return lc2Var;
    }

    public static final u52 c(zs zsVar, boolean z) {
        u52 u52Var = (u52) (z ? a : b).g(zsVar);
        return u52Var == null ? new tw(zsVar, z) : u52Var;
    }
}
