package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hw2 {
    public final gt3 a;

    public hw2(gt3 gt3Var) {
        this.a = gt3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hw2) && this.a == ((hw2) obj).a;
    }

    public final int hashCode() {
        return hashCode();
    }

    public final String toString() {
        return "PremiumData(clickListener=" + this.a + ")";
    }
}
