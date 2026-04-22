package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ih2 extends ju0 {
    public final a42 C;
    public final float D;

    public ih2(a42 a42Var, float f) {
        super(0);
        this.C = a42Var;
        this.D = f;
    }

    @Override // defpackage.ju0
    public final boolean b() {
        return true;
    }

    @Override // defpackage.ju0
    public final void c(float f, float f2, float f3, hj3 hj3Var) {
        this.C.c(f, f2 - this.D, f3, hj3Var);
    }
}
