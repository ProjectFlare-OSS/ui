package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ho {
    public final defpackage.yk a;
    public final long b;

    public ho(defpackage.yk ykVar, long j) {
        this.a = ykVar;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ho)) {
            return false;
        }
        ho hoVar = (ho) obj;
        return defpackage.um1.d(this.a, hoVar.a) && defpackage.es0.d(this.b, hoVar.b);
    }

    public final int hashCode() {
        defpackage.yk ykVar = this.a;
        int iHashCode = ykVar == null ? 0 : ykVar.hashCode();
        long j = this.b;
        int i = defpackage.es0.d;
        return Long.hashCode(j) + (iHashCode * 31);
    }

    public final String toString() {
        return "CachedAppSetIdInfo(appSetIdInfo=" + this.a + ", timestamp=" + defpackage.es0.k(this.b) + ")";
    }
}
