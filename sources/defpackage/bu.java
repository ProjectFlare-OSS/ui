package defpackage;

import android.graphics.drawable.Drawable;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bu implements Serializable {
    public final String a;
    public final String b;
    public final Drawable c;
    public boolean d;

    public bu(String str, String str2, Drawable drawable, boolean z) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = drawable;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bu)) {
            return false;
        }
        bu buVar = (bu) obj;
        return this.a.equals(buVar.a) && um1.d(this.b, buVar.b) && this.c.equals(buVar.c) && this.d == buVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + s82.k(this.a.hashCode() * 31, this.b, 31)) * 31);
    }

    public final String toString() {
        boolean z = this.d;
        StringBuilder sbT = pk4.t("BlacklistData(packageName=", this.a, ", appName=", this.b, ", appIcon=");
        sbT.append(this.c);
        sbT.append(", isChecked=");
        sbT.append(z);
        sbT.append(")");
        return sbT.toString();
    }
}
