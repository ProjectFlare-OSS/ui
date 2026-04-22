package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dt {
    public String a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dt) && this.a.equals(((dt) obj).a);
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + 100343516;
    }

    public final String toString() {
        return s82.q("MyProductDetail(productId=", this.a, ", productType=inapp)");
    }
}
