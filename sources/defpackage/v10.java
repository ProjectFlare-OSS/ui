package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v10 {
    public static final u10 b = new u10();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof v10) {
            return this.a.equals(((v10) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof t10) {
            return ((t10) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
