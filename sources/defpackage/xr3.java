package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xr3 {
    public final String a;

    public final boolean equals(Object obj) {
        if (obj instanceof xr3) {
            return this.a.equals(((xr3) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return s82.o(')', "StringAnnotation(value=", this.a);
    }
}
