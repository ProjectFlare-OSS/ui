package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zn extends e40 {
    public final wn a;

    public zn(wn wnVar) {
        this.a = wnVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e40)) {
            return false;
        }
        e40 e40Var = (e40) obj;
        Object obj2 = d40.a;
        if (obj2.equals(obj2)) {
            return this.a.equals(((zn) e40Var).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ ((d40.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "ClientInfo{clientType=" + d40.a + ", androidClientInfo=" + this.a + "}";
    }
}
