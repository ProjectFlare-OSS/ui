package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hp2 {
    public final int a;
    public final int b;
    public final long c;
    public final ey3 d;
    public final dt2 e;
    public final pw1 f;
    public final int g;
    public final int h;
    public final qy3 i;

    public hp2(int i, int i2, long j, ey3 ey3Var, dt2 dt2Var, pw1 pw1Var, int i3, int i4, qy3 qy3Var) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = ey3Var;
        this.e = dt2Var;
        this.f = pw1Var;
        this.g = i3;
        this.h = i4;
        this.i = qy3Var;
        if (ty3.a(j, ty3.c) || ty3.c(j) >= 0.0f) {
            return;
        }
        nk1.b("lineHeight can't be negative (" + ty3.c(j) + ')');
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hp2)) {
            return false;
        }
        hp2 hp2Var = (hp2) obj;
        return this.a == hp2Var.a && this.b == hp2Var.b && ty3.a(this.c, hp2Var.c) && um1.d(this.d, hp2Var.d) && um1.d(this.e, hp2Var.e) && um1.d(this.f, hp2Var.f) && this.g == hp2Var.g && this.h == hp2Var.h && um1.d(this.i, hp2Var.i);
    }

    public final int hashCode() {
        int iE = pk4.e(this.b, Integer.hashCode(this.a) * 31, 31);
        uy3[] uy3VarArr = ty3.b;
        int iH = pk4.h(iE, this.c, 31);
        ey3 ey3Var = this.d;
        int iHashCode = (iH + (ey3Var != null ? ey3Var.hashCode() : 0)) * 31;
        dt2 dt2Var = this.e;
        int iHashCode2 = (iHashCode + (dt2Var != null ? dt2Var.hashCode() : 0)) * 31;
        pw1 pw1Var = this.f;
        int iE2 = pk4.e(this.h, pk4.e(this.g, (iHashCode2 + (pw1Var != null ? pw1Var.hashCode() : 0)) * 31, 31), 31);
        qy3 qy3Var = this.i;
        return iE2 + (qy3Var != null ? qy3Var.hashCode() : 0);
    }

    public final String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) px3.a(this.a)) + ", textDirection=" + ((Object) xx3.a(this.b)) + ", lineHeight=" + ((Object) ty3.d(this.c)) + ", textIndent=" + this.d + ", platformStyle=" + this.e + ", lineHeightStyle=" + this.f + ", lineBreak=" + ((Object) lw1.a(this.g)) + ", hyphens=" + ((Object) kh1.a(this.h)) + ", textMotion=" + this.i + ')';
    }
}
