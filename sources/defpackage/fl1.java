package defpackage;

import android.graphics.Insets;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fl1 {
    public static final fl1 e = new fl1(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public fl1(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static fl1 a(fl1 fl1Var, fl1 fl1Var2) {
        return c(Math.max(fl1Var.a, fl1Var2.a), Math.max(fl1Var.b, fl1Var2.b), Math.max(fl1Var.c, fl1Var2.c), Math.max(fl1Var.d, fl1Var2.d));
    }

    public static fl1 b(fl1 fl1Var, fl1 fl1Var2) {
        return c(Math.min(fl1Var.a, fl1Var2.a), Math.min(fl1Var.b, fl1Var2.b), Math.min(fl1Var.c, fl1Var2.c), Math.min(fl1Var.d, fl1Var2.d));
    }

    public static fl1 c(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new fl1(i, i2, i3, i4);
    }

    public static fl1 d(Insets insets) {
        return c(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets e() {
        return wk.k(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fl1.class != obj.getClass()) {
            return false;
        }
        fl1 fl1Var = (fl1) obj;
        return this.d == fl1Var.d && this.a == fl1Var.a && this.c == fl1Var.c && this.b == fl1Var.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.a);
        sb.append(", top=");
        sb.append(this.b);
        sb.append(", right=");
        sb.append(this.c);
        sb.append(", bottom=");
        return s82.s(sb, this.d, '}');
    }
}
