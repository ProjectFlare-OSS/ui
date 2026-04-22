package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class py1 extends qy1 {
    public final ak0 a;

    public py1(ak0 ak0Var) {
        this.a = ak0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || py1.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((py1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() + (py1.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Success {mOutputData=" + this.a + '}';
    }
}
