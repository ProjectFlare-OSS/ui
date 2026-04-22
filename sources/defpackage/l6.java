package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class l6 {
    public final int a;
    public final int b;
    public final String c;

    static {
        int i = 320;
        new l6(i, "320x50_mb", 50);
        String str = null;
        new l6(468, str, 60);
        new l6(i, str, 100);
        new l6(728, str, 90);
        new l6(300, str, 250);
        int i2 = -3;
        new l6(i2, "fluid", -4);
        int i3 = 0;
        new l6(i2, "search_v2", i3);
        new l6(i3, "invalid", i3);
        int i4 = 160;
        new l6(i4, "160x600_as", 600);
    }

    public l6(int i, int i2, String str, boolean z, boolean z2) {
        this.a = i;
        this.b = i2;
        if (str == null) {
            str = i + "x" + i2 + "_as";
        }
        this.c = str;
        if (i < 0 && i != -3) {
            xw.o(pk4.k(i, "Invalid width for AdSize: "));
            throw null;
        }
        if (i2 < 0 && i2 != -4) {
            xw.o(pk4.k(i2, "Invalid height for AdSize: "));
            throw null;
        }
        if (z && z2) {
            xw.l("AdSize cannot be both inline and anchored adaptive");
            throw null;
        }
        if (!z2 || i2 >= 1) {
            return;
        }
        xw.l("An inline AdSize must have a positive height");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l6)) {
            return false;
        }
        l6 l6Var = (l6) obj;
        return this.a == l6Var.a && this.b == l6Var.b && um1.d(this.c, l6Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return this.c;
    }

    public /* synthetic */ l6(int i, String str, int i2) {
        this(i, i2, str, false, false);
    }
}
