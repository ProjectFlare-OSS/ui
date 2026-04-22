package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y {
    public final String a;
    public final String b;
    public final Drawable c;
    public final a0 d;
    public final Object e;

    public y(String str, String str2, Drawable drawable, a0 a0Var, Object obj) {
        str.getClass();
        str2.getClass();
        obj.getClass();
        this.a = str;
        this.b = str2;
        this.c = drawable;
        this.d = a0Var;
        this.e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return um1.d(this.a, yVar.a) && um1.d(this.b, yVar.b) && this.c.equals(yVar.c) && this.d == yVar.d && um1.d(this.e, yVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + s82.k(this.a.hashCode() * 31, this.b, 31)) * 961)) * 31);
    }

    public final String toString() {
        StringBuilder sbT = pk4.t("Item(packageName=", this.a, ", name=", this.b, ", icon=");
        sbT.append(this.c);
        sbT.append(", clickIntent=, type=");
        sbT.append(this.d);
        sbT.append(", data=");
        sbT.append(this.e);
        sbT.append(")");
        return sbT.toString();
    }
}
