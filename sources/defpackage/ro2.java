package defpackage;

import android.view.animation.BaseInterpolator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ro2 {
    public int a;
    public int b;
    public BaseInterpolator c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ro2)) {
            return false;
        }
        ro2 ro2Var = (ro2) obj;
        return this.a == ro2Var.a && this.b == ro2Var.b && um1.d(this.c, ro2Var.c);
    }

    public final int hashCode() {
        int iE = pk4.e(this.b, Integer.hashCode(this.a) * 31, 31);
        BaseInterpolator baseInterpolator = this.c;
        return iE + (baseInterpolator == null ? 0 : baseInterpolator.hashCode());
    }

    public final String toString() {
        int i = this.a;
        int i2 = this.b;
        BaseInterpolator baseInterpolator = this.c;
        StringBuilder sbV = s82.v(i, i2, "AnimData(from=", ", to=", ", interpolator=");
        sbV.append(baseInterpolator);
        sbV.append(")");
        return sbV.toString();
    }
}
