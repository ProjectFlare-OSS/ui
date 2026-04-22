package ads_mobile_sdk;

import defpackage.pk4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tz1 {
    public final sz1 a;
    public final l12 b;
    public final boolean c;
    public final String d;
    public final String e;

    public tz1(sz1 sz1Var, l12 l12Var, boolean z, String str, String str2) {
        sz1Var.getClass();
        l12Var.getClass();
        str.getClass();
        str2.getClass();
        this.a = sz1Var;
        this.b = l12Var;
        this.c = z;
        this.d = str;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tz1)) {
            return false;
        }
        tz1 tz1Var = (tz1) obj;
        return this.a == tz1Var.a && this.b == tz1Var.b && this.c == tz1Var.c && defpackage.um1.d(this.d, tz1Var.d) && defpackage.um1.d(this.e, tz1Var.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        boolean z = this.c;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return this.e.hashCode() + defpackage.rd.c(this.d, (iHashCode + r0) * 31);
    }

    public final String toString() {
        sz1 sz1Var = this.a;
        l12 l12Var = this.b;
        boolean z = this.c;
        String str = this.d;
        String str2 = this.e;
        StringBuilder sb = new StringBuilder("OmidSettings(mediaType=");
        sb.append(sz1Var);
        sb.append(", videoEventsOwner=");
        sb.append(l12Var);
        sb.append(", javascriptSessionServiceEnabled=");
        sb.append(z);
        sb.append(", omidPartnerName=");
        sb.append(str);
        sb.append(", omidHtml=");
        return pk4.p(sb, str2, ")");
    }
}
