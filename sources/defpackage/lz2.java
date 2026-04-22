package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lz2 {

    @wg3("app")
    public final al a;

    public lz2(al alVar) {
        alVar.getClass();
        this.a = alVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lz2) && um1.d(this.a, ((lz2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "QualitySignals(appStats=" + this.a + ")";
    }
}
