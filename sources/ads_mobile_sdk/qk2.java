package ads_mobile_sdk;

import defpackage.as4;
import defpackage.s82;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qk2 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public qk2(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qk2)) {
            return false;
        }
        qk2 qk2Var = (qk2) obj;
        return this.a == qk2Var.a && this.b == qk2Var.b && this.c == qk2Var.c && this.d == qk2Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + as4.b(this.c, as4.b(this.b, Integer.hashCode(this.a) * 31));
    }

    public final String toString() {
        int i = this.a;
        int i2 = this.b;
        int i3 = this.c;
        int i4 = this.d;
        StringBuilder sbV = s82.v(i, i2, "RoundedCornerRadii(topLeft=", ", topRight=", ", bottomRight=");
        sbV.append(i3);
        sbV.append(", bottomLeft=");
        sbV.append(i4);
        sbV.append(")");
        return sbV.toString();
    }
}
