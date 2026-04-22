package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vd3 {
    public final float a;
    public final float b;
    public final xd3 c;
    public final wd3 d;

    public vd3(float f, float f2, xd3 xd3Var, wd3 wd3Var) {
        this.a = f;
        this.b = f2;
        this.c = xd3Var;
        this.d = wd3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vd3)) {
            return false;
        }
        vd3 vd3Var = (vd3) obj;
        return Float.compare(this.a, vd3Var.a) == 0 && Float.compare(this.b, vd3Var.b) == 0 && this.c == vd3Var.c && this.d == vd3Var.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + s82.j(Float.hashCode(this.a) * 31, this.b, 31)) * 31);
    }

    public final String toString() {
        return "AnimData(from=" + this.a + ", to=" + this.b + ", direction=" + this.c + ", animToState=" + this.d + ")";
    }
}
