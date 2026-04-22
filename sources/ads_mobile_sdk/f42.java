package ads_mobile_sdk;

import defpackage.s82;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f42 {
    public final boolean a;
    public final String b;
    public final boolean c;

    public f42(boolean z, String str, boolean z2) {
        str.getClass();
        this.a = z;
        this.b = str;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f42)) {
            return false;
        }
        f42 f42Var = (f42) obj;
        return this.a == f42Var.a && defpackage.um1.d(this.b, f42Var.b) && this.c == f42Var.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public final int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int iC = defpackage.rd.c(this.b, r0 * 31);
        boolean z2 = this.c;
        return iC + (z2 ? 1 : z2);
    }

    public final String toString() {
        boolean z = this.a;
        String str = this.b;
        boolean z2 = this.c;
        StringBuilder sb = new StringBuilder("PlayPrewarmOptions(enablePrewarming=");
        sb.append(z);
        sb.append(", prefetchUrl=");
        sb.append(str);
        sb.append(", skipOfflineNotificationFlow=");
        return s82.u(sb, z2, ")");
    }
}
