package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
final class fm3 extends aa2 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final boolean e;

    public fm3(float f, float f2, float f3, float f4, int i) {
        f = (i & 1) != 0 ? Float.NaN : f;
        f2 = (i & 2) != 0 ? Float.NaN : f2;
        f3 = (i & 4) != 0 ? Float.NaN : f3;
        f4 = (i & 8) != 0 ? Float.NaN : f4;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = true;
    }

    @Override // defpackage.aa2
    public final w92 d() {
        gm3 gm3Var = new gm3();
        gm3Var.p = this.a;
        gm3Var.q = this.b;
        gm3Var.r = this.c;
        gm3Var.s = this.d;
        gm3Var.t = this.e;
        return gm3Var;
    }

    @Override // defpackage.aa2
    public final void e(w92 w92Var) {
        gm3 gm3Var = (gm3) w92Var;
        gm3Var.p = this.a;
        gm3Var.q = this.b;
        gm3Var.r = this.c;
        gm3Var.s = this.d;
        gm3Var.t = this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fm3)) {
            return false;
        }
        fm3 fm3Var = (fm3) obj;
        return pq0.a(this.a, fm3Var.a) && pq0.a(this.b, fm3Var.b) && pq0.a(this.c, fm3Var.c) && pq0.a(this.d, fm3Var.d) && this.e == fm3Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + s82.j(s82.j(s82.j(Float.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31);
    }
}
