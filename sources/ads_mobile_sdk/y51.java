package ads_mobile_sdk;

import defpackage.as4;
import defpackage.pk4;
import defpackage.y25;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y51 {
    public final String a;
    public final List b;
    public final int c;
    public final int d;
    public final int e;
    public final long f;
    public final defpackage.a6 g;
    public final boolean h;

    public y51(String str, List list, int i, int i2, int i3, long j, defpackage.a6 a6Var, boolean z) {
        str.getClass();
        list.getClass();
        a6Var.getClass();
        this.a = str;
        this.b = list;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = j;
        this.g = a6Var;
        this.h = z;
    }

    public final long a() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y51)) {
            return false;
        }
        y51 y51Var = (y51) obj;
        return defpackage.um1.d(this.a, y51Var.a) && defpackage.um1.d(this.b, y51Var.b) && this.c == y51Var.c && this.d == y51Var.d && this.e == y51Var.e && defpackage.es0.d(this.f, y51Var.f) && this.g == y51Var.g && this.h == y51Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    public final int hashCode() {
        int iB = as4.b(this.e, as4.b(this.d, as4.b(this.c, y25.c(this.a.hashCode() * 31, this.b))));
        long j = this.f;
        int i = defpackage.es0.d;
        int iHashCode = (this.g.hashCode() + pk4.h(iB, j, 31)) * 31;
        boolean z = this.h;
        ?? r5 = z;
        if (z) {
            r5 = 1;
        }
        return iHashCode + r5;
    }

    public final String toString() {
        return "InternalAttributionInfo(text=" + this.a + ", icons=" + this.b + ", backgroundColor=" + this.c + ", textColor=" + this.d + ", textSize=" + this.e + ", animationInterval=" + defpackage.es0.k(this.f) + ", attributionInfoPlacement=" + this.g + ", allowPubRendering=" + this.h + ")";
    }
}
