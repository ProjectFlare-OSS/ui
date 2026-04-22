package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ij2 {
    public final jj2 a;
    public final int b;
    public final yd3 c;

    public ij2(jj2 jj2Var, int i, yd3 yd3Var) {
        yd3Var.getClass();
        this.a = jj2Var;
        this.b = i;
        this.c = yd3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ij2)) {
            return false;
        }
        ij2 ij2Var = (ij2) obj;
        return this.a == ij2Var.a && this.b == ij2Var.b && um1.d(this.c, ij2Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + pk4.e(this.b, pk4.e(0, (this.a.hashCode() + (Integer.hashCode(2032) * 31)) * 31, 31), 31);
    }

    public final String toString() {
        return "WindowConfig(windowOverlayType=2032, windowPosition=" + this.a + ", windowPositionOffsetX=0, windowPositionOffsetY=" + this.b + ", viewAnimator=" + this.c + ")";
    }
}
