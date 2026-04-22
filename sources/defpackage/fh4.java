package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fh4 {
    public final Object a;
    public final int b;
    public eh4 c;
    public final String d;
    public final Drawable e;

    public fh4(Object obj, int i, eh4 eh4Var, String str, Drawable drawable) {
        obj.getClass();
        this.a = obj;
        this.b = i;
        this.c = eh4Var;
        this.d = str;
        this.e = drawable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fh4)) {
            return false;
        }
        fh4 fh4Var = (fh4) obj;
        return um1.d(this.a, fh4Var.a) && this.b == fh4Var.b && this.c == fh4Var.c && this.d.equals(fh4Var.d) && um1.d(this.e, fh4Var.e);
    }

    public final int hashCode() {
        int iK = s82.k((this.c.hashCode() + pk4.e(this.b, this.a.hashCode() * 31, 31)) * 31, this.d, 31);
        Drawable drawable = this.e;
        return iK + (drawable == null ? 0 : drawable.hashCode());
    }

    public final String toString() {
        return "WrapperItemListData(id=" + this.a + ", itemType=" + this.b + ", categoryId=" + this.c + ", text=" + this.d + ", icon=" + this.e + ")";
    }
}
