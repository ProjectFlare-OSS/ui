package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k6 {
    public static final k6 g = new k6(320, 50, 56, "320x50_mb");
    public static final k6 h;
    public final int a;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final String f;

    static {
        new k6(468, 60);
        new k6(320, 100);
        new k6(728, 90);
        new k6(300, 250);
        h = new k6(-3, -4, 56, "320x50_mb");
    }

    public k6(int i, int i2, int i3, String str) {
        str = (i3 & 4) != 0 ? null : str;
        boolean z = (i3 & 8) == 0;
        boolean z2 = (i3 & 16) == 0;
        boolean z3 = (i3 & 32) == 0;
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = z2;
        this.e = z3;
        if (str == null) {
            str = i + "x" + i2 + "_as";
        }
        this.f = str;
        if (i < 0 && i != -3) {
            xw.o(pk4.k(i, "Invalid width for AdSize: "));
            throw null;
        }
        if (i2 < 0 && i2 != -4) {
            xw.o(pk4.k(i2, "Invalid height for AdSize: "));
            throw null;
        }
        if (z2 && z) {
            xw.l("AdSize cannot be both inline and anchored adaptive");
            throw null;
        }
        if (z2 && z3) {
            xw.l("AdSize cannot be both inline and large anchored adaptive");
            throw null;
        }
        if (z && z3) {
            xw.l("AdSize cannot be both anchored and large anchored adaptive");
            throw null;
        }
        if (!z2 || i2 >= 1) {
            return;
        }
        xw.l("An inline AdSize must have a positive height");
        throw null;
    }

    public final boolean a() {
        return this.a == -3 && this.b == -4;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k6)) {
            return false;
        }
        k6 k6Var = (k6) obj;
        return this.a == k6Var.a && this.b == k6Var.b && um1.d(this.f, k6Var.f);
    }

    public final int hashCode() {
        return Objects.hash(this.f, Boolean.valueOf(a()));
    }

    public final String toString() {
        return s82.y(this.f, " ", a() ? "fluid" : "");
    }

    public k6(int i, int i2) {
        this(i, i2, 56, null);
    }
}
