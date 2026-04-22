package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m44 {
    public final d61 a;
    public final int b;
    public final int c;
    public final Object d;

    public m44(um1 um1Var, d61 d61Var, int i, int i2, Object obj) {
        this.a = d61Var;
        this.b = i;
        this.c = i2;
        this.d = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m44)) {
            return false;
        }
        m44 m44Var = (m44) obj;
        return um1.d(null, null) && um1.d(this.a, m44Var.a) && this.b == m44Var.b && this.c == m44Var.c && um1.d(this.d, m44Var.d);
    }

    public final int hashCode() {
        int iE = pk4.e(this.c, pk4.e(this.b, ((0 * 31) + this.a.a) * 31, 31), 31);
        Object obj = this.d;
        return iE + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TypefaceRequest(fontFamily=");
        sb.append((Object) null);
        sb.append(", fontWeight=");
        sb.append(this.a);
        sb.append(", fontStyle=");
        String str = "Invalid";
        int i = this.b;
        sb.append((Object) (i == 0 ? "Normal" : i == 1 ? "Italic" : "Invalid"));
        sb.append(", fontSynthesis=");
        int i2 = this.c;
        if (i2 == 0) {
            str = "None";
        } else if (i2 == 1) {
            str = "Weight";
        } else if (i2 == 2) {
            str = "Style";
        } else if (i2 == 65535) {
            str = "All";
        }
        sb.append((Object) str);
        sb.append(", resourceLoaderCacheKey=");
        sb.append(this.d);
        sb.append(')');
        return sb.toString();
    }
}
