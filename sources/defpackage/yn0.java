package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yn0 {
    public final kz2 a;
    public final int b;
    public final int c;

    public yn0(kz2 kz2Var, int i, int i2) {
        vk5.e(kz2Var, "Null dependency anInterface.");
        this.a = kz2Var;
        this.b = i;
        this.c = i2;
    }

    public static yn0 a(kz2 kz2Var) {
        return new yn0(kz2Var, 1, 0);
    }

    public static yn0 b(Class cls) {
        return new yn0(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yn0)) {
            return false;
        }
        yn0 yn0Var = (yn0) obj;
        return this.a.equals(yn0Var.a) && this.b == yn0Var.b && this.c == yn0Var.c;
    }

    public final int hashCode() {
        return this.c ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.a);
        sb.append(", type=");
        int i = this.b;
        sb.append(i == 1 ? "required" : i == 0 ? "optional" : "set");
        sb.append(", injection=");
        int i2 = this.c;
        if (i2 == 0) {
            str = "direct";
        } else if (i2 == 1) {
            str = "provider";
        } else {
            if (i2 != 2) {
                xw.i(pk4.k(i2, "Unsupported injection: "));
                return null;
            }
            str = "deferred";
        }
        return pk4.p(sb, str, "}");
    }

    public yn0(int i, int i2, Class cls) {
        this(kz2.a(cls), i, i2);
    }
}
