package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ng4 {
    public String a;
    public int b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ng4)) {
            return false;
        }
        ng4 ng4Var = (ng4) obj;
        if (this.b != ng4Var.b) {
            return false;
        }
        return this.a.equals(ng4Var.a);
    }

    public final int hashCode() {
        return nm4.q(this.b) + (this.a.hashCode() * 31);
    }
}
