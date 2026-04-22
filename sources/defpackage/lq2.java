package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lq2 {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e = 1.0f;
    public final float f;
    public float g;
    public final nq2 h;

    public lq2(float f, float f2, float f3, float f4, float f5, float f6, nq2 nq2Var) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.f = f5;
        this.g = f6;
        this.h = nq2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lq2)) {
            return false;
        }
        lq2 lq2Var = (lq2) obj;
        return Float.compare(this.a, lq2Var.a) == 0 && Float.compare(this.b, lq2Var.b) == 0 && Float.compare(this.c, lq2Var.c) == 0 && Float.compare(this.d, lq2Var.d) == 0 && Float.compare(this.e, lq2Var.e) == 0 && Float.compare(this.f, lq2Var.f) == 0 && Float.compare(this.g, lq2Var.g) == 0 && this.h == lq2Var.h;
    }

    public final int hashCode() {
        return this.h.hashCode() + s82.j(s82.j(s82.j(s82.j(s82.j(s82.j(Float.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31), this.g, 31);
    }

    public final String toString() {
        return "Particle(x=" + this.a + ", y=" + this.b + ", vx=" + this.c + ", vy=" + this.d + ", life=" + this.e + ", maxLife=" + this.f + ", size=" + this.g + ", type=" + this.h + ")";
    }
}
