package ads_mobile_sdk;

import defpackage.pk4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k7 {
    public final m7 a;
    public final long b;
    public final defpackage.ou2 c;
    public final String d;

    public k7(m7 m7Var, long j, defpackage.ou2 ou2Var, String str) {
        m7Var.getClass();
        ou2Var.getClass();
        str.getClass();
        this.a = m7Var;
        this.b = j;
        this.c = ou2Var;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k7)) {
            return false;
        }
        k7 k7Var = (k7) obj;
        return this.a == k7Var.a && this.b == k7Var.b && this.c == k7Var.c && defpackage.um1.d(this.d, k7Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + pk4.h(this.a.hashCode() * 31, this.b, 31)) * 31);
    }

    public final String toString() {
        return "AdValueParcel(type=" + this.a + ", valueMicros=" + this.b + ", precisionType=" + this.c + ", currencyCode=" + this.d + ")";
    }
}
