package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ge2 extends q74 {
    public final ae2 k;

    public ge2(ae2 ae2Var) {
        ae2Var.getClass();
        this.k = ae2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && ge2.class == obj.getClass() && um1.d(this.k, ((ge2) obj).k);
    }

    public final int hashCode() {
        return this.k.hashCode() - 31;
    }

    public final String toString() {
        return "InProgress(latestEvent=" + this.k + ", direction=-1)";
    }
}
