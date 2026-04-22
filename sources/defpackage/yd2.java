package defpackage;

import android.content.res.ColorStateList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yd2 {
    public final int a;
    public final int b;
    public final ColorStateList c;

    public yd2(int i, int i2, ColorStateList colorStateList) {
        this.a = i;
        this.b = i2;
        this.c = colorStateList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yd2)) {
            return false;
        }
        yd2 yd2Var = (yd2) obj;
        return this.a == yd2Var.a && this.b == yd2Var.b && um1.d(this.c, yd2Var.c);
    }

    public final int hashCode() {
        int iE = pk4.e(this.b, Integer.hashCode(this.a) * 31, 31);
        ColorStateList colorStateList = this.c;
        return iE + (colorStateList == null ? 0 : colorStateList.hashCode());
    }

    public final String toString() {
        StringBuilder sbV = s82.v(this.a, this.b, "NativeTemplateStyle(primaryTextColor=", ", ctaTextColor=", ", ctaBackgroundColor=");
        sbV.append(this.c);
        sbV.append(")");
        return sbV.toString();
    }
}
