package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qb extends rd {
    public final int o;

    public qb(int i) {
        this.o = i;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof qb) && ((qb) obj).o == this.o;
    }

    public final int hashCode() {
        return this.o * 31;
    }
}
