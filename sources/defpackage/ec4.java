package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ec4 {
    public int a;
    public final int b;
    public final int c;

    public ec4(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ec4)) {
            return false;
        }
        ec4 ec4Var = (ec4) obj;
        return this.a == ec4Var.a && this.b == ec4Var.b && this.c == ec4Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + pk4.e(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return pk4.n(s82.v(this.a, this.b, "VolumeItem(cachedVolume=", ", minVolume=", ", maxVolume="), this.c, ")");
    }
}
