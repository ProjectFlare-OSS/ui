package ads_mobile_sdk;

import defpackage.s82;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mv1 {
    public final lv1 a;
    public final lv1 b;
    public final boolean c;

    public mv1(lv1 lv1Var, lv1 lv1Var2, boolean z) {
        lv1Var.getClass();
        lv1Var2.getClass();
        this.a = lv1Var;
        this.b = lv1Var2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mv1)) {
            return false;
        }
        mv1 mv1Var = (mv1) obj;
        return this.a == mv1Var.a && this.b == mv1Var.b && this.c == mv1Var.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        boolean z = this.c;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return iHashCode + r2;
    }

    public final String toString() {
        lv1 lv1Var = this.a;
        lv1 lv1Var2 = this.b;
        boolean z = this.c;
        StringBuilder sb = new StringBuilder("OfflineAdConfig(impressionPrerequisite=");
        sb.append(lv1Var);
        sb.append(", clickPrerequisite=");
        sb.append(lv1Var2);
        sb.append(", notificationFlowEnabled=");
        return s82.u(sb, z, ")");
    }
}
