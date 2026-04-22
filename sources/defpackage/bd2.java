package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bd2 {
    public int a = 0;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public float e = 0.0f;
    public Locale f = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bd2)) {
            return false;
        }
        bd2 bd2Var = (bd2) obj;
        return this.a == bd2Var.a && this.b == bd2Var.b && this.c == bd2Var.c && this.d == bd2Var.d && Float.compare(this.e, bd2Var.e) == 0 && um1.d(this.f, bd2Var.f);
    }

    public final int hashCode() {
        int iJ = s82.j(pk4.e(this.d, pk4.e(this.c, pk4.e(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), this.e, 31);
        Locale locale = this.f;
        return iJ + (locale == null ? 0 : locale.hashCode());
    }

    public final String toString() {
        int i = this.a;
        int i2 = this.b;
        int i3 = this.c;
        int i4 = this.d;
        float f = this.e;
        Locale locale = this.f;
        StringBuilder sbV = s82.v(i, i2, "DeviceConfig(screenWidthPx=", ", screenHeightPx=", ", orientation=");
        sbV.append(i3);
        sbV.append(", densityDpi=");
        sbV.append(i4);
        sbV.append(", fontScale=");
        sbV.append(f);
        sbV.append(", locale=");
        sbV.append(locale);
        sbV.append(")");
        return sbV.toString();
    }
}
