package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g22 {
    public String a;
    public String b;
    public String c;
    public Runnable d;
    public Runnable e;
    public int f;
    public int g;
    public int h;
    public Drawable i;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g22)) {
            return false;
        }
        g22 g22Var = (g22) obj;
        return um1.d(this.a, g22Var.a) && um1.d(this.b, g22Var.b) && um1.d(this.c, g22Var.c) && um1.d(this.d, g22Var.d) && um1.d(this.e, g22Var.e) && this.f == g22Var.f && this.g == g22Var.g && this.h == g22Var.h && um1.d(this.i, g22Var.i);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Runnable runnable = this.d;
        int iHashCode4 = (iHashCode3 + (runnable == null ? 0 : runnable.hashCode())) * 31;
        Runnable runnable2 = this.e;
        int iE = pk4.e(this.h, pk4.e(this.g, pk4.e(this.f, (iHashCode4 + (runnable2 == null ? 0 : runnable2.hashCode())) * 31, 31), 31), 31);
        Drawable drawable = this.i;
        return iE + (drawable != null ? drawable.hashCode() : 0);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        Runnable runnable = this.d;
        Runnable runnable2 = this.e;
        int i = this.f;
        int i2 = this.g;
        int i3 = this.h;
        Drawable drawable = this.i;
        StringBuilder sbT = pk4.t("Params(text=", str, ", positiveBtnText=", str2, ", negativeBtnText=");
        sbT.append(str3);
        sbT.append(", positiveBtnRunnable=");
        sbT.append(runnable);
        sbT.append(", negativeBtnRunnable=");
        sbT.append(runnable2);
        sbT.append(", backgroundColor=");
        sbT.append(i);
        sbT.append(", textColor=");
        sbT.append(i2);
        sbT.append(", accentColor=");
        sbT.append(i3);
        sbT.append(", icon=");
        sbT.append(drawable);
        sbT.append(")");
        return sbT.toString();
    }
}
