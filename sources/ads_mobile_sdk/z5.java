package ads_mobile_sdk;

import android.graphics.Insets;
import android.os.Build;
import defpackage.as4;
import defpackage.d25;
import defpackage.pl3;
import defpackage.s82;
import defpackage.y25;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z5 implements d25 {
    public final String a;
    public final float b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final Insets g;
    public final String h;
    public final Boolean i;
    public final String j;
    public final String k;
    public final List l;
    public final qk2 m;
    public final boolean n;

    public z5(String str, float f, int i, int i2, int i3, int i4, Insets insets, String str2, Boolean bool, String str3, String str4, ArrayList arrayList, qk2 qk2Var, boolean z) {
        str.getClass();
        arrayList.getClass();
        this.a = str;
        this.b = f;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = insets;
        this.h = str2;
        this.i = bool;
        this.j = str3;
        this.k = str4;
        this.l = arrayList;
        this.m = qk2Var;
        this.n = z;
    }

    @Override // defpackage.d25
    public final void a(pl3 pl3Var) {
        Insets insets;
        pl3Var.getClass();
        pl3Var.f = this.a;
        pl3Var.i = this.b;
        pl3Var.k = this.d;
        pl3Var.j = this.c;
        pl3Var.m = this.f;
        pl3Var.l = this.e;
        if (Build.VERSION.SDK_INT >= 30 && (insets = this.g) != null) {
            pl3Var.t = Integer.valueOf(insets.left);
            pl3Var.u = Integer.valueOf(this.g.top);
            pl3Var.v = Integer.valueOf(this.g.right);
            pl3Var.w = Integer.valueOf(this.g.bottom);
        }
        pl3Var.d = this.h;
        pl3Var.e = this.i;
        pl3Var.g = this.j;
        pl3Var.h = this.k;
        pl3Var.b.addAll(this.l);
        qk2 qk2Var = this.m;
        if (qk2Var != null) {
            pl3Var.x = Integer.valueOf(qk2Var.a);
            pl3Var.y = Integer.valueOf(this.m.b);
            pl3Var.z = Integer.valueOf(this.m.d);
            pl3Var.A = Integer.valueOf(this.m.c);
        }
        pl3Var.c = this.n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z5)) {
            return false;
        }
        z5 z5Var = (z5) obj;
        return defpackage.um1.d(this.a, z5Var.a) && Float.compare(this.b, z5Var.b) == 0 && this.c == z5Var.c && this.d == z5Var.d && this.e == z5Var.e && this.f == z5Var.f && defpackage.um1.d(this.g, z5Var.g) && defpackage.um1.d(this.h, z5Var.h) && defpackage.um1.d(this.i, z5Var.i) && defpackage.um1.d(this.j, z5Var.j) && defpackage.um1.d(this.k, z5Var.k) && defpackage.um1.d(this.l, z5Var.l) && defpackage.um1.d(this.m, z5Var.m) && this.n == z5Var.n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    public final int hashCode() {
        int iB = as4.b(this.f, as4.b(this.e, as4.b(this.d, as4.b(this.c, s82.j(this.a.hashCode() * 31, this.b, 31)))));
        Insets insets = this.g;
        int iHashCode = (iB + (insets == null ? 0 : insets.hashCode())) * 31;
        String str = this.h;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.i;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.j;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.k;
        int iC = y25.c((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31, this.l);
        qk2 qk2Var = this.m;
        int iHashCode5 = (iC + (qk2Var != null ? qk2Var.hashCode() : 0)) * 31;
        boolean z = this.n;
        ?? r4 = z;
        if (z) {
            r4 = 1;
        }
        return iHashCode5 + r4;
    }

    public final String toString() {
        return "AdSizeSignal(formatString=" + this.a + ", screenDensity=" + this.b + ", screenWidth=" + this.c + ", screenHeight=" + this.d + ", screenWidthDip=" + this.e + ", screenHeightDip=" + this.f + ", safeAreaMarginsDip=" + this.g + ", responsiveAutoFormat=" + this.h + ", isInlineAdaptive=" + this.i + ", fluidType=" + this.j + ", multipleAdSizeString=" + this.k + ", supportedAdSizes=" + this.l + ", roundedCornerRadii=" + this.m + ", isGreaterThanMaxAllowedBannerSize=" + this.n + ")";
    }
}
