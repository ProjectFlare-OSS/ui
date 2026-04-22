package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ro extends we2 {
    public final ve2 a;
    public final ue2 b;

    public ro(ve2 ve2Var, ue2 ue2Var) {
        this.a = ve2Var;
        this.b = ue2Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof we2) {
            we2 we2Var = (we2) obj;
            ve2 ve2Var = this.a;
            if (ve2Var != null ? ve2Var.equals(((ro) we2Var).a) : ((ro) we2Var).a == null) {
                ue2 ue2Var = this.b;
                if (ue2Var != null ? ue2Var.equals(((ro) we2Var).b) : ((ro) we2Var).b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        ve2 ve2Var = this.a;
        int iHashCode = ((ve2Var == null ? 0 : ve2Var.hashCode()) ^ 1000003) * 1000003;
        ue2 ue2Var = this.b;
        return iHashCode ^ (ue2Var != null ? ue2Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
