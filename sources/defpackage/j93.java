package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j93 extends rj2 {
    @Override // defpackage.rj2
    public final void s(hj3 hj3Var, float f, float f2) {
        float f3 = f2 * f;
        hj3Var.d(0.0f, f3, 180.0f, 90.0f);
        float f4 = f3 * 2.0f;
        dj3 dj3Var = new dj3(0.0f, 0.0f, f4, f4);
        dj3Var.f = 180.0f;
        dj3Var.g = 90.0f;
        hj3Var.g.add(dj3Var);
        bj3 bj3Var = new bj3(dj3Var);
        hj3Var.a(180.0f);
        hj3Var.h.add(bj3Var);
        hj3Var.e = 270.0f;
        float f5 = (0.0f + f4) * 0.5f;
        float f6 = (f4 - 0.0f) / 2.0f;
        hj3Var.c = (((float) Math.cos(Math.toRadians(270.0d))) * f6) + f5;
        hj3Var.d = (f6 * ((float) Math.sin(Math.toRadians(270.0d)))) + f5;
    }
}
