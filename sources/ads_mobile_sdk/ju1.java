package ads_mobile_sdk;

import defpackage.as4;
import defpackage.s82;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ju1 {
    public final int a;
    public final int b;
    public final boolean c;
    public final double d;

    public ju1(int i, int i2, boolean z, double d) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ju1)) {
            return false;
        }
        ju1 ju1Var = (ju1) obj;
        return this.a == ju1Var.a && this.b == ju1Var.b && this.c == ju1Var.c && Double.compare(this.d, ju1Var.d) == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public final int hashCode() {
        int iB = as4.b(this.b, Integer.hashCode(this.a) * 31);
        boolean z = this.c;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return Double.hashCode(this.d) + ((iB + r1) * 31);
    }

    public final String toString() {
        int i = this.a;
        int i2 = this.b;
        boolean z = this.c;
        double d = this.d;
        StringBuilder sbV = s82.v(i, i2, "NetworkPingStrategy(maxAttempts=", ", initialBackoffMs=", ", bufferAfterMaxAttempts=");
        sbV.append(z);
        sbV.append(", backoffMultiplier=");
        sbV.append(d);
        sbV.append(")");
        return sbV.toString();
    }
}
