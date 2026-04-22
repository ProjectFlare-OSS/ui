package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a42 extends ju0 {
    public final float C;

    public a42(float f) {
        super(0);
        this.C = f - 0.001f;
    }

    @Override // defpackage.ju0
    public final void c(float f, float f2, float f3, hj3 hj3Var) {
        double d = this.C;
        float fSqrt = (float) ((Math.sqrt(2.0d) * d) / 2.0d);
        float fSqrt2 = (float) Math.sqrt(Math.pow(d, 2.0d) - Math.pow(fSqrt, 2.0d));
        hj3Var.d(f2 - fSqrt, ((float) (-((Math.sqrt(2.0d) * d) - d))) + fSqrt2, 270.0f, 0.0f);
        hj3Var.c(f2, (float) (-((Math.sqrt(2.0d) * d) - d)));
        hj3Var.c(f2 + fSqrt, ((float) (-((Math.sqrt(2.0d) * d) - d))) + fSqrt2);
    }
}
