package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yy3 {
    public final ut3 a;
    public final int b;
    public final String c;
    public final vt3 d;
    public boolean e;
    public boolean f;

    public yy3(ut3 ut3Var, int i, String str, vt3 vt3Var) {
        ut3Var.getClass();
        this.a = ut3Var;
        this.b = i;
        this.c = str;
        this.d = vt3Var;
        this.e = false;
        this.f = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yy3)) {
            return false;
        }
        yy3 yy3Var = (yy3) obj;
        return this.a == yy3Var.a && this.b == yy3Var.b && this.c.equals(yy3Var.c) && this.d.equals(yy3Var.d) && this.e == yy3Var.e && this.f == yy3Var.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + nm4.e((this.d.hashCode() + s82.k(pk4.e(this.b, this.a.hashCode() * 31, 31), this.c, 31)) * 31, 31, this.e);
    }

    public final String toString() {
        return "ThemeData(style=" + this.a + ", panelRes=" + this.b + ", title=" + this.c + ", styleLogoData=" + this.d + ", isSelected=" + this.e + ", requiresPremium=" + this.f + ")";
    }
}
