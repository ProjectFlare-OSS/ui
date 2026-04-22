package ads_mobile_sdk;

import android.widget.ImageView;
import defpackage.a94;
import defpackage.id2;
import defpackage.pk4;
import defpackage.yg3;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i12 {
    public final String a;
    public final rh2 b;
    public final defpackage.a6 c;
    public final defpackage.h6 d;
    public final defpackage.k6 e;
    public final boolean f;
    public final List g;
    public final boolean h;
    public final id2 i;
    public final yg3 j;
    public final a94 k;
    public final String l;
    public final boolean m;
    public final ImageView.ScaleType n;
    public final int o;

    public i12(String str, rh2 rh2Var, defpackage.a6 a6Var, defpackage.h6 h6Var, defpackage.k6 k6Var, boolean z, List list, boolean z2, id2 id2Var, yg3 yg3Var, a94 a94Var, String str2, boolean z3, ImageView.ScaleType scaleType, int i) {
        str.getClass();
        rh2Var.getClass();
        a6Var.getClass();
        k6Var.getClass();
        id2Var.getClass();
        str2.getClass();
        scaleType.getClass();
        this.a = str;
        this.b = rh2Var;
        this.c = a6Var;
        this.d = h6Var;
        this.e = k6Var;
        this.f = z;
        this.g = list;
        this.h = z2;
        this.i = id2Var;
        this.j = yg3Var;
        this.k = a94Var;
        this.l = str2;
        this.m = z3;
        this.n = scaleType;
        this.o = i;
    }

    public final String a() {
        return this.a;
    }

    public final yg3 b() {
        return this.j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i12)) {
            return false;
        }
        i12 i12Var = (i12) obj;
        return defpackage.um1.d(this.a, i12Var.a) && this.b == i12Var.b && this.c == i12Var.c && defpackage.um1.d(this.d, i12Var.d) && defpackage.um1.d(this.e, i12Var.e) && this.f == i12Var.f && defpackage.um1.d(this.g, i12Var.g) && this.h == i12Var.h && this.i == i12Var.i && defpackage.um1.d(this.j, i12Var.j) && defpackage.um1.d(this.k, i12Var.k) && defpackage.um1.d(this.l, i12Var.l) && this.m == i12Var.m && this.n == i12Var.n && this.o == i12Var.o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        defpackage.h6 h6Var = this.d;
        int iHashCode2 = (this.e.hashCode() + ((iHashCode + (h6Var == null ? 0 : h6Var.hashCode())) * 31)) * 31;
        boolean z = this.f;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = (iHashCode2 + r0) * 31;
        List list = this.g;
        int iHashCode3 = (i + (list == null ? 0 : list.hashCode())) * 31;
        boolean z2 = this.h;
        ?? r02 = z2;
        if (z2) {
            r02 = 1;
        }
        int iHashCode4 = (this.i.hashCode() + ((iHashCode3 + r02) * 31)) * 31;
        yg3 yg3Var = this.j;
        int iHashCode5 = (iHashCode4 + (yg3Var == null ? 0 : yg3Var.hashCode())) * 31;
        a94 a94Var = this.k;
        int iC = defpackage.rd.c(this.l, (iHashCode5 + (a94Var != null ? a94Var.hashCode() : 0)) * 31);
        boolean z3 = this.m;
        return Integer.hashCode(this.o) + ((this.n.hashCode() + ((iC + (z3 ? 1 : z3)) * 31)) * 31);
    }

    public final String toString() {
        String str = this.a;
        rh2 rh2Var = this.b;
        defpackage.a6 a6Var = this.c;
        defpackage.h6 h6Var = this.d;
        defpackage.k6 k6Var = this.e;
        boolean z = this.f;
        List list = this.g;
        boolean z2 = this.h;
        id2 id2Var = this.i;
        yg3 yg3Var = this.j;
        a94 a94Var = this.k;
        String str2 = this.l;
        boolean z3 = this.m;
        ImageView.ScaleType scaleType = this.n;
        int i = this.o;
        StringBuilder sb = new StringBuilder("OutOfContextTestingConfiguration(adUnitId=");
        sb.append(str);
        sb.append(", format=");
        sb.append(rh2Var);
        sb.append(", adChoicesPosition=");
        sb.append(a6Var);
        sb.append(", adRequest=");
        sb.append(h6Var);
        sb.append(", adSize=");
        sb.append(k6Var);
        sb.append(", customMuteThisAd=");
        sb.append(z);
        sb.append(", customNativeTemplates=");
        sb.append(list);
        sb.append(", isImageLoadingDisabled=");
        sb.append(z2);
        sb.append(", mediaAspectRatio=");
        sb.append(id2Var);
        sb.append(", serverSideVerificationOptions=");
        sb.append(yg3Var);
        sb.append(", videoOptions=");
        sb.append(a94Var);
        sb.append(", bannerPosition=");
        sb.append(str2);
        sb.append(", isImmersiveMode=");
        sb.append(z3);
        sb.append(", imageScaleType=");
        sb.append(scaleType);
        sb.append(", widthConstraint=");
        return pk4.n(sb, i, ")");
    }
}
