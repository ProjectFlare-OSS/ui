package defpackage;

import ads_mobile_sdk.vl1;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pd2 {
    public final vl1 a;
    public final long b;
    public final String c;

    public pd2(vl1 vl1Var, long j) {
        String string = UUID.randomUUID().toString();
        string.getClass();
        this.a = vl1Var;
        this.b = j;
        this.c = string;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pd2)) {
            return false;
        }
        pd2 pd2Var = (pd2) obj;
        return um1.d(this.a, pd2Var.a) && this.b == pd2Var.b && um1.d(this.c, pd2Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + pk4.h(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdData(ad=");
        sb.append(this.a);
        sb.append(", timeCreated=");
        sb.append(this.b);
        return pk4.q(sb, ", adId=", this.c, ")");
    }
}
