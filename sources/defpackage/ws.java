package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ws {

    @wg3("is_charging")
    public boolean a;

    @wg3("battery_level")
    public double b;

    public ws(int i) {
        this.a = false;
        this.b = 0.0d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ws)) {
            return false;
        }
        ws wsVar = (ws) obj;
        return this.a == wsVar.a && Double.compare(this.b, wsVar.b) == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return Double.hashCode(this.b) + (r0 * 31);
    }

    public final String toString() {
        return "BatterySignals(isCharging=" + this.a + ", batteryLevel=" + this.b + ")";
    }

    public ws() {
        this(0);
    }
}
