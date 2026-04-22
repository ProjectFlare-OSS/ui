package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jo0 {

    @wg3("battery")
    public final ws a;

    @wg3("browser")
    public final bx b;

    @wg3("android_mem_info")
    public u72 c;

    @wg3("device_tier")
    public final ko0 d;

    @wg3("network")
    public final bf2 e;

    @wg3("play_store")
    public final it2 f;

    @wg3("build")
    public String g;

    @wg3("remaining_data_partition_space")
    public Long h;

    public jo0(int i) {
        ws wsVar = new ws(0);
        bx bxVar = new bx(0);
        u72 u72Var = new u72(0);
        ko0 ko0Var = new ko0(0);
        bf2 bf2Var = new bf2(0);
        it2 it2Var = new it2(0);
        this.a = wsVar;
        this.b = bxVar;
        this.c = u72Var;
        this.d = ko0Var;
        this.e = bf2Var;
        this.f = it2Var;
        this.g = null;
        this.h = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jo0)) {
            return false;
        }
        jo0 jo0Var = (jo0) obj;
        return um1.d(this.a, jo0Var.a) && um1.d(this.b, jo0Var.b) && um1.d(this.c, jo0Var.c) && um1.d(this.d, jo0Var.d) && um1.d(this.e, jo0Var.e) && um1.d(this.f, jo0Var.f) && um1.d(this.g, jo0Var.g) && um1.d(this.h, jo0Var.h);
    }

    public final int hashCode() {
        int iHashCode = (this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        String str = this.g;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.h;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "DeviceSignals(batterySignals=" + this.a + ", browserSignals=" + this.b + ", memorySignals=" + this.c + ", deviceTierSignals=" + this.d + ", networkSignals=" + this.e + ", playStoreSignals=" + this.f + ", buildName=" + this.g + ", remainingDataPartitionSpaceKilobytes=" + this.h + ")";
    }

    public jo0() {
        this(0);
    }
}
