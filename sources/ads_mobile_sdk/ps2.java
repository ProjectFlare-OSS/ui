package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ps2 {
    public final oq0 a;
    public final hq0 b;
    public final pq2 c;

    public ps2(oq0 oq0Var, hq0 hq0Var, pq2 pq2Var) {
        oq0Var.getClass();
        this.a = oq0Var;
        this.b = hq0Var;
        this.c = pq2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ps2)) {
            return false;
        }
        ps2 ps2Var = (ps2) obj;
        return this.a == ps2Var.a && this.b == ps2Var.b && defpackage.um1.d(this.c, ps2Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        hq0 hq0Var = this.b;
        int iHashCode2 = (iHashCode + (hq0Var == null ? 0 : hq0Var.hashCode())) * 31;
        pq2 pq2Var = this.c;
        return iHashCode2 + (pq2Var != null ? pq2Var.hashCode() : 0);
    }

    public final String toString() {
        return "SignalMeta(signalId=" + this.a + ", cacheState=" + this.b + ", signalData=" + this.c + ")";
    }

    public /* synthetic */ ps2(oq0 oq0Var, hq0 hq0Var, int i) {
        this(oq0Var, (i & 2) != 0 ? null : hq0Var, (pq2) null);
    }
}
