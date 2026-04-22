package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ys3 {

    @wg3("style_id")
    private final String a;

    @wg3("author_user_id")
    private final String b;

    @wg3("author_user_name")
    private final String c;

    @wg3("time_created_utc")
    private final long d;

    @wg3("style_name")
    private String e;

    @wg3("num_favorites")
    private int f = 0;

    @wg3("is_favorited")
    private boolean g = false;

    @wg3("style_type")
    private String h = "user";

    @wg3("style_data")
    private final ji0 i;

    public ys3(String str, String str2, String str3, long j, String str4, ji0 ji0Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = str4;
        this.i = ji0Var;
    }

    public final String a() {
        return this.c;
    }

    public final ji0 b() {
        return this.i;
    }

    public final int c() {
        return this.f;
    }

    public final xs3 d(Map map, Context context, String str) {
        boolean zD = um1.d(this.h, "preset");
        ji0 ji0Var = this.i;
        ji0Var.getClass();
        int[] iArrX = ji0Var.x();
        int length = iArrX != null ? iArrX.length : 0;
        xs3 xs3Var = xs3.a;
        if (zD && length <= 1) {
            return xs3Var;
        }
        xs3 xs3Var2 = xs3.c;
        if (zD && length > 1) {
            return xs3Var2;
        }
        ji0 ji0Var2 = this.i;
        ji0Var2.getClass();
        String[] strArr = (String[]) ji0Var2.j(map).toArray(new String[0]);
        ArrayList arrayListM = vk5.m(k63.class);
        strArr.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet(y32.L(strArr.length));
        bm.n0(strArr, linkedHashSet);
        linkedHashSet.retainAll(arrayListM);
        Set setG0 = l50.g0(linkedHashSet);
        this.i.getClass();
        int size = setG0.size();
        ji0 ji0Var3 = this.i;
        ji0Var3.getClass();
        String[] strArr2 = (String[]) ji0Var3.j(map).toArray(new String[0]);
        ArrayList arrayListM2 = vk5.m(j63.class);
        strArr2.getClass();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet(y32.L(strArr2.length));
        bm.n0(strArr2, linkedHashSet2);
        linkedHashSet2.retainAll(arrayListM2);
        Set setG02 = l50.g0(linkedHashSet2);
        ji0 ji0Var4 = this.i;
        ji0Var4.getClass();
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        linkedHashSet3.addAll(setG02);
        int iOrdinal = ji0Var4.a(context).ordinal();
        if (iOrdinal == 0) {
            linkedHashSet3.remove("gradient_accent_colors");
        } else {
            if (iOrdinal != 1) {
                ki4.a();
                return null;
            }
            linkedHashSet3.remove("primary_accent_color");
        }
        int size2 = linkedHashSet3.size();
        return (!setG02.contains("accent_color_type") && size2 <= 0) ? ((size > 1 || size2 > 0) && !str.equals(this.b)) ? xs3.b : xs3Var : xs3Var2;
    }

    public final String e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ys3)) {
            return false;
        }
        ys3 ys3Var = (ys3) obj;
        return um1.d(this.a, ys3Var.a) && um1.d(this.b, ys3Var.b) && um1.d(this.c, ys3Var.c) && this.d == ys3Var.d && um1.d(this.e, ys3Var.e) && this.f == ys3Var.f && this.g == ys3Var.g && um1.d(this.h, ys3Var.h) && um1.d(this.i, ys3Var.i);
    }

    public final String f() {
        return this.e;
    }

    public final long g() {
        return this.d;
    }

    public final boolean h() {
        return this.g;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iH = pk4.h((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, this.d, 31);
        String str3 = this.e;
        int iK = s82.k(nm4.e(pk4.e(this.f, (iH + (str3 == null ? 0 : str3.hashCode())) * 31, 31), 31, this.g), this.h, 31);
        ji0 ji0Var = this.i;
        return iK + (ji0Var != null ? ji0Var.hashCode() : 0);
    }

    public final void i(boolean z) {
        int i;
        if (this.g == z) {
            return;
        }
        this.g = z;
        if (z) {
            this.f++;
        } else {
            if (z || (i = this.f) <= 0) {
                return;
            }
            this.f = i - 1;
        }
    }

    public final void j(String str) {
        this.e = str;
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        long j = this.d;
        String str4 = this.e;
        int i = this.f;
        boolean z = this.g;
        String str5 = this.h;
        ji0 ji0Var = this.i;
        StringBuilder sbT = pk4.t("StyleDataEntityResponse(styleId=", str, ", authorUserId=", str2, ", authorUserName=");
        sbT.append(str3);
        sbT.append(", timeCreatedUtc=");
        sbT.append(j);
        sbT.append(", styleName=");
        sbT.append(str4);
        sbT.append(", numFavorites=");
        sbT.append(i);
        sbT.append(", isFavorited=");
        sbT.append(z);
        sbT.append(", styleType=");
        sbT.append(str5);
        sbT.append(", customStyleData=");
        sbT.append(ji0Var);
        sbT.append(")");
        return sbT.toString();
    }
}
