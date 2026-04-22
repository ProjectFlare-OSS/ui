package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class o20 {
    public final String a;
    public final String b;
    public final Drawable c;

    public o20(String str, String str2, Drawable drawable) {
        this.a = str;
        this.b = str2;
        this.c = drawable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o20)) {
            return false;
        }
        o20 o20Var = (o20) obj;
        return this.a.equals(o20Var.a) && this.b.equals(o20Var.b) && this.c.equals(o20Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + s82.k(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sbT = pk4.t("ChildData(packageName=", this.a, ", activityName=", this.b, ", icon=");
        sbT.append(this.c);
        sbT.append(")");
        return sbT.toString();
    }
}
