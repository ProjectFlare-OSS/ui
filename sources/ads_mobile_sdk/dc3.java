package ads_mobile_sdk;

import defpackage.as4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dc3 {
    public final cc3 a;
    public final int b;
    public final int c;
    public final boolean d;

    public /* synthetic */ dc3(cc3 cc3Var, int i, int i2, int i3) {
        this(cc3Var, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2, false);
    }

    public final boolean a() {
        return this.a == cc3.DEFAULT;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dc3)) {
            return false;
        }
        dc3 dc3Var = (dc3) obj;
        return this.a == dc3Var.a && this.b == dc3Var.b && this.c == dc3Var.c && this.d == dc3Var.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public final int hashCode() {
        int iB = as4.b(this.c, as4.b(this.b, this.a.hashCode() * 31));
        boolean z = this.d;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return iB + r2;
    }

    public final String toString() {
        return "WebViewSize(type=" + this.a + ", widthInPixels=" + this.b + ", heightInPixels=" + this.c + ", isFluidHeight=" + this.d + ")";
    }

    public dc3(cc3 cc3Var, int i, int i2, boolean z) {
        cc3Var.getClass();
        this.a = cc3Var;
        this.b = i;
        this.c = i2;
        this.d = z;
    }
}
