package ads_mobile_sdk;

import android.graphics.Rect;
import defpackage.as4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f93 {
    public final h93 a;
    public final boolean b;
    public final int c;
    public final Rect d;
    public final boolean e;
    public final Rect f;
    public final Rect g;
    public final boolean h;
    public final Rect i;
    public final boolean j;
    public final Rect k;

    public f93(h93 h93Var, boolean z, int i, Rect rect, boolean z2, Rect rect2, Rect rect3, boolean z3, Rect rect4, boolean z4, Rect rect5) {
        h93Var.getClass();
        rect.getClass();
        rect2.getClass();
        rect3.getClass();
        rect4.getClass();
        rect5.getClass();
        this.a = h93Var;
        this.b = z;
        this.c = i;
        this.d = rect;
        this.e = z2;
        this.f = rect2;
        this.g = rect3;
        this.h = z3;
        this.i = rect4;
        this.j = z4;
        this.k = rect5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f93)) {
            return false;
        }
        f93 f93Var = (f93) obj;
        return this.a == f93Var.a && this.b == f93Var.b && this.c == f93Var.c && defpackage.um1.d(this.d, f93Var.d) && this.e == f93Var.e && defpackage.um1.d(this.f, f93Var.f) && defpackage.um1.d(this.g, f93Var.g) && this.h == f93Var.h && defpackage.um1.d(this.i, f93Var.i) && this.j == f93Var.j && defpackage.um1.d(this.k, f93Var.k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        boolean z = this.b;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int iHashCode2 = (this.d.hashCode() + as4.b(this.c, (iHashCode + r1) * 31)) * 31;
        boolean z2 = this.e;
        ?? r0 = z2;
        if (z2) {
            r0 = 1;
        }
        int iHashCode3 = (this.g.hashCode() + ((this.f.hashCode() + ((iHashCode2 + r0) * 31)) * 31)) * 31;
        boolean z3 = this.h;
        ?? r02 = z3;
        if (z3) {
            r02 = 1;
        }
        int iHashCode4 = (this.i.hashCode() + ((iHashCode3 + r02) * 31)) * 31;
        boolean z4 = this.j;
        return this.k.hashCode() + ((iHashCode4 + (z4 ? 1 : z4)) * 31);
    }

    public final String toString() {
        return "ViewabilityEvent(viewabilityUpdateEvent=" + this.a + ", isVisible=" + this.b + ", windowVisibility=" + this.c + ", adPosition=" + this.d + ", isAttachedToWindow=" + this.e + ", screenPosition=" + this.f + ", globalVisibleBox=" + this.g + ", globalVisibleBoxVisible=" + this.h + ", localVisibleBox=" + this.i + ", localVisibleBoxVisible=" + this.j + ", hitRect=" + this.k + ")";
    }
}
