package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ny1 extends qy1 {
    public final ak0 a = ak0.c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ny1.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((ny1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() + (ny1.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Failure {mOutputData=" + this.a + '}';
    }
}
