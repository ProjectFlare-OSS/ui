package ads_mobile_sdk;

import android.graphics.Point;
import android.graphics.Rect;
import defpackage.as4;
import defpackage.s82;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uh2 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final ur f;
    public final Rect g;
    public final defpackage.gm2 h;
    public final defpackage.gm2 i;

    public uh2(int i, int i2, int i3, int i4, boolean z, ur urVar, Rect rect, defpackage.gm2 gm2Var, defpackage.gm2 gm2Var2) {
        urVar.getClass();
        rect.getClass();
        gm2Var.getClass();
        gm2Var2.getClass();
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = z;
        this.f = urVar;
        this.g = rect;
        this.h = gm2Var;
        this.i = gm2Var2;
    }

    public final Point a() {
        Rect rect = this.g;
        int i = rect.left + this.c;
        int i2 = rect.top + this.d;
        if (!this.e) {
            defpackage.gm2 gm2Var = this.i;
            int iIntValue = ((Number) gm2Var.a).intValue();
            int iIntValue2 = ((Number) gm2Var.b).intValue();
            int iIntValue3 = ((Number) this.h.a).intValue();
            if (i < 0) {
                i = 0;
            } else {
                int i3 = this.a;
                if (i + i3 > iIntValue3) {
                    i = iIntValue3 - i3;
                }
            }
            if (i2 < iIntValue) {
                i2 = iIntValue;
            } else {
                int i4 = this.b;
                if (i2 + i4 > iIntValue2) {
                    i2 = iIntValue2 - i4;
                }
            }
        }
        return new Point(i, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uh2)) {
            return false;
        }
        uh2 uh2Var = (uh2) obj;
        return this.a == uh2Var.a && this.b == uh2Var.b && this.c == uh2Var.c && this.d == uh2Var.d && this.e == uh2Var.e && this.f == uh2Var.f && defpackage.um1.d(this.g, uh2Var.g) && defpackage.um1.d(this.h, uh2Var.h) && defpackage.um1.d(this.i, uh2Var.i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    public final int hashCode() {
        int iB = as4.b(this.d, as4.b(this.c, as4.b(this.b, Integer.hashCode(this.a) * 31)));
        boolean z = this.e;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((iB + r1) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        int i = this.a;
        int i2 = this.b;
        int i3 = this.c;
        int i4 = this.d;
        boolean z = this.e;
        ur urVar = this.f;
        Rect rect = this.g;
        defpackage.gm2 gm2Var = this.h;
        defpackage.gm2 gm2Var2 = this.i;
        StringBuilder sbV = s82.v(i, i2, "ResizeParams(widthDips=", ", heightDips=", ", offsetXDips=");
        sbV.append(i3);
        sbV.append(", offsetYDips=");
        sbV.append(i4);
        sbV.append(", allowOffScreen=");
        sbV.append(z);
        sbV.append(", closeButtonPosition=");
        sbV.append(urVar);
        sbV.append(", originalAdPosition=");
        sbV.append(rect);
        sbV.append(", activityWindowDimensions=");
        sbV.append(gm2Var);
        sbV.append(", activityVerticalLimits=");
        sbV.append(gm2Var2);
        sbV.append(")");
        return sbV.toString();
    }
}
