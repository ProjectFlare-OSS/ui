package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lk {
    public final mk a;

    public lk(mk mkVar) {
        this.a = mkVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lk) && this.a.equals(((lk) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() + (Integer.hashCode(0) * 31);
    }

    public final String toString() {
        return "Item(viewType=0, data=" + this.a + ")";
    }
}
