package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dv {
    public int a;
    public String b;
    public Drawable c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dv)) {
            return false;
        }
        dv dvVar = (dv) obj;
        return this.a == dvVar.a && this.b.equals(dvVar.b) && this.c.equals(dvVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + s82.k(Integer.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        return "BottomNavItem(id=" + this.a + ", title=" + this.b + ", icon=" + this.c + ")";
    }
}
