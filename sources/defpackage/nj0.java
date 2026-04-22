package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nj0 extends rj2 {
    @Override // defpackage.rj2
    public final void s(hj3 hj3Var, float f, float f2) {
        float f3 = f2 * f;
        hj3Var.d(0.0f, f3, 180.0f, 90.0f);
        double d = f3;
        hj3Var.c((float) (Math.sin(Math.toRadians(90.0d)) * d), (float) (Math.sin(Math.toRadians(0.0d)) * d));
    }
}
