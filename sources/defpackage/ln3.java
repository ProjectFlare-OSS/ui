package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ln3 {
    public final Enum a;
    public final int b;
    public dn3 c;
    public final String d;
    public final Drawable e;

    public ln3(Enum r1, int i, dn3 dn3Var, String str, Drawable drawable) {
        this.a = r1;
        this.b = i;
        this.c = dn3Var;
        this.d = str;
        this.e = drawable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ln3)) {
            return false;
        }
        ln3 ln3Var = (ln3) obj;
        return this.a.equals(ln3Var.a) && this.b == ln3Var.b && this.c == ln3Var.c && this.d.equals(ln3Var.d) && um1.d(this.e, ln3Var.e);
    }

    public final int hashCode() {
        int iK = s82.k((this.c.hashCode() + pk4.e(this.b, this.a.hashCode() * 31, 31)) * 31, this.d, 31);
        Drawable drawable = this.e;
        return iK + (drawable == null ? 0 : drawable.hashCode());
    }

    public final String toString() {
        return "SliderTypeListData(id=" + this.a + ", itemType=" + this.b + ", categoryId=" + this.c + ", text=" + this.d + ", icon=" + this.e + ")";
    }
}
